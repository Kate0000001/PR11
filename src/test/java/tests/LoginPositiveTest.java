package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginPositiveTest extends BaseTest {

    @Test(groups = "smoke", description = "Успешный вход с валидными учетными данными")
    public void successfulLogin() {
        LoginPage page = new LoginPage(driver).open();

        page.login("tomsmith", "SuperSecretPassword!");

        String flash = page.getFlashMessage();
        Assert.assertTrue(
                flash.contains("You logged into a secure area!"),
                "Ожидалось сообщение об успешном входе, получено: " + flash
        );

        Assert.assertTrue(
                page.isLogoutVisible(),
                "Кнопка Logout должна отображаться после успешного логина"
        );

        Assert.assertTrue(
                page.getCurrentUrl().contains("/secure"),
                "URL после логина должен содержать /secure, текущий: " + page.getCurrentUrl()
        );
    }
}
