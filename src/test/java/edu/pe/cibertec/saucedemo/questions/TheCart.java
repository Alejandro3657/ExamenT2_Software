package edu.pe.cibertec.saucedemo.questions;

import edu.pe.cibertec.saucedemo.ui.CarritoPagina;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.playwright.Target;
import net.serenitybdd.screenplay.playwright.interactions.Click;
import net.serenitybdd.screenplay.playwright.questions.Text;

import java.util.List;

public class TheCart {

    public static Question<String> value() {
        return Text.of(
                Target.the("cart badge")
                        .locatedBy(CarritoPagina.CART_BADGE)
        );
    }

    private static final Target CART_ICON =
            Target.the("cart link")
                    .locatedBy(CarritoPagina.CART_LINK);

    private static final Target ITEMS =
            Target.the("cart items")
                    .locatedBy(CarritoPagina.CART_PRODUCTS);

    private static List<String> obtenerProductos(net.serenitybdd.screenplay.Actor actor) {
        actor.attemptsTo(Click.on(CART_ICON));
        return Text.ofEach(ITEMS).answeredBy(actor);
    }

    public static Question<Boolean> contains(String p1, String p2) {
        return actor -> {
            List<String> productos = obtenerProductos(actor);
            return productos.contains(p1) && productos.contains(p2);
        };
    }

    public static Question<Boolean> containsOnly(String producto) {
        return actor -> {
            List<String> productos = obtenerProductos(actor);
            return productos.size() == 1 && productos.contains(producto);
        };
    }
}