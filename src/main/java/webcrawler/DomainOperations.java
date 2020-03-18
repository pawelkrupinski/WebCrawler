package webcrawler;

import java.net.MalformedURLException;
import java.net.URL;

public class DomainOperations {
    private final String domain;

    private DomainOperations(String domain) {
        this.domain = domain;
    }
    
    public static DomainOperations fromUrl(String url) {
        return new DomainOperations(domain(url));
    }
    
    private static String domain(String url) {
        try {
            final URL netUrl = new URL(url);
            String protocol = netUrl.getProtocol();
            String host = netUrl.getHost();

            return protocol + "://" + host;
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean isInternal(String url) {
        return url.startsWith("/") || url.contains(domain);
    }

    public String makeAbsolute(String url) {
        if (url.startsWith("/")) {
            return domain + url;
        } else {
            return url;
        }
    }
}
