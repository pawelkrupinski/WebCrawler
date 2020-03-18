package webcrawler.commandline;

import webcrawler.WebCrawler;
import webcrawler.page.PageCrawler;
import webcrawler.page.client.HttpWebClient;
import webcrawler.page.parser.JsoupHtmlParser;

import static webcrawler.commandline.ExtractUrl.extractUrl;

public class Main {

    public static void main(String[] args) {
        final String url = extractUrl(args);
        final WebCrawler webCrawler = webCrawler();
        
        webCrawler.internalLinks(url, System.out::println);
    }

    private static WebCrawler webCrawler() {
        return new WebCrawler(new PageCrawler(new HttpWebClient(), new JsoupHtmlParser()));
    }

}
