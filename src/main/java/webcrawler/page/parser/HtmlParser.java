package webcrawler.page.parser;

import java.util.Set;

public interface HtmlParser {
    Set<String> internalLinks(String pageContent);
}
