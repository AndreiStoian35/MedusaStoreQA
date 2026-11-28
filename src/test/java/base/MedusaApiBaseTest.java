package base;

import api.client.MedusaAdminApiClient;
import api.client.MedusaStoreApiClient;
import api.testSteps.StoreApiTestSteps;
import com.microsoft.playwright.*;
import context.TestContext;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import utils.ApiUtils;
import utils.ConfigReader;

import java.util.HashMap;
import java.util.Map;

public class MedusaApiBaseTest {
    protected Playwright playwright;
    protected APIRequestContext apiRequestContextStore;
    protected APIRequestContext apiRequestContextAdmin;

    protected MedusaStoreApiClient medusaStoreApi;
    protected APIRequest apiRequest;
    protected TestContext testContext;
    protected ApiUtils apiUtils;
    protected StoreApiTestSteps testSteps;

    @BeforeEach
    public void setUp(){

        playwright = Playwright.create();
        apiRequest = playwright.request();

        Map<String,String> headers = new HashMap<>();
        headers.put("x-publishable-api-key",ConfigReader.getApiKey());
        headers.put("Content-Type", "application/json");
        headers.put("Authorization", ConfigReader.getAdminKey());


        apiRequestContextStore = apiRequest.newContext(
                new APIRequest.NewContextOptions()
                        .setBaseURL(ConfigReader.apiBaseUrl())
                        .setExtraHTTPHeaders(headers)
        );



        medusaStoreApi = new MedusaStoreApiClient(apiRequestContextStore);
        testContext = new TestContext();
        apiUtils = new ApiUtils(medusaStoreApi);
        testSteps = new StoreApiTestSteps(testContext,apiUtils,medusaStoreApi);
    }

    @AfterEach
    public void tearDown(){
        try{
            if( playwright != null){
                playwright.close();
            }
        }
        finally {
            playwright = null;
            apiRequest = null;
            apiRequestContextStore = null;
            apiRequestContextAdmin = null;
            testContext = null;

        }
    }


}
