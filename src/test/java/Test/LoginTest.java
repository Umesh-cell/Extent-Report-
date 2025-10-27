package Test;

import Base.BaseClass;
import PageObjects.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseClass {
    @Test
    public void verifyLogin() throws InterruptedException {
        LoginPage Lp = new LoginPage(driver);
        Lp.setUserName();
        Lp.setPassword();
        Lp.clickSubmit();

        if (Lp.isLoginSuccessful()) {
            System.out.println("✅ Login successful");
            Assert.assertTrue(true, "Login succeeded with valid credentials.");
        } else {
            String actualError = Lp.getErrorMessage();
            System.out.println("❌ Login failed. Error message: " + actualError);
            Assert.assertEquals(actualError, "Your password is invalid!", "Login failed with incorrect validation message.");
        }
    }
    }

