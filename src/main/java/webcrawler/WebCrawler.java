package webcrawler;

import webcrawler.client.WebClient;
import webcrawler.parser.HtmlParser;

import java.util.List;
import java.util.Set;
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

    public void internalLinks(String url, LiveResultListener listener) {
        final DomainOperations domain = DomainOperations.fromUrl(url);
        final Set<String> toVisit = newHashSet(url);
        final Set<String> alreadyVisited = newHashSet();

        while (!toVisit.isEmpty()) {
            for (String link : newHashSet(toVisit)) {
                toVisit.remove(link);
                if (!alreadyVisited.contains(link)) {
                    alreadyVisited.add(link);
                    listener.onResult(link);
                    Set<String> urlsOnThePage = fetchUrls(link)
                            .stream()
                            .filter(domain::isInternal)
                            .map(domain::makeAbsolute)
                            .collect(Collectors.toSet());

                    toVisit.addAll(urlsOnThePage);
                }
            }
        }
    }

    public List<String> internalLinks(String url) {
        final List<String> resultList = newArrayList();
        internalLinks(url, result -> resultList.add(result));
        return resultList;
    }

    private Set<String> fetchUrls(String url) {
        return webClient.fetchPage(url)
                    .map(parser::internalLinks)
                    .orElse(emptySet());
    }
}
