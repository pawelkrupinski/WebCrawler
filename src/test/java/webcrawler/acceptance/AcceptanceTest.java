package webcrawler.acceptance;

import org.junit.jupiter.api.Test;
import webcrawler.WebCrawler;
import webcrawler.page.PageCrawler;
import webcrawler.page.client.WebClient;
import webcrawler.page.parser.JsoupHtmlParser;

import java.util.Set;

import static com.google.common.collect.Sets.newHashSet;
import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.hasSize;

public class AcceptanceTest {

    private final WebClient webClient = new MockClient();
    private final PageCrawler pageCrawler = new PageCrawler(webClient, new JsoupHtmlParser());
    private final WebCrawler webCrawler = new WebCrawler(pageCrawler);

    @Test
    public void acceptanceTest() {
        Set<String> links = webCrawler.internalLinks("https://www.babylonhealth.com/");

        assertThat(links, hasSize(39));

        assertThat(links, is(newHashSet(
                "https://www.babylonhealth.com/",
                "https://www.babylonhealth.com/what-we-treat/",
                "https://www.babylonhealth.com/us",
                "https://www.babylonhealth.com/people/gender-pay-gap-report",
                "https://www.babylonhealth.com/what-we-treat/digestive-problems/food-poisoning/",
                "https://www.babylonhealth.com/careers-hub",
                "https://www.babylonhealth.com/responsibility/people-and-diversity/modern-slavery-policy",
                "https://www.babylonhealth.com/ask-babylon-chat",
                "https://www.babylonhealth.com/ai",
                "https://www.babylonhealth.com/careers-hub/engineering",
                "https://www.babylonhealth.com/business-hub/babylon-for-business",
                "https://www.babylonhealth.com/download-app",
                "https://www.babylonhealth.com/product/ask-babylon",
                "https://www.babylonhealth.com/privacy-overview",
                "https://www.babylonhealth.com/contact",
                "https://www.babylonhealth.com/product/monitor",
                "https://www.babylonhealth.com/terms",
                "https://www.babylonhealth.com/press/press-centre",
                "https://www.babylonhealth.com/terms/privacy",
                "https://www.babylonhealth.com/office-locations",
                "https://www.babylonhealth.com/about/",
                "https://www.babylonhealth.com/blog",
                "https://www.babylonhealth.com/pricing",
                "https://www.babylonhealth.com/careers-hub/culture",
                "https://www.babylonhealth.com/careers-hub/vacancies",
                "https://www.babylonhealth.com/product/healthcheck",
                "https://www.babylonhealth.com/for-doctors",
                "https://www.babylonhealth.com/what-we-treat/digestive-problems/stomach-pain/",
                "https://www.babylonhealth.com/clinical",
                "https://www.babylonhealth.com/product/talk-to-a-doctor",
                "https://www.babylonhealth.com/regulatory",
                "https://www.babylonhealth.com/product",
                "https://www.babylonhealth.com/about",
                "https://www.babylonhealth.com/what-we-treat/skin-conditions/impetigo/",
                "https://www.babylonhealth.com/terms/cookies",
                "https://www.babylonhealth.com/what-we-treat",
                "https://www.babylonhealth.com/news",
                "https://www.babylonhealth.com/what-we-treat/glandular-fever/",
                "https://www.babylonhealth.com/coronavirus"))
        );
    }
}
