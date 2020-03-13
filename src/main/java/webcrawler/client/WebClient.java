package webcrawler.client;

import java.util.Optional;

public interface WebClient {
    Optional<String> fetchPage(String url); 
}
