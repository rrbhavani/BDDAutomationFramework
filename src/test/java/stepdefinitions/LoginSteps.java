package stepdefinitions;

import helper.TestData;
import module.SignIn;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import io.github.bonigarcia.WebDriverManager;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.TestException;
import pageObject.LoginPage;

public class LoginSteps {
    private WebDriver driver;
    private String url = "https://practicetestautomation.com/practice-test-login/";
    // Initialize WebDriver and open the browser
    @Before
    public void setup() {
        driver = new ChromeDriver();

    }

    // Step definition for "Given the user is on the login page"
    @Given("the user is on the login page")
    public void userOnLoginPage() throws Exception {
        if (!this.driver.getCurrentUrl().equals(this.url)) {
            this.driver.get(this.url);
        }
    }

    //Step definition for "When the user enters valid username and password"
    @When("the user enters valid username and password")
    public void userEntersValidCredentials() throws Exception {
        PageFactory.initElements(driver, LoginPage.class);
        //signIn.Execute(driver,datamap);
        Assert.assertEquals(true, LoginPage.logo.isDisplayed());
        System.out.println("STEP: Logo Found");

        Assert.assertEquals(true, LoginPage.user_name.isDisplayed());
        System.out.println("Username Textbox found");

        Assert.assertEquals(true, LoginPage.pwd.isDisplayed());
        System.out.println("Password Textbox found");

        Assert.assertEquals(true, LoginPage.sign_in_button.isDisplayed());
        System.out.println("Submit Button found");

        String[] credentials = TestData.getCredentials();

        SignIn.execute(driver, credentials);


     /*   loginPage.user_name.sendKeys("data[0]");



         WebElement userName = this.driver.findElement(By.id("username"));
        user_name.sendKeys("data[0]");

        WebElement passWord = this.driver.findElement(By.id("password"));
        passWord.sendKeys("data[1]");

        WebElement loginBtn = this.driver.findElement(By.xpath("//*[@id=\"submit\"]")) ;
        loginBtn.click();*/
    }

    // Step definition for "Then the user should be redirected to the homepage"
    @Then("the user should be redirected to the homepage")
    public void userRedirectedToHomepage() {
        String currentUrl = driver.getCurrentUrl();
        assert currentUrl.equals("https://practicetestautomation.com/practice-test-login/");
    }

    // Cleanup after each test
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
