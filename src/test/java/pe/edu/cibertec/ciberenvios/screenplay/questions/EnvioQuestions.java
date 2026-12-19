package pe.edu.cibertec.ciberenvios.screenplay.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

public class EnvioQuestions {

    public static Question<String> montoConstancia() {
        return actor -> Text.of(RegistroEnvioPage.MONTO_CONSTANCIA).answeredBy(actor).trim();
    }

    public static Question<String> estadoDetalle() {
        return actor -> Text.of(DetalleEnvioPage.ESTADO).answeredBy(actor).trim();
    }

    public static Question<String> codigoDetalle() {
        return actor -> Text.of(DetalleEnvioPage.CODIGO).answeredBy(actor).trim();
    }

    public static Question<Boolean> mapaVisible() {
        return actor -> DetalleEnvioPage.BLOQUE_MAPA.resolveFor(actor).isVisible();
    }
}