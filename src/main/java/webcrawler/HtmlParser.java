package webcrawler;

import java.util.List;

public interface HtmlParser {
    List<String> internalLinks(String pageContent);
}
