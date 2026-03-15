package steps;

import static org.junit.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HorizontalSliderSteps {

    private static final String URL = "https://the-internet.herokuapp.com/horizontal_slider";
    private static final By SLIDER = By.cssSelector("input[type='range']");
    private static final By VALUE = By.id("range");

    private double valorInicial;
    private double valorDespuesDeMoverDerecha;
    private double valorActual;

    @Given("the user opens the horizontal slider page")
    public void abrirPaginaDelSliderHorizontal() {
        Hooks.driver.get(URL);
        valorActual = obtenerValorActual();
    }

    @When("the user moves the slider {int} steps to the right")
    public void moverSliderHaciaLaDerecha(int pasos) {
        valorInicial = valorActual;
        moverSlider(pasos);
        valorDespuesDeMoverDerecha = valorActual;
    }

    @Then("the slider value increases")
    public void validarQueElValorAumenta() {
        assertTrue("Se esperaba que el valor aumentara", valorDespuesDeMoverDerecha > valorInicial);
    }

    @When("the user moves the slider {int} steps to the left")
    public void moverSliderHaciaLaIzquierda(int pasos) {
        valorInicial = valorActual;
        moverSlider(-pasos);
    }

    @Then("the slider value decreases")
    public void validarQueElValorDisminuye() {
        assertTrue("Se esperaba que el valor disminuyera", valorActual < valorInicial);
    }

    private void moverSlider(int pasos) {
        WebElement slider = Hooks.driver.findElement(SLIDER);
        int desplazamiento = calcularDesplazamiento(slider, pasos);
        double valorAnterior = valorActual;

        new Actions(Hooks.driver)
            .clickAndHold(slider)
            .moveByOffset(desplazamiento, 0)
            .release()
            .perform();

        new WebDriverWait(Hooks.driver, java.time.Duration.ofSeconds(10)).until(valorCambiaDesde(valorAnterior));
        valorActual = obtenerValorActual();
    }

    private int calcularDesplazamiento(WebElement slider, int pasos) {
        double minimo = Double.parseDouble(slider.getAttribute("min"));
        double maximo = Double.parseDouble(slider.getAttribute("max"));
        double paso = Double.parseDouble(slider.getAttribute("step"));
        int cantidadDeSaltos = (int) ((maximo - minimo) / paso);
        double pixelesPorPaso = (double) slider.getSize().getWidth() / cantidadDeSaltos;
        return (int) Math.round(pixelesPorPaso * pasos);
    }

    private ExpectedCondition<Boolean> valorCambiaDesde(double valorAnterior) {
        return driver -> Double.compare(obtenerValorActual(), valorAnterior) != 0;
    }

    private double obtenerValorActual() {
        return Double.parseDouble(Hooks.driver.findElement(VALUE).getText());
    }
}
