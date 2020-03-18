package webcrawler.acceptance;

import webcrawler.page.client.WebClient;

import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Optional;

public class MockClient implements WebClient {

    @Override
    public Optional<String> fetchPage(String url) {
        return filenameForUrl(url).map(this::readContentOf);
    }

    private Optional<String> filenameForUrl(String url) {
        if (url.equals("https://www.babylonhealth.com/")) {
            return Optional.of("index.html");
        } else if (url.equals("https://www.babylonhealth.com/about")) {
            return Optional.of("about.html");
        } else if (url.equals("https://www.babylonhealth.com/ai")) {
            return Optional.of("ai.html");
        } else if (url.equals("https://www.babylonhealth.com/office-locations")) {
            return Optional.of("office-locations.html");
        } else {
            return Optional.empty();
        }
    }

    private String readContentOf(String file) {
        final String content;
        try {
            String path = "/pages/" + file;
            Path uri = Paths.get(getClass().getResource(path).toURI());
            byte[] bytes = Files.readAllBytes(uri);
            content = new String(bytes);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
        return content;
    }
}
