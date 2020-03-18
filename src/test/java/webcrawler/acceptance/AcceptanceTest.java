package webcrawler.acceptance;

import org.junit.jupiter.api.Test;
import webcrawler.PageCrawler;
import webcrawler.parser.JsoupHtmlParser;
import webcrawler.client.WebClient;
import webcrawler.WebCrawler;

import java.util.List;

import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.MatcherAssert.assertThat;

public class AcceptanceTest {

    private final WebClient webClient = new MockClient();
    private final PageCrawler pageCrawler = new PageCrawler(webClient, new JsoupHtmlParser());
    private final WebCrawler webCrawler = new WebCrawler(pageCrawler);

    @Test
    public void acceptanceTest() {
        List<String> links = webCrawler.internalLinks("https://www.babylonhealth.com/");

        assertThat(links, hasItem("https://www.babylonhealth.com/"));
        assertThat(links, hasItem("https://www.babylonhealth.com/about"));
        assertThat(links, hasItem("https://www.babylonhealth.com/ai"));
        assertThat(links, hasItem("https://www.babylonhealth.com/about"));
        assertThat(links, hasItem("https://www.babylonhealth.com/product"));
        assertThat(links, hasItem("https://www.babylonhealth.com/blog"));
        assertThat(links, hasItem("https://www.babylonhealth.com/download-app"));
        assertThat(links, hasItem("https://www.babylonhealth.com/office-locations"));
    }
}
