package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.NoSuchElementException;

public class LoginPage {
    @FindBy(xpath = "//input[@name='username']")
    WebElement userName;
    @FindBy(xpath = "//input[@name='password']")
    WebElement password;
    @FindBy(xpath = "//button[@id='submit']")
    WebElement submit;
    @FindBy(xpath = "//div[@id='error']")
    WebElement error;
    @FindBy(xpath = "//h1[@class='post-title']")
    WebElement success;

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }


    public void setUserName() throws InterruptedException {
        Thread.sleep(2000);
        userName.sendKeys("student");
    }

    public void setPassword() throws InterruptedException {
        Thread.sleep(2000);
        password.sendKeys("Password123");
    }

    public void clickSubmit() throws InterruptedException {
        Thread.sleep(2000);
        submit.click();
    }

    public String getErrorMessage() {
        return error.getText();
    }

    public boolean isLoginSuccessful() {
        try {
            return success.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }
}
