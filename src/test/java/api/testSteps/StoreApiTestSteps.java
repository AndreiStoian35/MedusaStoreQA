package api.testSteps;

import api.client.MedusaStoreApiClient;
import api.data.AllProductsDTO;
import api.data.AllRegionsDTO;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;
import context.TestContext;
import tools.jackson.databind.ObjectMapper;
import utils.ApiUtils;
import utils.FileParseUtils;

public class StoreApiTestSteps {

    ObjectMapper mapper  = new ObjectMapper();

    private final TestContext testContext;
    private final ApiUtils apiUtils;
    private final MedusaStoreApiClient medusaStoreApi;

    public StoreApiTestSteps(TestContext testContext, ApiUtils apiUtils, MedusaStoreApiClient medusaStoreApi){
        this.testContext = testContext;
        this.apiUtils = apiUtils;
        this.medusaStoreApi = medusaStoreApi;
    }

    public APIResponse createCart(){
        String createCartPayload = FileParseUtils.parseFileToStream("payloads/create-cart.json");

        testContext.regionId = extractRegionId();
        String updatedCartPayload =  createCartPayload.replace("{regionId}",testContext.regionId);

        return medusaStoreApi.createCart(RequestOptions.create()
                .setData(updatedCartPayload));
    }
    public APIResponse addLineItemsToCart(String variantId, String cartId){
        String addLineItemPayload = FileParseUtils.parseFileToStream("payloads/add-line-item.json");
        String addLineItemJson =  addLineItemPayload.replace("{productVariant}", variantId );

        return medusaStoreApi.addLineItemToCart( cartId,
                RequestOptions.create()
                        .setData(addLineItemJson));

    }

    public APIResponse createPaymentCollection(String cartId){
        String paymentCollectionPayload = FileParseUtils.parseFileToStream("payloads/create-payment-collection.json");

        String paymentCollectionJson =  paymentCollectionPayload.replace("{cartId}", cartId);

        return medusaStoreApi.createPaymentCollection(
                RequestOptions.create()
                        .setData(paymentCollectionJson));
    }

    public APIResponse initializePaymentSession(String paymentProviderId, String paymentCollectionId){
        String initialPmtSessionJson = FileParseUtils.parseFileToStream("payloads/init-payment-session.json");
        String actualPmtSessionJson = initialPmtSessionJson.replace("{providerId}", paymentProviderId);

        return medusaStoreApi.initializePaymentCollection(paymentCollectionId
                ,RequestOptions.create()
                        .setData(actualPmtSessionJson));
    }


    public String extractProductId(){
        APIResponse response = medusaStoreApi.getAllProducts();

        String responseBody = response.text();

        AllProductsDTO allProductObjects  = mapper.readValue(responseBody,
                AllProductsDTO.class);

        return allProductObjects.products.getFirst().id;
    }

    public String extractRegionId(){
        APIResponse response = medusaStoreApi.getAllRegions();
        AllRegionsDTO allRegions = mapper.readValue(response.text(), AllRegionsDTO.class);

        return allRegions.regions.getFirst().id;
    }
}


