package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.LoginPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class IniciarSesion implements Task {

    private final String usuario;
    private final String clave;

    public IniciarSesion(String usuario, String clave) {
        this.usuario = usuario;
        this.clave = clave;
    }

    public static IniciarSesion conCredenciales(String usuario, String clave) {
        return instrumented(IniciarSesion.class, usuario, clave);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(LoginPage.CAMPO_USUARIO, isVisible()).forNoMoreThan(10).seconds()
        );
        if (usuario != null && !usuario.isBlank()) {
            actor.attemptsTo(Enter.theValue(usuario).into(LoginPage.CAMPO_USUARIO));
        }
        if (clave != null && !clave.isBlank()) {
            actor.attemptsTo(Enter.theValue(clave).into(LoginPage.CAMPO_CONTRASENA));
        }
        actor.attemptsTo(
                OcultarTeclado.siEstaVisible(),
                Click.on(LoginPage.BOTON_INGRESAR)
        );
    }
}