package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;

public class AnulacionQuestions {

    public static Question<String> mensajeError() {
        return actor -> Text.of(DetalleEnvioPage.ERROR_ANULAR).answeredBy(actor).trim();
    }
}