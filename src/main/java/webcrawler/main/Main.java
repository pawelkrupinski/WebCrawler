package webcrawler.main;

import org.apache.commons.cli.CommandLine;
import org.apache.commons.cli.CommandLineParser;
import org.apache.commons.cli.DefaultParser;
import org.apache.commons.cli.HelpFormatter;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.apache.commons.cli.ParseException;
import webcrawler.WebCrawler;
import webcrawler.client.HttpWebClient;
import webcrawler.parser.JsoupHtmlParser;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        final WebCrawler crawler = createCrawler();
        final String url = extractUrl(args);

        List<String> internalLinks = crawler.internalLinks(url);
        
        internalLinks.forEach(System.out::println);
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
        return new WebCrawler(new HttpWebClient(), new JsoupHtmlParser());
    }
}
