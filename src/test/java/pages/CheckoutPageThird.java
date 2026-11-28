package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Pattern;

public class CheckoutPageThird {

    private final Page page;
    private final Locator manualPaymentOption;
    private final Locator submitPaymentBtn;

    public CheckoutPageThird(Page page) {
        this.page = page;
        this.manualPaymentOption = page.getByText("Manual Payment");
        this.submitPaymentBtn = page.getByTestId("submit-payment-button");
    }


    public Locator getManualPaymentOption(){
        return manualPaymentOption;
    }


    public CheckoutPageFinal choosePaymentOptionAndSubmit(){
        manualPaymentOption.click();
         submitPaymentBtn.click();

         return new CheckoutPageFinal(page);
    }




}
