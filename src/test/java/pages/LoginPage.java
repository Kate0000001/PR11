package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private static final String URL = "https://the-internet.herokuapp.com/login";

    private static final By USERNAME = By.id("username");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN_BUTTON = By.cssSelector("button.radius");
    private static final By FLASH = By.id("flash");
    private static final By LOGOUT_BUTTON = By.cssSelector("a.button.secondary.radius");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        navigateTo(URL);
        waitAndFind(USERNAME);
        return this;
    }

    public LoginPage typeUsername(String username) {
        fillField(USERNAME, username);
        return this;
    }

    public LoginPage typePassword(String password) {
        fillField(PASSWORD, password);
        return this;
    }

    public LoginPage clickLogin() {
        waitAndClick(LOGIN_BUTTON);
        return this;
    }

    public void login(String username, String password) {
        typeUsername(username);
        typePassword(password);
        clickLogin();
    }

    public String getFlashMessage() {
        return getText(FLASH);
    }

    public boolean isLogoutVisible() {
        return isElementDisplayed(LOGOUT_BUTTON);
    }
}
