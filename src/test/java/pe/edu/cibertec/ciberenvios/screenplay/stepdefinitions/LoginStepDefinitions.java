package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.MensajeLogin;
import pe.edu.cibertec.ciberenvios.screenplay.questions.SaludoInicio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginStepDefinitions {

    @Cuando("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @Entonces("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(SaludoInicio.texto()).isEqualTo(saludoEsperado)
        );
    }

    @Entonces("debería ver el mensaje de validación {string}")
    public void deberiaVerElMensajeDeValidacion(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeLogin.error()).isEqualTo(mensajeEsperado)
        );
    }

    @Y("debería seguir en la pantalla de login")
    public void deberiaSeguirEnLaPantallaDeLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(MensajeLogin.estaEnLogin()).isTrue()
        );
    }
}