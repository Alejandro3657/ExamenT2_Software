package edu.pe.cibertec.saucedemo.questions;

import edu.pe.cibertec.saucedemo.ui.CheckoutPage;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;

public class TheConfirmationMessage {

    public static Question<String> message() {
        return Text.of(CheckoutPage.MENSAJE_CONFIRMACION);
    }
}