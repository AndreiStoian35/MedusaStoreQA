package api.client;

import com.microsoft.playwright.APIRequestContext;
import com.microsoft.playwright.APIResponse;
import com.microsoft.playwright.options.RequestOptions;

public class MedusaAdminApiClient {

    private final APIRequestContext apiRequestContext;

    public MedusaAdminApiClient(APIRequestContext apiRequestContext) {
        this.apiRequestContext = apiRequestContext;
    }

    public APIResponse createProduct(RequestOptions requestOptions){
        return apiRequestContext.post("./products",requestOptions);
    }

    public APIResponse deleteProductDb(String productId){
        return apiRequestContext.delete("./qa/products/" + productId);
    }
    public APIResponse deleteProduct(String productId){
        return apiRequestContext.delete("./products/" + productId);
    }

    public APIResponse getAllSalesChannels(){
        return apiRequestContext.get("./sales-channels");
    }

    public APIResponse addRemoveProductFromChannel(String salesChannelId, RequestOptions requestOptions){
        return apiRequestContext.post("./sales-channels/" + salesChannelId + "/products", requestOptions);
    }

    public APIResponse publishProduct(String productId, RequestOptions requestOptions){
        return apiRequestContext.post("./products/" + productId,requestOptions);
    }

    public APIResponse createProductVariant(String productId,RequestOptions requestOptions){
        return apiRequestContext.post("./products/" + productId + "/variants", requestOptions);
    }
}
