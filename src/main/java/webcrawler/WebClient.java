package webcrawler;

import java.util.Optional;

public interface WebClient {
    Optional<String> fetchPage(String url); 
}
