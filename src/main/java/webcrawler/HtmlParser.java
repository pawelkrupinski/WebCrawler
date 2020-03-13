package webcrawler;

import java.util.Set;

public interface HtmlParser {
    Set<String> internalLinks(String pageContent);
}
