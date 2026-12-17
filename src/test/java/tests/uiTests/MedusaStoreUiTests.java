package tests.uiTests;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Allure;
import io.qameta.allure.playwright.AllurePlaywright;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import pages.*;
import base.UiBaseTest;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.Objects;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

public class MedusaStoreUiTests extends UiBaseTest {

    HomePage homepage;
    ObjectMapper mapper = new ObjectMapper();

    @Test
    public void verifyHomepageVisibility() {
        homepage = Allure.step("Initialize the storefront page", () -> new HomePage(page));
        Allure.step("Open the storefront homepage", () -> homepage.navigateToHomepage());

        Allure.step("Verify the storefront URL and page content", () -> {
            assertThat(page).hasURL(Pattern.compile("/store"));
            assertThat(page).not().hasURL("error");
            assertThat(homepage.getSearchBar()).isVisible();
            assertThat(homepage.getVisibleProductsContainer()).isVisible();
            assertFalse(homepage.getEachProductWrapper().all().isEmpty());
            assertThat(homepage.getSortByContainer()).isVisible();
            assertThat(homepage.getStorePageTitle()).hasText("All products");
        });
    }

    @Test
    public void verifySearchBar() {
        homepage =  new HomePage(page);


        adminApiTestSteps.createPublishedProductTestData();

        Allure.step("Open the storefront homepage", () -> homepage.navigateToHomepage());


        Allure.step("Search for product: " + testContext.productName, () -> homepage.searchItemByName(testContext.productName));

        Allure.step("Verify the search results contain: " + testContext.productName,
                () -> assertThat(homepage.getVisibleProductsContainer().nth(0)).containsText(testContext.productName));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "Title: A -> Z",
            "Title: Z -> A",
            "Price: Low -> High",
            "Price: High -> Low"
    })
    public void sortItemsByNameAsc(String sortType) throws InterruptedException {

        for (int i = 0; i < 4; i++) {
            adminApiTestSteps.createPublishedProductTestData();
            Thread.sleep(200);
        }

        homepage =  new HomePage(page);
        Allure.step("Open the storefront homepage", () -> homepage.navigateToHomepage());


        Allure.step("Verify products are available before sorting", () -> {
            assertThat(homepage.getVisibleProductsContainer()).isVisible();
            assertThat(homepage.getEachProductWrapper()).not().hasCount(0);
        });

        List<String> sortedItemsName = Allure.step("Capture expected product order for: " + sortType,
                () -> homepage.getSortedItems(sortType));


        Allure.step("Sort products by: " + sortType, () -> homepage.sortItemsBy(sortType));

        Allure.step("Verify the sorted product order", () -> {
            assertThat(page).hasURL(Pattern.compile("sortBy"));
            assertThat(homepage.getVisibleProductsContainer()).isVisible();
            assertThat(homepage.getEachProductWrapper()).not().hasCount(0);

            for (int i = 0; i < homepage.getEachProductWrapper().count(); i++) {
                assertThat(homepage.getEachProductWrapper().nth(i)).isVisible();



                assertTrue(Objects.requireNonNull(homepage.getEachProductWrapper().all().get(i).textContent())
                        .contains(sortedItemsName.get(i)));
            }


        });
    }

    @Test
    public void performUiCheckout() {

        adminApiTestSteps.createPublishedProductTestData();

        homepage = Allure.step("Initialize the storefront page", () -> new HomePage(page));
        Allure.step("Open the storefront homepage", () -> homepage.navigateToHomepage());


        ProductPage productPage = Allure.step("Open a product from the storefront",
                () -> homepage.openProductByName(testContext.productName));

        Allure.step("Verify the product details are displayed", () -> {
            assertThat(page).hasURL(Pattern.compile("/products/"));
            assertThat(productPage.getProductTitle()).isVisible();
            assertThat(productPage.getProductPrice()).isVisible();
            assertThat(productPage.getAddToCartButton()).isVisible();
        });
        Allure.step("Capture the selected product details", () -> {
            testContext.productName = productPage.getProductTitle().textContent();
            testContext.productPrice = productPage.getProductPrice().textContent();
        });

        Allure.step("Add the selected product to the cart",
                () -> productPage.getAddToCartButton().click());
        Allure.step("Verify the cart confirmation popup is displayed", () -> {
            assertThat(productPage.getCartPopUp()).isVisible();
            assertThat(productPage.getGoToCartBtn()).isVisible();
        });

        CartPage cartPage = Allure.step("Open the cart from the confirmation popup",
                productPage::goToCartFromPopUp);
        Allure.step("Verify the cart contains the selected product", () -> {
            assertThat(page).hasTitle("Cart");
            assertThat(page).hasURL(Pattern.compile("/cart"));
            assertThat(cartPage.getAllCartProducts()).not().isEmpty();
            assertThat(cartPage.getLatestCartItem()).isVisible();
            assertThat(cartPage.extractProductTitle(cartPage.getLatestCartItem())).hasText(testContext.productName);
            assertThat(cartPage.extractProductPrice(cartPage.getLatestCartItem())).hasText(testContext.productPrice);
        });

        CheckoutPageFirst checkoutPageFirst = Allure.step("Proceed from the cart to checkout",
                cartPage::goToCheckoutFromCart);
        Allure.step("Verify the shipping address form and checkout summary", () -> {
            assertThat(page).hasURL(Pattern.compile("/checkout\\?step=address"));
            assertThat(checkoutPageFirst.getShippingAddressHeader()).isVisible();
            assertThat(checkoutPageFirst.getShippingAddressFormFields()).hasCount(9);
            assertThat(checkoutPageFirst.getTableOfItems()).isVisible();
            assertThat(checkoutPageFirst.getProductTitles()).containsText(testContext.productName);
        });

        CheckoutPageSecond checkoutPageSecond = Allure.step("Complete the shipping address",
                checkoutPageFirst::fillAddressData);
        Allure.step("Verify the delivery step and available shipping options", () -> {
            assertThat(page).hasURL(Pattern.compile("checkout\\?step=delivery"));
            assertThat(checkoutPageSecond.getShippingOptionsSection()).isVisible();
        });

        CheckoutPageThird checkoutPageThird = Allure.step("Select standard shipping",
                () -> checkoutPageSecond.selectDeliveryAndContinue("Standard Shipping"));
        Allure.step("Verify the payment step and payment option", () -> {
            assertThat(page).hasURL(Pattern.compile("checkout\\?step=payment"));
            assertThat(checkoutPageThird.getManualPaymentOption()).isVisible();
        });

        CheckoutPageFinal checkoutPageFinal = Allure.step("Select payment and review the order",
                checkoutPageThird::choosePaymentOptionAndSubmit);
        Allure.step("Verify the order review notice is displayed",
                () -> assertThat(checkoutPageFinal.getReviewNotice()).isVisible());

        OrderConfirmedPage orderConfirmedPage = Allure.step("Place the order",
                checkoutPageFinal::placeOrder);
        Allure.step("Verify the order confirmation and purchased product", () -> {
            assertThat(orderConfirmedPage.getOrderConfirmedContainer()).containsText("Thank you");
            assertThat(orderConfirmedPage.getOrderConfirmedContainer())
                    .containsText("order was placed successfully");
            assertThat(orderConfirmedPage.getProductLocatorByName(testContext.productName)).isVisible();
            assertThat(orderConfirmedPage.getProductUnitPriceByName(testContext.productName))
                    .hasText(testContext.productPrice);
        });
    }

    @Test
    public void verifyProductIsCreated(){
        adminApiTestSteps.createPublishedProductTestData();

        homepage = new HomePage(page);
        homepage.navigateToHomepage();
        Locator product = homepage.getEachProductWrapper()
                .filter(new Locator.FilterOptions()
                        .setHasText(testContext.productName));

        assertThat(product).containsText(testContext.productName);
        Double expectedProductPrice = (double) Math.round(Double.parseDouble(testContext.variantPrice));
        Double actualProductPrice = (double) Math.round(homepage.getProductPrice(product));

        assertEquals(expectedProductPrice, actualProductPrice);





    }
}
