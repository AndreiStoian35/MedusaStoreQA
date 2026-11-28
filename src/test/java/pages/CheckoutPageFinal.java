package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPageFinal {
    private final Page page;
    private final Locator reviewNotice;
    private final Locator placeOrderBtn;

    public CheckoutPageFinal(Page page){
        this.page = page;
        this.reviewNotice = page.locator("//*[contains(text(),'understand and accept our Terms of Use')]");
        this.placeOrderBtn = page.getByTestId("submit-order-button");
    }

    public Locator getReviewNotice(){
        return reviewNotice;
    }

    public OrderConfirmedPage placeOrder(){
        placeOrderBtn.click();
        return new OrderConfirmedPage(page);
    }
}
