package pageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BaseClass {
    public LoginPage(WebDriver driver){
        super(driver);
    }

    @FindBy(xpath = "//*[@id=\"site-title\"]/a/img")
    public static WebElement logo;
    @FindBy(id = "username")
    public static WebElement user_name;

    @FindBy(id = "password")
    public static WebElement pwd;

    @FindBy(xpath = "//*[@id=\"submit\"]")
    public static WebElement sign_in_button;



}
