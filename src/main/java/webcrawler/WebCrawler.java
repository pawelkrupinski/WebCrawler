package webcrawler;

import java.util.List;
import java.util.Set;

import static com.google.common.collect.Lists.newArrayList;
import static com.google.common.collect.Sets.newHashSet;

public class WebCrawler {
    private final PageCrawler pageCrawler;

    public WebCrawler(PageCrawler pageCrawler) {
        this.pageCrawler = pageCrawler;
    }

    public void internalLinks(String url, LiveResultListener listener) {
        final Set<String> toVisit = newHashSet(url);
        final Set<String> alreadyVisited = newHashSet();

        while (!toVisit.isEmpty()) {
            for (String link : newHashSet(toVisit)) {
                toVisit.remove(link);
                if (!alreadyVisited.contains(link)) {
                    alreadyVisited.add(link);
                    listener.onResult(link);
                    Set<String> urlsOnThePage = pageCrawler.fetchUrls(link);

                    toVisit.addAll(urlsOnThePage);
                }
            }
        }
    }

    public List<String> internalLinks(String url) {
        final List<String> resultList = newArrayList();
        internalLinks(url, result -> resultList.add(result));
        return resultList;
    }
}
