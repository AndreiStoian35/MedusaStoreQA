package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class OrderConfirmedPage {
    private final Page page;
    private final Locator orderConfirmedContainer;
    private final Locator productsTable;
    private final Locator allCheckedProducts;

    public OrderConfirmedPage(Page page){
        this.page = page;
        this.orderConfirmedContainer = page.getByTestId("order-complete-container");
        this.productsTable = page.getByTestId("products-table");
        this.allCheckedProducts = page.getByTestId("product-row");
    }

    public Locator getOrderConfirmedContainer(){
        return orderConfirmedContainer;
    }

    public Locator getProductLocatorByName(String productName){
        return allCheckedProducts.filter(new Locator.FilterOptions().setHasText(productName));
    }

    public Locator getProductUnitPriceByName(String productName){
        return getProductLocatorByName(productName).getByTestId("product-unit-price");
    }

    public Locator getProductTotalPriceByName(String productName){
        return getProductLocatorByName(productName).getByTestId("product-price");
    }


}
