package webcrawler;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class WebCrawlerTest {

    private final WebClient webClient = mock(WebClient.class);
    private final HtmlParser htmlParser = mock(HtmlParser.class);
    private final WebCrawler webCrawler = new WebCrawler(webClient, htmlParser);
    
    @Test
    public void fetchesPageWithLinks() {
        List<String> urls = new ArrayList<>();
        urls.add("url1");
        urls.add("url2");
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(urls);
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, is(urls));
    }
    
}
