package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistroEnvioPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CLAVE_CODIGO = "codigoEnvio";
    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio conDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        // Paso 1: Paquete
        actor.attemptsTo(
                WaitUntil.the(InicioPage.BOTON_ENVIAR, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(InicioPage.BOTON_ENVIAR),
                WaitUntil.the(RegistroEnvioPage.SPINNER_DESTINO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroEnvioPage.SPINNER_DESTINO),
                Click.on(RegistroEnvioPage.opcionDestino(datos.get("destino"))),
                Enter.theValue(datos.get("peso")).into(RegistroEnvioPage.CAMPO_PESO),
                OcultarTeclado.siEstaVisible()
        );
        if ("Exprés".equalsIgnoreCase(datos.get("servicio"))) {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPCION_EXPRES));
        } else {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPCION_ESTANDAR));
        }
        actor.attemptsTo(Click.on(RegistroEnvioPage.BOTON_CONTINUAR));

        // Paso 2: Destinatario
        actor.attemptsTo(
                WaitUntil.the(RegistroEnvioPage.CAMPO_DESTINATARIO, isVisible()).forNoMoreThan(10).seconds(),
                Enter.theValue(datos.get("destinatario")).into(RegistroEnvioPage.CAMPO_DESTINATARIO),
                Enter.theValue(datos.get("dni")).into(RegistroEnvioPage.CAMPO_DNI),
                Enter.theValue(datos.get("celular")).into(RegistroEnvioPage.CAMPO_CELULAR),
                OcultarTeclado.siEstaVisible()
        );
        if ("Entrega a domicilio".equalsIgnoreCase(datos.get("entrega"))) {
            actor.attemptsTo(
                    Click.on(RegistroEnvioPage.OPCION_DOMICILIO),
                    WaitUntil.the(RegistroEnvioPage.CAMPO_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(datos.get("direccion")).into(RegistroEnvioPage.CAMPO_DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        } else {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPCION_AGENCIA));
        }
        actor.attemptsTo(Click.on(RegistroEnvioPage.BOTON_CONTINUAR));

        // Paso 3: Pago
        actor.attemptsTo(
                WaitUntil.the(RegistroEnvioPage.CAMPO_CUPON, isVisible()).forNoMoreThan(10).seconds()
        );
        String cupon = datos.get("cupon");
        if (cupon != null && !cupon.isBlank()) {
            actor.attemptsTo(
                    Enter.theValue(cupon).into(RegistroEnvioPage.CAMPO_CUPON),
                    OcultarTeclado.siEstaVisible(),
                    Click.on(RegistroEnvioPage.BOTON_APLICAR)
            );
        }
        String pago = datos.get("pago");
        if ("Yape".equalsIgnoreCase(pago)) {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPCION_YAPE));
        } else if ("Tarjeta".equalsIgnoreCase(pago)) {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPCION_TARJETA));
        } else {
            actor.attemptsTo(Click.on(RegistroEnvioPage.OPCION_EFECTIVO));
        }
        actor.attemptsTo(
                Click.on(RegistroEnvioPage.BOTON_PAGAR),
                WaitUntil.the(RegistroEnvioPage.BOTON_ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistroEnvioPage.BOTON_ACEPTAR_DIALOGO),
                WaitUntil.the(RegistroEnvioPage.CODIGO_CONSTANCIA, isVisible()).forNoMoreThan(10).seconds()
        );

        String codigo = Text.of(RegistroEnvioPage.CODIGO_CONSTANCIA).answeredBy(actor).trim();
        actor.remember(CLAVE_CODIGO, codigo);
    }
}