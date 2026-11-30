package br.edu.ifpb.home;

import br.edu.ifpb.product.TestingDemoApplication;
import com.microsoft.playwright.*;
import org.junit.jupiter.api.*;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@SpringBootTest(classes = TestingDemoApplication.class) // Replace "Application" with your actual main SpringBootApplication class
public class HomePagePlaywrightE2ETest {

    @LocalServerPort
    int port;
    static Playwright playwright;
    static Browser browser;
    Page page;

    @Test
    void shouldDisplayHomePageTitle() {
        page.navigate("http://localhost:" + port+"/home");
        String title = page.locator("#page-title").textContent();

        assertEquals("Lista de Produtos", title);
        assertTrue( page.content().contains("Notebook"));
    }
    @Test
    void shouldContainOneProductNamedNotebook() {
        page.navigate("http://localhost:" + port+"/home");
        Locator products = page.locator("#product-list tr");

        assertEquals(1, products.count());
        assertEquals("Notebook",
                page.locator(".product-name").first().textContent());
    }

    @BeforeAll
    static void setupBrowser() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(true)
        );
    }

    @AfterAll
    static void closeBrowser() {
        browser.close();
        playwright.close();
    }

    @BeforeEach
    void createPage() {
        page = browser.newPage();
    }

    @AfterEach
    void closePage() {
        page.close();
    }

}
