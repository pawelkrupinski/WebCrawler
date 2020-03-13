package webcrawler;

import java.util.Collections;
import java.util.List;

public class WebCrawler {
    private final WebClient webClient;
    private final HtmlParser parser;

    public WebCrawler(WebClient webClient, HtmlParser parser) {
        this.webClient = webClient;
        this.parser = parser;
    }
    
    public List<String> internalLinks(String url) {
        return webClient.fetchPage(url)
                .map(parser::internalLinks)
                .orElse(Collections.emptyList());
    }
}
