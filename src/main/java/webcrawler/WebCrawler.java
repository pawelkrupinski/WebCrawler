package webcrawler;

import webcrawler.page.PageCrawler;

import java.util.Queue;
import java.util.Set;

import static com.google.common.collect.Queues.newArrayDeque;
import static com.google.common.collect.Sets.newHashSet;

public class WebCrawler {
    private final PageCrawler pageCrawler;

    public WebCrawler(PageCrawler pageCrawler) {
        this.pageCrawler = pageCrawler;
    }

    public void internalLinks(String url, LiveResultListener listener) {
        final Queue<String> toVisit = newArrayDeque();
        toVisit.add(url);
        
        final Set<String> alreadyVisited = newHashSet();

        while (!toVisit.isEmpty()) {
            final String link = toVisit.poll();
            
            if (!alreadyVisited.contains(link)) {
                alreadyVisited.add(link);
                listener.onResult(link);
                Set<String> urlsOnThePage = pageCrawler.linksOn(link);

                toVisit.addAll(urlsOnThePage);
            }
        }
    }

    public Set<String> internalLinks(String url) {
        final Set<String> resultSet = newHashSet();
        internalLinks(url, result -> resultSet.add(result));
        return resultSet;
    }
}
