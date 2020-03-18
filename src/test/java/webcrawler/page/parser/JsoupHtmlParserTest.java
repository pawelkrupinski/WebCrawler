package webcrawler.page.parser;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;

public class JsoupHtmlParserTest {
 
    private final HtmlParser parser = new JsoupHtmlParser();
    
    @Test
    public void extractsALink() {
        Set<String> links = parser.internalLinks("<a href=\"alink\">bla</a>");
        
        assertThat(links, is(newHashSet("alink")));
    }
    
    @Test
    public void extractsMultipleLinks() {
        Set<String> links = parser.internalLinks("<a href=\"alink\">bla</a><p> sdfsdfs <a href=\"link2\">bla</a> <bla>");
        
        assertThat(links, is(newHashSet("alink", "link2")));
    }
}
