package stepdefinitions;

import actions.Common_Actions;
import actions.EbayHome_Actions;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.bytebuddy.asm.Advice;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

import static org.junit.Assert.fail;


public class EbayHome_Steps {
    Common_Actions common_actions;
    EbayHome_Actions ebayhome_actions;

  public EbayHome_Steps(Common_Actions common_actions,EbayHome_Actions ebayhome_actions){
      this.common_actions=common_actions;
      this.ebayhome_actions=ebayhome_actions;


  }

    @Given("I am on Ebay Home Page")
    public void i_am_on_ebay_home_page() {
        //driver.get("https://www.ebay.com/");
        common_actions.goToUrl("https://www.ebay.com/");
    }

    @When("I click on Advance link")
    public void i_click_on_advance_link() {
        //driver.findElement(By.linkText("Advanced")).click();
        ebayhome_actions.clickAdvancedLink();
    }

    @Then("I navigate to Advanced Search Page")
    public void i_navigate_to_advanced_search_page() {
        String expUrl = "https://www.ebay.com/sch/ebayadvsearch";
        //String actUrl = driver.getCurrentUrl();
        String actUrl = common_actions.getCurrentPageUrl();
        if (!expUrl.equals(actUrl)) {
            fail("Page not navigated to the expected URL");
        }
    }

    @When("I search {string}")
    public void i_search_iphone(String str1) {
       // driver.findElement(By.xpath("//input[@id='gh-ac']")).sendKeys(str1);
       // driver.findElement(By.xpath("//button[@id='gh-search-btn']")).click();
       ebayhome_actions.searchAnItem(str1);
       ebayhome_actions.clickSearchButton();

    }

    @Then("I validate {int} search result")
    public void i_validate_search_result(int count) {
        //String itemCount= driver.findElement(By.cssSelector("div[class='srp-controls__control srp-controls__count'] span:nth-child(1)")).getText().trim();
        //String itemCount2 = itemCount.replace("," , "");
        //int itemCountInt =Integer.parseInt(itemCount2);
        int itemCountInt = ebayhome_actions.getSeatchItemsCount();
        if(itemCountInt <= count) {
            fail("Less than 1000 results shown");
        }

    }
    @When("I search {string} in {string} category")
    public void i_search_in_category(String string, String string2) throws InterruptedException {
       // driver.findElement(By.xpath("//input[@id='gh-ac']")).sendKeys(string);
        //driver.findElement(By.xpath("//select[@id='gh-cat']")).click();
       // List<WebElement> cat = driver.findElements(By.xpath("//select[@id='gh-cat']/option"));
        //for(WebElement x : cat){
          //  if(x.getText().trim().toLowerCase().equals(string2.toLowerCase())){
            //    x.click();
              //  break;
        ebayhome_actions.searchAnItem(string);
        ebayhome_actions.selectCategoryOption(string2);
        //driver.findElement(By.xpath("//button[@id='gh-search-btn']")).click();
        ebayhome_actions.clickSearchButton();
        Thread.sleep(1000);
    }
    @When("I click on {string}")
    public void i_click_on(String string) throws InterruptedException {
        //driver.findElement(By.linkText(string)).click();
        ebayhome_actions.clickOnLinkByText(string);
        Thread.sleep(3000);

    }

    @Then("I validate that page nevigates to {string} and tital contains {string}")
    public void iValidateThatPageNevigatesToAndTitalContains(String url, String title) {
       // String actUrl= driver.getCurrentUrl();
       // String actTitle = driver.getTitle();
        String actUrl= common_actions.getCurrentPageUrl();
        String actTitle = common_actions.getCurrentPageTitle();
        if(!actUrl.equals(url))

        {
            fail("Page not nevigated to expected url: " + url);
        }
        if(actTitle.contains(title))
        {
            fail("Title Mismatch");
        }
    }
}
