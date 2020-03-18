package webcrawler;

import org.junit.jupiter.api.Test;
import webcrawler.page.PageCrawler;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static java.util.Collections.emptySet;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class WebCrawlerTest {

    private final PageCrawler pageCrawler = mock(PageCrawler.class);
    private final WebCrawler webCrawler = new WebCrawler(pageCrawler);

    @Test
    public void fetchesAPageWithLinks() {
        when(pageCrawler.linksOn("1")).thenReturn(newHashSet("2", "3"));
        
        Set<String> links = newHashSet(webCrawler.internalLinks("1"));

        assertThat(links, is(newHashSet("1", "2", "3")));
    }

    @Test
    public void crawlsSubsequentPages() {
        when(pageCrawler.linksOn("1")).thenReturn(newHashSet("2", "3"));
        when(pageCrawler.linksOn("2")).thenReturn(newHashSet("4"));
        when(pageCrawler.linksOn("3")).thenReturn(newHashSet("5", "6"));

        Set<String> links = webCrawler.internalLinks("1");

        assertThat(links, is(newHashSet("1", "2", "3", "4", "5", "6")));
    }

    @Test
    public void handlesCircularReferences() {
        when(pageCrawler.linksOn("1")).thenReturn(newHashSet("2"));
        when(pageCrawler.linksOn("2")).thenReturn(newHashSet("3"));
        when(pageCrawler.linksOn("3")).thenReturn(newHashSet("1"));

        Set<String> links = webCrawler.internalLinks("1");

        assertThat(links, is(newHashSet("1", "2", "3")));
    }

    @Test
    public void returnsOriginalUrlForAPageWithNoLinksOnIt() {
        when(pageCrawler.linksOn("1")).thenReturn(emptySet());

        Set<String> links = webCrawler.internalLinks("1");

        assertThat(links, is(newHashSet("1")));
    }
    
    @Test
    public void handlesSubsequentPagesWithNoLinksOnThem() {
        when(pageCrawler.linksOn("1")).thenReturn(newHashSet("2"));
        when(pageCrawler.linksOn("2")).thenReturn(emptySet());

        Set<String> links = webCrawler.internalLinks("1");

        assertThat(links, is(newHashSet("1", "2")));
    }

    @Test
    public void complexScenario() {
        when(pageCrawler.linksOn("1")).thenReturn(newHashSet("2", "3"));
        when(pageCrawler.linksOn("2")).thenReturn(newHashSet("4"));
        when(pageCrawler.linksOn("3")).thenReturn(newHashSet("5", "6"));
        when(pageCrawler.linksOn("4")).thenReturn(newHashSet("1"));
        when(pageCrawler.linksOn("5")).thenReturn(newHashSet("4", "5"));
        when(pageCrawler.linksOn("6")).thenReturn(emptySet());
        
        Set<String> links = webCrawler.internalLinks("1");

        assertThat(links, is(newHashSet("1", "2", "3", "4", "5", "6")));
    } 
}
