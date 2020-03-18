package webcrawler.page.client;

import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.Scanner;

public class HttpWebClient implements WebClient {          
    
    @Override
    public Optional<String> fetchPage(String url) {
        try {
            Scanner scanner = new Scanner(new URL(url).openStream(), "UTF-8").useDelimiter("\\A");
            if (scanner.hasNext()) {
                return Optional.of(scanner.next());
            } else {
                return Optional.empty();
            }
        } catch (IOException e) {
            return Optional.empty();
        }
    }
}
