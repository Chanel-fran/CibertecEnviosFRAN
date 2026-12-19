package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.AnulacionQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EnvioQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AnularEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AnulacionStepDefinitions {

    @When("anula el envío aceptando el diálogo")
    public void anulaElEnvioAceptandoElDialogo() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.confirmando());
    }

    @When("rastrea el envío {string}")
    public void rastreaElEnvio(String codigo) {
        theActorInTheSpotlight().attemptsTo(RastrearEnvio.conCodigo(codigo));
    }

    @And("intenta anular el envío")
    public void intentaAnularElEnvio() {
        theActorInTheSpotlight().attemptsTo(AnularEnvio.intentando());
    }

    @Then("debería ver el mensaje de error al anular {string}")
    public void deberiaVerElMensajeDeErrorAlAnular(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(AnulacionQuestions.mensajeError()).isEqualTo(mensajeEsperado)
        );
    }

    @And("el envío debería seguir en estado {string}")
    public void elEnvioDeberiaSeguirEnEstado(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.estadoDetalle()).isEqualTo(estadoEsperado)
        );
    }
}