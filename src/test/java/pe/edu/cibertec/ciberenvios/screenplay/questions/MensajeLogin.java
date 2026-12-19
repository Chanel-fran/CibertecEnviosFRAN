package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

public class MensajeLogin {

    public static Question<String> error() {
        return actor -> {
            if (LoginPage.ERROR_USUARIO.resolveFor(actor).isCurrentlyVisible()) {
                return LoginPage.ERROR_USUARIO.resolveFor(actor).getText().trim();
            }
            if (LoginPage.ERROR_CLAVE.resolveFor(actor).isCurrentlyVisible()) {
                return LoginPage.ERROR_CLAVE.resolveFor(actor).getText().trim();
            }
            return LoginPage.ERROR_LOGIN.resolveFor(actor).getText().trim();
        };
    }

    public static Question<Boolean> estaEnLogin() {
        return actor -> LoginPage.TITULO.resolveFor(actor).isVisible();
    }
}