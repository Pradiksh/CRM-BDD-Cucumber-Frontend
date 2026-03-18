//package StepDefenitions;
//
//
//import io.cucumber.java.en.And;
//import io.cucumber.java.en.Given;
//import io.cucumber.java.en.Then;
//import io.cucumber.java.en.When;
//import org.junit.Assert;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//import java.time.Duration;
//
//public class StepDefenitions {
//    WebDriver driver;
//
//    @Given("^user is already on login page$")
//    public void user_is_already_on_login_page()  {
//       String Basepath = System.getProperty("user.dir");
//        System.setProperty("webdriver.chrome.driver",Basepath+"\\Drivers\\chromedriver.exe");
//       driver=new ChromeDriver();
//       driver.get("https://ui.cogmento.com/");
//       driver.manage().window().maximize();
//    }
//
//    @When("^title of login page is free crm$")
//    public void title_of_login_page_is_free_crm()  {
//String title = driver.getTitle();
//System.out.println(title);
//        Assert.assertEquals("Cogmento CRM",title);
//    }
//
//    @Then("^user enters \"(.*)\" and \"(.*)\"$")
//    public void user_enters_username_and_password(String username, String Password)  {
//        driver.findElement(By.xpath("//input[@name='email']")).sendKeys(username);
//        driver.findElement(By.xpath("//input[@name='password']")).sendKeys(Password);
//        driver.findElement(By.xpath("//div[@class='ui fluid large blue submit button']")).click();
//
//    }
//
//    @And("^user is on homepage$")
//    public void user_is_on_homepage()  {
//String title = driver.getTitle();
//Assert.assertEquals("Cogmento CRM",title);
//System.out.println(title);
//    }
//    @Then("^user moves to contact page$")
//    public void user_moves_to_contact_page() {
//        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
//        WebElement elem = driver.findElement(By.xpath("//i[@class='users icon']"));
//     Actions act  = new Actions(driver);
//       WebDriverWait wt = new WebDriverWait(driver,Duration.ofSeconds(10));
//       wt.until(ExpectedConditions.visibilityOf(elem));
//        act.moveToElement(elem).build().perform();
//        WebElement Elem2 = driver.findElement(By.xpath("//a[@href='/contacts']/following-sibling::button[@class='ui mini basic icon button']"));
//        wt.until(ExpectedConditions.visibilityOf(Elem2));
//        act.moveToElement(Elem2).build().perform();
//        Elem2.click();
//    }
//    @Then("^user enters contact details \"(.*)\" and \"(.*)\"$")
//    public void user_enters_contact_details_(String firstname, String lastname) {
//        driver.findElement(By.xpath("//input[@name='first_name']")).sendKeys(firstname);
//        driver.findElement(By.xpath("//input[@name='last_name']")).sendKeys(lastname);
//        driver.findElement(By.xpath("//button[@class='ui linkedin button']")).click();
//
//    }
//    @Then("^close the browser$")
//    public void close_the_browser(){
//
//        driver.quit();
//    }
//
//
//
//}
