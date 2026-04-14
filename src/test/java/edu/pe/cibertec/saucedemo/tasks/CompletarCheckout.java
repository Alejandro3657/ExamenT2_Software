package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

public class CompletarCheckout {

    public static Performable conDatos(String firstName, String lastName, String postalCode) {
        return Task.where("{0} completa checkout",

                Click.on(Target.the("Checkout button")
                        .locatedBy("[data-test='checkout']")),

                Enter.theValue(firstName).into(CheckoutPage.FIRST_NAME),
                Enter.theValue(lastName).into(CheckoutPage.LAST_NAME),
                Enter.theValue(postalCode).into(CheckoutPage.POSTAL_CODE),

                Click.on(Target.the("Continue")
                        .locatedBy("[data-test='continue']"))
        );
    }
}