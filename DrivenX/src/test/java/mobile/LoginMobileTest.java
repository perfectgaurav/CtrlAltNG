package mobile;

import com.nagarro.driven.base.BaseMobileTest;
import io.appium.java_client.AppiumBy;
import org.testng.annotations.Test;

public class LoginMobileTest extends BaseMobileTest {

    @Test
    public void testLogin() {
        driver.findElement(AppiumBy.accessibilityId("username")).sendKeys("admin");
        driver.findElement(AppiumBy.accessibilityId("password")).sendKeys("password123");
        driver.findElement(AppiumBy.accessibilityId("loginButton")).click();
    }
}
