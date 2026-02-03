package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;


public class LoginNegativeTest extends BaseTest {

    @Test(groups = "regression", description = "Неверный пароль")
    public void invalidPassword() {
        LoginPage page = new LoginPage(driver).open();

        page.login("tomsmith", "wrong_password");

        String flash = page.getFlashMessage();
        Assert.assertTrue(
                flash.contains("Your password is invalid!"),
                "Ожидалось сообщение об ошибке пароля, получено: " + flash
        );

        Assert.assertFalse(
                page.isLogoutVisible(),
                "Кнопка Logout не должна отображаться при неуспешном входе"
        );
    }

    @Test(groups = "regression", description = "Неверное имя пользователя")
    public void invalidUsername() {
        LoginPage page = new LoginPage(driver).open();

        page.login("invalid_user", "SuperSecretPassword!");

        String flash = page.getFlashMessage();
        Assert.assertTrue(
                flash.contains("Your username is invalid!"),
                "Ожидалось сообщение об ошибке логина, получено: " + flash
        );
    }

    @Test(groups = "regression", description = "Пустые поля логина и пароля")
    public void emptyCredentials() {
        LoginPage page = new LoginPage(driver).open();

        page.clickLogin();

        String flash = page.getFlashMessage();
        Assert.assertFalse(
                flash.isEmpty(),
                "При пустых полях должно быть сообщение об ошибке"
        );
    }
}
