package base;

import api.client.MedusaAdminApiClient;
import api.testSteps.AdminApiTestSteps;
import com.microsoft.playwright.*;
import context.TestContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import utils.ConfigReader;
import io.qameta.allure.playwright.AllurePlaywright;
import java.util.HashMap;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class UiBaseTest {


    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext browserContext;
    protected Page page;
    protected TestContext testContext;
    protected MedusaAdminApiClient medusaAdminApiClient;
    protected AdminApiTestSteps adminApiTestSteps;
    protected APIRequest apiRequest;
    protected APIRequestContext apiRequestContextAdmin;
    @BeforeEach
    public void setUp(){

        playwright = Playwright.create();
        //todo implement browser factory
        browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(ConfigReader.getHeadless()));
        browserContext = browser.newContext();
        page = browserContext.newPage();
        AllurePlaywright.register(page);

        apiRequest = playwright.request();
        Map<String,String> headers = new HashMap<>();
        headers.put("Authorization", "Basic " + ConfigReader.getAdminKey());
        headers.put("Content-Type", "application/json");
        apiRequestContextAdmin = apiRequest.newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(ConfigReader.adminApiBaseUrl())
                        .setExtraHTTPHeaders(headers)

        );
        testContext = new TestContext();

        medusaAdminApiClient = new MedusaAdminApiClient(apiRequestContextAdmin);
        adminApiTestSteps = new AdminApiTestSteps(medusaAdminApiClient, testContext);
    }

    @AfterEach
    public void tearDown(){
        AllurePlaywright.afterTestFailure();

        if (browser != null){
            try{
                browserContext.close();
                browser.close();

            }
            finally{

                if (!testContext.productsTestData.isEmpty()){
                    for (String productId:testContext.productsTestData){
                        APIResponse deleteProductDb = medusaAdminApiClient.deleteProductDb(productId);
                        assertEquals(200,deleteProductDb.status());

                        APIResponse deleteProductUI = medusaAdminApiClient.deleteProduct(productId);
                        assertEquals(200,deleteProductUI.status());

                    }

                browserContext = null;
                browser = null;
            }
        }
        if( playwright != null){
            try{
                playwright.close();
            }
            finally {
                playwright = null;



                }
            }
        }

    }
}
