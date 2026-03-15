package steps;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CheckboxesSteps {

    private static final String URL = "https://the-internet.herokuapp.com/checkboxes";
    private static final By CHECKBOXES = By.cssSelector("input[type='checkbox']");

    @Given("the user opens the checkboxes page")
    public void theUserOpensTheCheckboxesPage() {
        Hooks.driver.get(URL);
    }

    @Then("checkbox {int} is checked")
    public void checkboxIsChecked(int checkboxNumber) {
        assertTrue("Se esperaba que el checkbox estuviera seleccionado", getCheckbox(checkboxNumber).isSelected());
    }

    @Then("checkbox {int} is unchecked")
    public void checkboxIsUnchecked(int checkboxNumber) {
        assertFalse("Se esperaba que el checkbox no estuviera seleccionado", getCheckbox(checkboxNumber).isSelected());
    }

    @When("the user clicks checkbox {int}")
    public void theUserClicksCheckbox(int checkboxNumber) {
        getCheckbox(checkboxNumber).click();
    }

    private WebElement getCheckbox(int checkboxNumber) {
        List<WebElement> checkboxes = Hooks.driver.findElements(CHECKBOXES);
        return checkboxes.get(checkboxNumber - 1);
    }
}
