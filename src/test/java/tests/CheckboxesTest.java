package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckboxesPage;

public class CheckboxesTest extends BaseTest {

    @Test(groups = "smoke", description = "Количество чекбоксов на странице")
    public void checkboxesCount() {
        CheckboxesPage page = new CheckboxesPage(driver).open();

        int count = page.count();
        Assert.assertEquals(
                count, 2,
                "Ожидалось 2 чекбокса, найдено: " + count
        );
    }

    @Test(groups = "smoke", description = "Переключение первого чекбокса")
    public void toggleFirstCheckbox() {
        CheckboxesPage page = new CheckboxesPage(driver).open();

        boolean initial = page.isSelected(0);

        if (initial) {
            page.deselect(0);
            Assert.assertFalse(page.isSelected(0), "Чекбокс должен стать невыбранным");
        } else {
            page.select(0);
            Assert.assertTrue(page.isSelected(0), "Чекбокс должен стать выбранным");
        }
    }
}
