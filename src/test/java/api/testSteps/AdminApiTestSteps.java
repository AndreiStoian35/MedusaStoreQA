package api.testSteps;

import api.client.MedusaAdminApiClient;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import context.TestContext;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import utils.ConfigReader;
import utils.FileParseUtils;
import utils.UiUtils;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AdminApiTestSteps {

    private final MedusaAdminApiClient medusaAdminApi;
    private final TestContext testContext;

    public AdminApiTestSteps(MedusaAdminApiClient medusaAdminApi, TestContext testContext) {
        this.medusaAdminApi = medusaAdminApi;
        this.testContext = testContext;
    }


    public APIResponse adminCreateProduct(){
        String randomCode = String.valueOf((int) (Math.random() * 99999));

        String initialProductJson = FileParseUtils.parseFileToStream("payloads/admin-create-product.json");
        String actualProductJson = initialProductJson.replace("{productName}", UiUtils.generateRandomProductName() + "-" + randomCode);

        return medusaAdminApi.createProduct(RequestOptions.create().setData(actualProductJson));
    }

    public APIResponse addProductToSalesChannel(String productId){
        String addProductJson = FileParseUtils.parseFileToStream("payloads/admin-add-product-channel.json");
        String actualProductJson = addProductJson.replace("{productId}", productId);

        return medusaAdminApi.addRemoveProductFromChannel(ConfigReader.getSalesChannelId(), RequestOptions.create().setData(actualProductJson));
    }

    public APIResponse removeProductFromSalesChannel(String productId){
        String addProductJson = FileParseUtils.parseFileToStream("payloads/admin-remove-product-channel.json");
        String actualProductJson = addProductJson.replace("{productId}", productId);

        return medusaAdminApi.addRemoveProductFromChannel(ConfigReader.getSalesChannelId(), RequestOptions.create().setData(actualProductJson));
    }

    public APIResponse publishProduct(String productId){
        String publishProductJson = FileParseUtils.parseFileToStream("payloads/admin-publish-product.json");

        return medusaAdminApi.publishProduct(productId, RequestOptions.create().setData(publishProductJson));
    }

    public APIResponse addVariantToProduct(String productId){
        String publishProductJson = FileParseUtils.parseFileToStream("payloads/add-product-variant.json");

        String randomCode = String.valueOf((int) (Math.random() * 99999));
        String finalJson = publishProductJson.replace("{variantName}", "variantTestName" + randomCode ).replace("\"{amount}\"", String.valueOf(Math.random() * 20));

        return medusaAdminApi.createProductVariant(productId,RequestOptions.create().setData(finalJson));
    }

    public void createPublishedProductTestData(){
        APIResponse createProductResponse =  adminCreateProduct();

        ObjectMapper mapper = new ObjectMapper();

        JsonNode productObject = mapper.readTree(createProductResponse.text()).get("product");
        JsonNode productTitle = productObject.get("title");

        testContext.productName = productTitle.asString();

        String productId = productObject.get("id").asString();


        testContext.productId = productId;

        testContext.productsTestData.add(productId);

        APIResponse publishProductResponse = publishProduct(productId);
        assertEquals(200,publishProductResponse.status());

        APIResponse addProductToSalesChannel = addProductToSalesChannel(productId);
        assertEquals(200,addProductToSalesChannel.status());


        APIResponse addProductVariant = addVariantToProduct(productId);
        assertEquals(200,addProductVariant.status());

        JsonNode productVariant = mapper.readTree(addProductVariant.text()).get("product").get("variants").get(0);
        testContext.variantPrice = String.valueOf(productVariant.get("prices").get(0).get("amount"));
    }
}
