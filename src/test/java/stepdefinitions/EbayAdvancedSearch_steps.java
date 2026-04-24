package stepdefinitions;

import actions.Common_Actions;
import actions.EbayAdvancedSearch_Actions;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.Assert.fail;
import static stepdefinitions.Hooks.driver;

public class EbayAdvancedSearch_steps {
    Common_Actions common_actions;
    EbayAdvancedSearch_Actions ebayadvancedsearch_actions;
    public EbayAdvancedSearch_steps(Common_Actions common_actions , EbayAdvancedSearch_Actions ebayadvancedsearch_actions)
    {
        this.common_actions = common_actions;
        this.ebayadvancedsearch_actions = ebayadvancedsearch_actions;
    }

    @Given("I am on Ebay Advanced Search Page")
    public void i_am_on_ebay_advanced_search_page() {
       // System.setProperty("webdriver.chrome.driver","webdriver/chromedriver");
      //  driver= new ChromeDriver();
        //driver.get("https://www.ebay.com/sch/ebayadvsearch");
        common_actions.goToUrl("https://www.ebay.com/sch/ebayadvsearch");


    }
    @When("I click on Ebay logo")
    public void i_click_on_ebay_logo() {

       // driver.findElement(By.xpath("//a[@class='gh-logo']")).click();
        ebayadvancedsearch_actions.clickOnEbayLogo();
    }
    @Then("I am nevigate to Ebay Home Page")
    public void i_am_nevigate_to_ebay_home_page() {

        String expUrl= "https://www.ebay.com/";

       // String actualUrl= driver.getCurrentUrl();
        String actualUrl= common_actions.getCurrentPageUrl();
        System.out.println("actual-Url---" + actualUrl);
        if(!expUrl.equals(actualUrl))
        {
            fail("page not nevigated to the expected url");
        }

    }
    @When("I advanced search on iteam")
    public void i_advanced_search_on_iteam(DataTable dataTable) throws InterruptedException {
        //driver.findElement(By.xpath("//input[@id='_nkw']")).sendKeys(dataTable.cell(1,0));
        //driver.findElement(By.xpath("//input[@id='_ex_kw']")).sendKeys(dataTable.cell(1,1));
        //driver.findElement(By.xpath("//input[@name='_udlo']")).sendKeys(dataTable.cell(1,2));
        //driver.findElement(By.xpath("//input[@name='_udhi']")).sendKeys(dataTable.cell(1,3));
        //driver.findElement(By.xpath("//div[@class='adv-form__actions']//button[@type='submit'][normalize-space()='Search']")).click();
        ebayadvancedsearch_actions.enterSearchString(dataTable.cell(1,0));
        ebayadvancedsearch_actions.enterExcludeString(dataTable.cell(1,1));
        ebayadvancedsearch_actions.enterMinPrice(dataTable.cell(1,2));
        ebayadvancedsearch_actions.enterMaxPrice(dataTable.cell(1,3));
        ebayadvancedsearch_actions.clickOnSearchBtn();
        Thread.sleep(7000);


    }
}
