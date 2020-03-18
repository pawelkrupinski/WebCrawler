package webcrawler.main;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import webcrawler.PageCrawler;
import webcrawler.WebCrawler;
import webcrawler.client.HttpWebClient;
import webcrawler.parser.JsoupHtmlParser;

public class Main {

    public static void main(String[] args) {
        final WebCrawler crawler = createCrawler();
        final String url = extractUrl(args);

        crawler.internalLinks(url, System.out::println);
    }

    private static String extractUrl(String[] args) {
        final Options options = new Options();

        final Option input = new Option("u", "url", true, "Page url");
        input.setRequired(true);
        options.addOption(input);

        final CommandLineParser parser = new DefaultParser();
        final HelpFormatter formatter = new HelpFormatter();
        CommandLine cmd = null;

        try {
            cmd = parser.parse(options, args);
        } catch (ParseException e) {
            System.err.println(e.getMessage());
            formatter.printHelp("Web Crawler", options);

            System.exit(1);
        }
        
        return cmd.getOptionValue("url");
    }

    private static WebCrawler createCrawler() {
        final PageCrawler pageCrawler = new PageCrawler(new HttpWebClient(), new JsoupHtmlParser());
        return new WebCrawler(pageCrawler);
    }
}
