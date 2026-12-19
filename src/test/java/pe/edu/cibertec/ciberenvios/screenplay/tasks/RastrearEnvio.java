package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetalleEnvioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    private final String codigo;

    public RastrearEnvio(String codigo) {
        this.codigo = codigo;
    }

    public static RastrearEnvio conCodigo(String codigo) {
        return instrumented(RastrearEnvio.class, codigo);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        if (RegistroEnvioPage.BOTON_IR_INICIO.resolveFor(actor).isCurrentlyVisible()) {
            actor.attemptsTo(Click.on(RegistroEnvioPage.BOTON_IR_INICIO));
        }
        actor.attemptsTo(
                WaitUntil.the(InicioPage.CAMPO_CODIGO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(codigo).into(InicioPage.CAMPO_CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.BOTON_RASTREAR),
                WaitUntil.the(DetalleEnvioPage.ESTADO, isVisible()).forNoMoreThan(10).seconds()
        );
    }
}