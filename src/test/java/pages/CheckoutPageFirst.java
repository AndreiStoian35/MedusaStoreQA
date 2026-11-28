package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class CheckoutPageFirst {

    private final Page page;
    private final Locator shippingAddressHeader;
    private final Locator shippingAddressForm;
    private final Locator firstNameFormField;
    private final Locator lastNameFormField;
    private final Locator shippingAddressFormField;
    private final Locator postalCodeFormField;
    private final Locator shippingCityFormField;
    private final Locator shippingEmailFormField;
    private final Locator continueToDeliveryBtn;
    private final Locator tableOfItems;
    private final Locator productTitles;
    private final Locator countrySelectField;

    public CheckoutPageFirst(Page page){
        this.page = page;
        this.shippingAddressHeader = page.getByRole(AriaRole.HEADING,
                new Page.GetByRoleOptions().setName("Shipping Address"));
        this.shippingAddressForm = page.locator("form");
        this.firstNameFormField = shippingAddressForm.getByTestId("shipping-first-name-input");
        this.lastNameFormField = shippingAddressForm.getByTestId("shipping-last-name-input");
        this.shippingAddressFormField = shippingAddressForm.getByTestId("shipping-address-input");
        this.postalCodeFormField = shippingAddressForm.getByTestId("shipping-postal-code-input");
        this.shippingCityFormField = shippingAddressForm.getByTestId("shipping-city-input");
        this.shippingEmailFormField = shippingAddressForm.getByTestId("shipping-email-input");
        this.continueToDeliveryBtn = page.getByTestId("submit-address-button");
        this.tableOfItems = page.getByTestId("items-table");
        this.productTitles = tableOfItems.getByTestId("product-title");
        this.countrySelectField = shippingAddressForm.getByTestId("shipping-country-select");
    }

    public Locator getShippingAddressHeader(){
        return shippingAddressHeader;
    }

    public Locator getShippingAddressFormFields(){
        return shippingAddressForm.getByRole(AriaRole.TEXTBOX);
    }
    public Locator getTableOfItems(){
        return tableOfItems;
    }
    public Locator getProductTitles(){
        return productTitles;
    }

    public CheckoutPageSecond fillAddressData(){

        firstNameFormField.fill("testFirstName");
        lastNameFormField.fill("testLastName");
        shippingAddressFormField.fill("testAddress");
        postalCodeFormField.fill("1111");
        shippingCityFormField.fill("testCity");
        countrySelectField.selectOption("Denmark");
        shippingEmailFormField.fill("test@email.com");

        continueToDeliveryBtn.click();

        return new CheckoutPageSecond(page);
    }






}
