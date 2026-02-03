package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxesPage extends BasePage {
    private static final String URL = "https://the-internet.herokuapp.com/checkboxes";
    private static final By CHECKBOXES = By.cssSelector("input[type='checkbox']");

    public CheckboxesPage(WebDriver driver) {
        super(driver);
    }

    public CheckboxesPage open() {
        navigateTo(URL);
        waitAndFind(CHECKBOXES);
        return this;
    }

    private List<WebElement> all() {
        return driver.findElements(CHECKBOXES);
    }

    public int count() {
        return all().size();
    }

    public boolean isSelected(int index) {
        return all().get(index).isSelected();
    }

    public void select(int index) {
        WebElement cb = all().get(index);
        if (!cb.isSelected()) {
            cb.click();
        }
    }

    public void deselect(int index) {
        WebElement cb = all().get(index);
        if (cb.isSelected()) {
            cb.click();
        }
    }
}
