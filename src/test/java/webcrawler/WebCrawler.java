package webcrawler;

import java.util.List;

public class WebCrawler {
    private final WebClient webClient;

    public WebCrawler(WebClient webClient) {
        this.webClient = webClient;
    }
    
    public List<String> internalLinks(String url) {
        return null;
    }
}
