package pe.edu.cibertec.ciberenvios.screenplay.questions;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.targets.Target;

public class SaludoInicio {

    public static final Target SALUDO = Target.the("saludo de inicio")
            .located(AppiumBy.id("lbl_bienvenida"));

    public static Question<String> texto() {
        return actor -> Text.of(SALUDO).answeredBy(actor).trim();
    }
}