package webcrawler;

import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static com.google.common.collect.Lists.newArrayList;
import static com.google.common.collect.Sets.newHashSet;
import static java.util.Collections.emptySet;
import static org.hamcrest.CoreMatchers.hasItems;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class WebCrawlerTest {

    private final WebClient webClient = mock(WebClient.class);
    private final HtmlParser htmlParser = mock(HtmlParser.class);
    private final WebCrawler webCrawler = new WebCrawler(webClient, htmlParser);
    
    @Test
    public void fetchesAPageWithLinks() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("url1", "url2"));
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, hasItems("url1", "url2", "http://myurl.com"));
    }    
    
    @Test
    public void handleCircularLinks() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("http://myurl.com"));
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, hasItems("http://myurl.com"));
    }    
    
    @Test
    public void handleCircularLinks2() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(webClient.fetchPage("page1")).thenReturn(Optional.of("url1"));
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("page1"));
        when(htmlParser.internalLinks("page1")).thenReturn(newHashSet("http://myurl.com"));
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, hasItems("http://myurl.com"));
    }    
    
    @Test
    public void returnsOriginalUrlForNonExistentPage() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.empty());
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, is(newArrayList("http://myurl.com")));
    }    
    
    @Test
    public void returnsOriginalWhenNoLinksOnThePage() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(htmlParser.internalLinks("mypage")).thenReturn(emptySet());
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, is(newArrayList("http://myurl.com")));
    }    
    
    @Test
    public void followsLinks() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(webClient.fetchPage("url1")).thenReturn(Optional.of("page1"));
        when(webClient.fetchPage("url2")).thenReturn(Optional.empty());
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("url1", "url2"));
        when(htmlParser.internalLinks("page1")).thenReturn(newHashSet("url3"));
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, hasItems("http://myurl.com", "url1", "url2", "url3"));
    }    
    
    @Test
    public void complexScenario() {
        when(webClient.fetchPage("http://myurl.com")).thenReturn(Optional.of("mypage"));
        when(webClient.fetchPage("url1")).thenReturn(Optional.of("page1"));
        when(webClient.fetchPage("url2")).thenReturn(Optional.of("page2"));
        when(webClient.fetchPage("url3")).thenReturn(Optional.empty());
        when(webClient.fetchPage("url4")).thenReturn(Optional.of("page3"));
        when(webClient.fetchPage("url5")).thenReturn(Optional.empty());
        when(webClient.fetchPage("url6")).thenReturn(Optional.of("page4"));
        
        when(htmlParser.internalLinks("mypage")).thenReturn(newHashSet("url1", "url2"));
        when(htmlParser.internalLinks("page1")).thenReturn(newHashSet("url3"));
        when(htmlParser.internalLinks("page2")).thenReturn(newHashSet("url4", "url5"));
        when(htmlParser.internalLinks("page3")).thenReturn(newHashSet("url6"));
        when(htmlParser.internalLinks("page4")).thenReturn(emptySet());
        
        List<String> links = webCrawler.internalLinks("http://myurl.com");
        
        assertThat(links, hasItems("url1", "url2", "url3", "url4", "url5", "url6"));
    }    
    
}
