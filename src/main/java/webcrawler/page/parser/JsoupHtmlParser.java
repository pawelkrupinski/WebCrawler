package webcrawler.page.parser;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

import java.util.Set;
import java.util.stream.Collectors;

public class JsoupHtmlParser implements HtmlParser {
    
    @Override
    public Set<String> internalLinks(String pageContent) {
        Document document = Jsoup.parse(pageContent);

        return document
                .select("a[href]")
                .stream()
                .map(element -> element.attr("href"))
                .collect(Collectors.toSet());
    }
}
