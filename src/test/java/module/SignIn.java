package module;

import org.openqa.selenium.WebDriver;
import pageObject.LoginPage;



public class SignIn {
    public static void execute(WebDriver driver, String[] credentials) throws Exception{

        LoginPage.user_name.sendKeys(credentials[0]);
        System.out.println("Username extracted is "+ credentials[0]);
        LoginPage.pwd.sendKeys(credentials[1]);
        System.out.println("Password extracted is "+ credentials[1]);
        LoginPage.sign_in_button.click();
    }
}
