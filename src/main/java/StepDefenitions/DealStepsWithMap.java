package StepDefenitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Map;

public class DealStepsWithMap {
    WebDriver driver;

    @Given("^user is already on login page$")
    public void user_is_already_on_login_page()  {
        String Basepath = System.getProperty("user.dir");
        System.setProperty("webdriver.chrome.driver",Basepath+"\\Drivers\\chromedriver.exe");
        driver=new ChromeDriver();
        driver.get("https://ui.cogmento.com/");
        driver.manage().window().maximize();
    }
    @When("^title of login page is free crm$")
    public void title_of_login_page_is_free_crm()  {
        String title = driver.getTitle();
        System.out.println(title);
        Assert.assertEquals("Free CRM",title);
    }

    @Then("user enters username and Password")
    public void user_enters_username_and_password(DataTable creds){
       for(Map<String, String> data : creds.asMaps(String.class, String.class)){
           driver.findElement(By.xpath("//input[@name='email']")).sendKeys(data.get("username"));
           driver.findElement(By.xpath("//input[@name='password']")).sendKeys(data.get("password"));
           driver.findElement(By.xpath("//div[@class='ui fluid large blue submit button']")).click();
       }


    }

    @And("^user is on homepage$")
    public void user_is_on_homepage()  {
        String title = driver.getTitle();
        Assert.assertEquals("Free CRM",title);
        System.out.println(title);
    }
    @Then("user moves to deals page")
    public void user_moves_to_deals_page() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Actions actions = new Actions(driver);

        By dealsWrapper = By.xpath("//a[@href='/deals']/parent::div");
        By dealsButton = By.xpath("//a[@href='/deals']/following-sibling::button");

        // Wait for wrapper
        WebElement wrapper = wait.until(
                ExpectedConditions.visibilityOfElementLocated(dealsWrapper)
        );

        // Scroll into view (important for fixed sidebar)
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView(true);", wrapper);

        // Hover on full wrapper
        actions.moveToElement(wrapper)
                .pause(Duration.ofSeconds(1))
                .perform();

        // Wait for button after hover
        WebElement button = wait.until(
                ExpectedConditions.visibilityOfElementLocated(dealsButton)
        );

        button.click();
    }
    @Then("user enters deal details")
    public void user_enters_deal_details(DataTable details) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        Actions actions = new Actions(driver);

        By titleField = By.name("title");
        By amountField = By.name("amount");
        By probabilityField = By.name("probability");
        By commissionField = By.name("commission");
        By saveButton = By.xpath("//button[contains(@class,'linkedin button')]");

        By dealsWrapper = By.xpath("//a[@href='/deals']/ancestor::div[contains(@class,'menu-item-wrapper')]");
        By dealsButton = By.xpath("//a[@href='/deals']/following-sibling::button");

        for (Map<String, String> data : details.asMaps(String.class, String.class)) {

            wait.until(ExpectedConditions.visibilityOfElementLocated(titleField)).clear();
            driver.findElement(titleField).sendKeys(data.get("title"));

            driver.findElement(amountField).clear();
            driver.findElement(amountField).sendKeys(data.get("amount"));

            driver.findElement(probabilityField).clear();
            driver.findElement(probabilityField).sendKeys(data.get("probablity"));

            driver.findElement(commissionField).clear();
            driver.findElement(commissionField).sendKeys(data.get("comission"));

            // Click Save
            wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();

            // Wait until page reloads (important)
            wait.until(ExpectedConditions.invisibilityOfElementLocated(saveButton));

            // Navigate again to Deals for next iteration
            WebElement wrapper = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(dealsWrapper)
            );

            actions.moveToElement(wrapper)
                    .pause(Duration.ofSeconds(1))
                    .perform();

            wait.until(ExpectedConditions.elementToBeClickable(dealsButton)).click();
        }
    }
    @Then("^close the browser$")
    public void close_the_browser(){

        driver.quit();
    }

}
