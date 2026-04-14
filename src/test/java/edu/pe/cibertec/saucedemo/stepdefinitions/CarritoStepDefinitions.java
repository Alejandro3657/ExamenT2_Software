package edu.pe.cibertec.saucedemo.stepdefinitions;
import edu.pe.cibertec.saucedemo.questions.TheCart;
import edu.pe.cibertec.saucedemo.tasks.AgregarAlCarrito;
import edu.pe.cibertec.saucedemo.tasks.RemoverDelCarrito;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnStage;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static org.hamcrest.Matchers.*;

public class CarritoStepDefinitions {

    @When("she adds the product {string} to the cart")
    public void agregarProductoAlCarrito(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                AgregarAlCarrito.elProducto(producto)
        );
    }

    @When("she removes the product {string} from the cart")
    public void eliminarProductoDelCarrito(String producto) {
        OnStage.theActorInTheSpotlight().attemptsTo(
                RemoverDelCarrito.elProducto(producto)
        );
    }

    @Then("the cart icon should display {string}")
    public void verificarContadorCarrito(String cantidad) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.value(), equalTo(cantidad))
        );
    }

    @Then("the cart should contain {string} and {string}")
    public void verificarProductosEnCarrito(String p1, String p2) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.contains(p1, p2), is(true))
        );
    }

    @Then("the cart should only contain {string}")
    public void verificarUnSoloProducto(String producto) {
        OnStage.theActorInTheSpotlight().should(
                seeThat(TheCart.containsOnly(producto), is(true))
        );
    }
}