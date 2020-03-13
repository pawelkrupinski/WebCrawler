package webcrawler;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

import static com.google.common.collect.Lists.newArrayList;
import static com.google.common.collect.Sets.newHashSet;
import static java.util.Collections.emptySet;

public class WebCrawler {
    private final WebClient webClient;
    private final HtmlParser parser;

    public WebCrawler(WebClient webClient, HtmlParser parser) {
        this.webClient = webClient;
        this.parser = parser;
    }
    
    public List<String> internalLinks(String url) {
        final String domain = domain(url);
        final Set<String> toVisit = newHashSet(url);
        final Set<String> alreadyVisited = newHashSet();

        while (!toVisit.isEmpty()) {
            for (String link : newHashSet(toVisit)) {
                toVisit.remove(link);
                if (!alreadyVisited.contains(link)) {
                    alreadyVisited.add(link);
                    Set<String> urlsOnThePage = fetchUrls(link);
                    Set<String> onlyInternalUrlsOnThePage = onlyInternalUrls(domain, urlsOnThePage);
                    Set<String> absoluteUrls = makeAbsolute(domain, onlyInternalUrlsOnThePage);
                    toVisit.addAll(absoluteUrls);
                }
            }   
        }
        return newArrayList(alreadyVisited);
    }

    private static Set<String> makeAbsolute(String domain, Set<String> urlsOnThePage) {
        return urlsOnThePage.stream().map(makeAbsolute(domain)).collect(Collectors.toSet());
    }

    private static Function<String, String> makeAbsolute(String domain) {
        return url -> {
            if (url.startsWith("/")) {
                return domain + url;
            } else {
                return url;
            }
        };
    }

    private Set<String> onlyInternalUrls(String domain, Set<String> urls) {
        return urls
                .stream()
                .filter(page -> isInternal(domain, page))
                .collect(Collectors.toSet());
    }

    private boolean isInternal(String domain, String link) {
        return link.startsWith("/") || link.contains(domain);
    }

    private static String domain(String url) {
        try {
            final URL netUrl = new URL(url);
            String protocol = netUrl.getProtocol();
            String host = netUrl.getHost();
            
            return protocol + "://" + host;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    private Set<String> fetchUrls(String url) {
        return webClient.fetchPage(url)
                    .map(parser::internalLinks)
                    .orElse(emptySet());
    }
}
