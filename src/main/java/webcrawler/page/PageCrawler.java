package webcrawler.page;

import webcrawler.page.client.WebClient;
import webcrawler.page.parser.HtmlParser;

import java.util.Set;
import java.util.stream.Collectors;

import static java.util.Collections.emptySet;

public class PageCrawler {
    private final WebClient webClient;
    private final HtmlParser parser;
    
    public PageCrawler(WebClient webClient, HtmlParser parser) {
        this.webClient = webClient;
        this.parser = parser;
    }

    public Set<String> linksOn(String url) {
        final DomainOperations domain = DomainOperations.fromUrl(url);

        return webClient.fetchPage(url)
                .map(parser::internalLinks)
                .orElse(emptySet())
                .stream()
                .filter(domain::isInternal)
                .map(domain::makeAbsolute)
                .collect(Collectors.toSet());
    }
}
