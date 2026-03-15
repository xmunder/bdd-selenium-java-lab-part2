package steps;

import static org.junit.Assert.assertEquals;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DragAndDropSteps {

    private static final String URL = "https://the-internet.herokuapp.com/drag_and_drop";
    private static final By COLUMNS = By.cssSelector("#columns .column");
    private static final String DRAG_AND_DROP_SCRIPT =
        "const source = arguments[0];" +
        "const target = arguments[1];" +
        "const dataTransfer = new DataTransfer();" +
        "source.dispatchEvent(new DragEvent('dragstart', { dataTransfer, bubbles: true }));" +
        "target.dispatchEvent(new DragEvent('drop', { dataTransfer, bubbles: true }));" +
        "source.dispatchEvent(new DragEvent('dragend', { dataTransfer, bubbles: true }));";

    @Given("the user opens the drag and drop page")
    public void theUserOpensTheDragAndDropPage() {
        Hooks.driver.get(URL);
    }

    @Then("column {word} is displayed on the left")
    public void columnIsDisplayedOnTheLeft(String expectedHeader) {
        assertEquals(expectedHeader, getColumnHeader(0));
    }

    @Then("column {word} is displayed on the right")
    public void columnIsDisplayedOnTheRight(String expectedHeader) {
        assertEquals(expectedHeader, getColumnHeader(1));
    }

    @When("the user drags column A to column B")
    public void theUserDragsColumnAToColumnB() {
        WebElement source = getColumnElement(0);
        WebElement target = getColumnElement(1);
        ((JavascriptExecutor) Hooks.driver).executeScript(DRAG_AND_DROP_SCRIPT, source, target);
    }

    private String getColumnHeader(int index) {
        return getColumnElement(index).findElement(By.tagName("header")).getText().trim();
    }

    private WebElement getColumnElement(int index) {
        List<WebElement> columns = Hooks.driver.findElements(COLUMNS);
        return columns.get(index);
    }
}
