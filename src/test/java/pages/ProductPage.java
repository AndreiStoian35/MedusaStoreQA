package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class ProductPage {

    private final Page page;
    private final Locator productTitle;
    private final Locator addToCartButton;
    private final Locator productPrice;
    private final Locator goToCartBtn;
    private final Locator cartPopUp;


    public ProductPage(Page page){
        this.page = page;
        this.productTitle = page.locator("h1[data-testid='product-title']");
        this.productPrice = page.getByTestId("product-price");
        this.addToCartButton = page.getByTestId("add-product-button");
        this.goToCartBtn = page.getByTestId("go-to-cart-button");
        this.cartPopUp = page.getByTestId("nav-cart-dropdown");
    }

    public Locator getProductTitle() {
        return productTitle;
    }

    public Locator getAddToCartButton() {
        return addToCartButton;
    }

    public Locator getProductPrice() {
        return productPrice;
    }

    public Locator getGoToCartBtn(){
        return goToCartBtn;
    }

    public Locator getCartPopUp(){
        return cartPopUp;
    }


    public CartPage goToCartFromPopUp(){

        goToCartBtn.click();

        return new CartPage(page);
    }
}
