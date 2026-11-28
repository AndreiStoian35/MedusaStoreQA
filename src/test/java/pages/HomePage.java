package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import utils.ConfigReader;
import utils.UiUtils;

import java.util.*;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class HomePage {

    private final Page page;
    private final Locator storePageTitle;
    private final Locator productsList;
    private final Locator product;
    private final Locator searchBar;
    private final Locator sortByContainer;

    public HomePage (Page page){
        this.page = page;
        this.storePageTitle = page.getByTestId("store-page-title");
        this.productsList = page.getByTestId("products-list");
        this.product = page.getByTestId("product-wrapper");
        this.searchBar = page.getByTestId("store-search-input");
        this.sortByContainer = page.getByTestId("sort-by-container");
    }

    public void navigateToHomepage(){
         page.navigate(ConfigReader.uiBaseUrl());
         assertThat(getVisibleProductsContainer()).isVisible();
    }


    public Locator getStorePageTitle() {
        return storePageTitle;
    }

    public Locator getEachProductWrapper() {
        return product;
    }
    public Locator getVisibleProductsContainer(){
        return productsList;
    }

    public Locator getSearchBar() {
        return searchBar;
    }

    public Locator getSortByContainer() {
        return sortByContainer;
    }


    public void searchItemByName(String itemName){

         searchBar.fill(itemName);
    }

    public void sortItemsBy(String sortType){
        sortByContainer.getByTestId("radio-label").filter(new Locator.FilterOptions().setHasText(sortType)).click();
    }

    public List<String> getVisibleItemNames(){

        return productsList.getByTestId("product-title").allInnerTexts();
    }
    public List<String> getVisibleItemsPrices(){
        return productsList.getByTestId("price").allInnerTexts();
    }

    public List<String> getSortedItems(String sortType) {

        List<String> itemsNameList = getVisibleItemNames();
        List<String> itemsPriceList = getVisibleItemsPrices();

        return switch (sortType) {
            case "Title: A -> Z" ->{

                itemsNameList.sort(Comparator.naturalOrder());
                yield itemsNameList;

            }

            case "Title: Z -> A" ->
                    {

                        itemsNameList.sort(Comparator.reverseOrder());
                        yield itemsNameList;

                    }

            case "Price: Low -> High" ->{

                    itemsPriceList
                            .sort(Comparator.comparingDouble(
                                    price -> Double.parseDouble(price.replace("€", ""))
                            ));

                    yield  itemsPriceList;
            }

            case "Price: High -> Low" ->
            {
                itemsPriceList
                        .sort(Comparator.comparingDouble(
                                price -> Double.parseDouble(price.replace("€", ""))
                        ));

                yield itemsPriceList.reversed();

            }

            default -> throw new IllegalArgumentException("Invalid sort type: " + sortType);
        };
    }

    public ProductPage openRandomProduct(){

        Random random = new Random();

       Locator product = getEachProductWrapper().nth(random.nextInt(getEachProductWrapper().count()));

       product.click();


        return new ProductPage(page);
    }

    public ProductPage openProductByName(String productName){

        page.getByText(productName).click();
        return new ProductPage(page);

    }

    public String getProductTitle(Locator productLocator){
        return productLocator.getByTestId("product-title").textContent();
    }
    public Double getProductPrice(Locator productLocator){
        return UiUtils.getPriceAsDouble(Objects.requireNonNull(productLocator.getByTestId("price").textContent()));
    }

}
