package webcrawler.page;

import org.junit.jupiter.api.Test;
import webcrawler.page.client.WebClient;
import webcrawler.page.parser.HtmlParser;

import java.util.Optional;
import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static org.hamcrest.CoreMatchers.hasItem;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.CoreMatchers.not;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class PageCrawlerTest {

    private final WebClient webClient = mock(WebClient.class);
    private final HtmlParser htmlParser = mock(HtmlParser.class);
    private final PageCrawler pageCrawler = new PageCrawler(webClient, htmlParser);

    @Test
    public void fetchesAPageWithLinks() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("http://myurl.com/url1", "http://myurl.com/url2"));

        Set<String> links = pageCrawler.linksOn("http://myurl.com");

        assertThat(links, is(newHashSet("http://myurl.com/url1", "http://myurl.com/url2")));
    }

    @Test
    public void fetchRelativeUrls() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("http://myurl.com/url1", "/url2"));

        Set<String> links = pageCrawler.linksOn("http://myurl.com");

        assertThat(links, is(newHashSet("http://myurl.com/url1", "http://myurl.com/url2")));
    }
    
    @Test
    public void convertsRelativeUrlToAbsolute() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("/url1", "/url2"));

        Set<String> links = pageCrawler.linksOn("http://myurl.com");

        assertThat(links, is(newHashSet("http://myurl.com/url1", "http://myurl.com/url2")));
    }

    @Test
    public void dontFetchExternalUrls() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("/url1", "url2"));

        Set<String> links = pageCrawler.linksOn("http://myurl.com");

        assertThat(links, is(newHashSet("http://myurl.com/url1")));
        assertThat(links, not(hasItem("url2")));
    }
}
