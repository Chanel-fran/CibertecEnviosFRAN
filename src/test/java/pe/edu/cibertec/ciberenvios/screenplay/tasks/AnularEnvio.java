package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final boolean confirmarDialogo;

    public AnularEnvio(boolean confirmarDialogo) {
        this.confirmarDialogo = confirmarDialogo;
    }

    public static AnularEnvio confirmando() {
        return instrumented(AnularEnvio.class, true);
    }

    public static AnularEnvio intentando() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetalleEnvioPage.BOTON_ANULAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(DetalleEnvioPage.BOTON_ANULAR)
        );
        if (confirmarDialogo) {
            actor.attemptsTo(
                    WaitUntil.the(RegistroEnvioPage.BOTON_ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(RegistroEnvioPage.BOTON_ACEPTAR_DIALOGO),
                    WaitUntil.the(DetalleEnvioPage.ESTADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }
    }
}