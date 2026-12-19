package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistroEnvioPage {
    // Paso 1: Paquete
    public static final Target SPINNER_DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));
    public static Target opcionDestino(String destino) {
        return Target.the("opción de destino " + destino)
                .located(AppiumBy.xpath("//*[@resource-id='edu.pe.cibertec.ciberenvios:id/lbl_spinner_opcion' and @text='" + destino + "']"));
    }
    public static final Target CAMPO_PESO = Target.the("campo peso")
            .located(AppiumBy.id("inp_peso"));
    public static final Target OPCION_ESTANDAR = Target.the("opción estándar")
            .located(AppiumBy.id("opc_estandar"));
    public static final Target OPCION_EXPRES = Target.the("opción exprés")
            .located(AppiumBy.id("opc_expres"));
    public static final Target BOTON_CONTINUAR = Target.the("botón continuar")
            .located(AppiumBy.id("btn_continuar"));

    // Paso 2: Destinatario
    public static final Target CAMPO_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));
    public static final Target CAMPO_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));
    public static final Target CAMPO_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));
    public static final Target OPCION_AGENCIA = Target.the("opción recojo en agencia")
            .located(AppiumBy.id("opc_agencia"));
    public static final Target OPCION_DOMICILIO = Target.the("opción entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));
    public static final Target CAMPO_DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    // Paso 3: Pago
    public static final Target CAMPO_CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));
    public static final Target BOTON_APLICAR = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));
    public static final Target OPCION_YAPE = Target.the("opción Yape")
            .located(AppiumBy.id("opc_yape"));
    public static final Target OPCION_TARJETA = Target.the("opción Tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));
    public static final Target OPCION_EFECTIVO = Target.the("opción Efectivo")
            .located(AppiumBy.id("opc_efectivo"));
    public static final Target BOTON_PAGAR = Target.the("botón pagar")
            .located(AppiumBy.xpath("//android.widget.Button[contains(@text,'Pagar')]"));

    // Diálogo de confirmación
    public static final Target BOTON_ACEPTAR_DIALOGO = Target.the("botón aceptar diálogo")
            .located(AppiumBy.id("android:id/button1"));

    // Constancia
    public static final Target CODIGO_CONSTANCIA = Target.the("código en constancia")
            .located(AppiumBy.id("lbl_codigo"));
    public static final Target MONTO_CONSTANCIA = Target.the("monto en constancia")
            .located(AppiumBy.id("lbl_monto"));
    public static final Target BOTON_IR_INICIO = Target.the("botón ir al inicio")
            .located(AppiumBy.id("btn_ir_inicio"));
}