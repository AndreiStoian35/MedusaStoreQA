package utils;

import api.client.MedusaStoreApiClient;
import com.microsoft.playwright.APIResponse;
import api.data.AllProductsDTO;
import api.data.AllRegionsDTO;
import tools.jackson.databind.ObjectMapper;

public class ApiUtils{

    ObjectMapper mapper  = new ObjectMapper();

    public MedusaStoreApiClient medusaStoreApi;

    public ApiUtils(MedusaStoreApiClient medusaStoreApi){
        this.medusaStoreApi = medusaStoreApi;
    }

//    public String extractProductId(){
//        APIResponse response = medusaStoreApi.getAllProducts();
//
//        String responseBody = response.text();
//
//        AllProductsDTO allProductObjects  = mapper.readValue(responseBody,
//                AllProductsDTO.class);
//
//        return allProductObjects.products.getFirst().id;
//    }
//
//    public String extractRegionId(){
//        APIResponse response = medusaStoreApi.getAllRegions();
//        AllRegionsDTO allRegions = mapper.readValue(response.text(), AllRegionsDTO.class);
//
//        return allRegions.regions.getFirst().id;
//    }
}
