package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CartPage {

    private final Page page;
    private final Locator productsInCart;
    private final Locator checkoutButton;

    public CartPage(Page page){
        this.page = page;
        this.productsInCart = page.getByTestId("product-row");
        this.checkoutButton = page.getByTestId("checkout-button");
    }


    public Locator getLatestCartItem(){
       return productsInCart.all().getLast();
    }
    public Locator getAllCartProducts(){
        return productsInCart;
    }

    public Locator extractProductTitle(Locator locator){
        return locator.getByTestId("product-title");
    }

    public Locator extractProductPrice(Locator locator){
        return locator.getByTestId("product-unit-price");
    }

    public Locator extractProductTotal(Locator locator){
        return locator.getByTestId("product-price");
    }

    public CheckoutPageFirst goToCheckoutFromCart(){
        checkoutButton.click();
        return new CheckoutPageFirst(page);
    }

}
