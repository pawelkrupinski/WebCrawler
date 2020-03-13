package webcrawler;

import java.util.Optional;

public interface WebClient {
    public Optional<String> fetchPage(String url); 
}
