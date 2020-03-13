package webcrawler.parser;

import java.util.Set;

public interface HtmlParser {
    Set<String> internalLinks(String pageContent);
}
