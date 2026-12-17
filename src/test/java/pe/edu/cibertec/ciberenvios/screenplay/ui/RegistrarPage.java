package pe.edu.cibertec.ciberenvios.screenplay.ui;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.screenplay.targets.Target;

public class RegistrarPage {

    public static final Target LBL_PASO = Target.the("indicador de paso")
            .located(AppiumBy.id("lbl_paso"));

    public static final Target SPN_DESTINO = Target.the("selector de destino")
            .located(AppiumBy.id("spn_destino"));

    public static final Target CAMPO_PESO = Target.the("campo peso en kg")
            .located(AppiumBy.id("inp_peso"));

    public static final Target OPC_ESTANDAR = Target.the("opción servicio estándar")
            .located(AppiumBy.id("opc_estandar"));

    public static final Target OPC_EXPRES = Target.the("opción servicio exprés")
            .located(AppiumBy.id("opc_expres"));

    public static final Target CAMPO_DESTINATARIO = Target.the("campo destinatario")
            .located(AppiumBy.id("inp_destinatario"));

    public static final Target CAMPO_DNI = Target.the("campo DNI")
            .located(AppiumBy.id("inp_dni"));

    public static final Target CAMPO_CELULAR = Target.the("campo celular")
            .located(AppiumBy.id("inp_celular"));

    public static final Target OPC_AGENCIA = Target.the("opción recojo en agencia")
            .located(AppiumBy.id("opc_agencia"));

    public static final Target OPC_DOMICILIO = Target.the("opción entrega a domicilio")
            .located(AppiumBy.id("opc_domicilio"));

    public static final Target CAMPO_DIRECCION = Target.the("campo dirección")
            .located(AppiumBy.id("inp_direccion"));

    public static final Target CAMPO_CUPON = Target.the("campo cupón")
            .located(AppiumBy.id("inp_cupon"));

    public static final Target BTN_APLICAR_CUPON = Target.the("botón aplicar cupón")
            .located(AppiumBy.id("btn_aplicar"));

    public static final Target LBL_CUPON_APLICADO = Target.the("confirmación de cupón aplicado")
            .located(AppiumBy.id("lbl_cupon_aplicado"));

    public static final Target OPC_YAPE = Target.the("opción de pago Yape")
            .located(AppiumBy.id("opc_yape"));

    public static final Target OPC_TARJETA = Target.the("opción de pago Tarjeta")
            .located(AppiumBy.id("opc_tarjeta"));

    public static final Target OPC_EFECTIVO = Target.the("opción de pago Efectivo en agencia")
            .located(AppiumBy.id("opc_efectivo"));

    public static final Target BTN_CONTINUAR = Target.the("botón continuar o pagar")
            .located(AppiumBy.id("btn_continuar"));

    public static final Target BTN_ACEPTAR_DIALOGO = Target.the("botón aceptar del diálogo")
            .located(AppiumBy.id("android:id/button1"));

    public static Target opcionDestino(String destino) {
        return Target.the("destino " + destino)
                .located(AppiumBy.androidUIAutomator(
                        "new UiSelector().resourceIdMatches(\".*:id/lbl_spinner_opcion\").text(\"" + destino + "\")"
                ));
    }

    public static Target opcionServicio(String servicio) {
        if ("Exprés".equalsIgnoreCase(servicio) || "Expres".equalsIgnoreCase(servicio)) {
            return OPC_EXPRES;
        }
        return OPC_ESTANDAR;
    }

    public static Target opcionEntrega(String entrega) {
        if ("Entrega a domicilio".equalsIgnoreCase(entrega)) {
            return OPC_DOMICILIO;
        }
        return OPC_AGENCIA;
    }

    public static Target opcionPago(String pago) {
        if ("Tarjeta".equalsIgnoreCase(pago)) {
            return OPC_TARJETA;
        }
        if ("Efectivo en agencia".equalsIgnoreCase(pago) || "Efectivo".equalsIgnoreCase(pago)) {
            return OPC_EFECTIVO;
        }
        return OPC_YAPE;
    }
}
