package edu.pe.cibertec.saucedemo.tasks;

import edu.pe.cibertec.saucedemo.ui.CarritoPagina;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;

public class RemoverDelCarrito {

    public static Performable elProducto(String producto) {

        String id = producto.toLowerCase().replace(" ", "-");

        return Task.where("{0} removes " + producto + " from cart",
                Click.on(Target.the("remove button")
                        .locatedBy(CarritoPagina.REMOVE_BUTTON.replace("{id}", id)))
        );
    }
}