package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutPageSecond {
    private final Page page;
    private final Locator shippingOptionsSection;
    private final Locator allShippingOptions;
    private final Locator continueToPaymentBtn;

    public CheckoutPageSecond(Page page){
        this.page = page;
        this.shippingOptionsSection = page.getByTestId("delivery-options-container");
        this.allShippingOptions = shippingOptionsSection.getByTestId("delivery-option-radio");
        this.continueToPaymentBtn = page.getByTestId("submit-delivery-option-button");
    }

    public Locator getShippingOptionsSection(){
        return shippingOptionsSection;
    }

    public CheckoutPageThird selectDeliveryAndContinue(String optionName){
        allShippingOptions.filter(new Locator.FilterOptions().setHasText(optionName)).click();

        continueToPaymentBtn.click();

        return new CheckoutPageThird(page);

    }


}
