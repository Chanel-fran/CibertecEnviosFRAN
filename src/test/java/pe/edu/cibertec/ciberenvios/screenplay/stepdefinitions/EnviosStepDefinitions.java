package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.EnvioQuestions;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnviosStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void queIngresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales("ana", "Cibertec123")
        );
    }

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvio(Map<String, String> datos) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conDatos(datos)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirConstancia(String montoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.montoConstancia()).isEqualTo(montoEsperado)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConCodigoRecibido() {
        String codigo = theActorInTheSpotlight().recall(RegistrarEnvio.CLAVE_CODIGO);
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.conCodigo(codigo)
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.estadoDetalle()).isEqualTo(estadoEsperado)
        );
    }

    @And("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigo() {
        String codigoEsperado = theActorInTheSpotlight().recall(RegistrarEnvio.CLAVE_CODIGO);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.codigoDetalle()).isEqualTo(codigoEsperado)
        );
    }

    @And("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(EnvioQuestions.mapaVisible()).isTrue()
        );
    }
}