package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.questions.Text;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.DesplazarHacia;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.RegistrarPage;

import java.util.Map;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RegistrarEnvio implements Task {

    public static final String CODIGO_ENVIO = "codigoEnvio";

    private final Map<String, String> datos;

    public RegistrarEnvio(Map<String, String> datos) {
        this.datos = datos;
    }

    public static RegistrarEnvio conLosDatos(Map<String, String> datos) {
        return instrumented(RegistrarEnvio.class, datos);
    }

    @Override
    @Step("{0} registra un envío")
    public <T extends Actor> void performAs(T actor) {
        String destino = datos.get("destino");
        String peso = datos.get("peso");
        String servicio = datos.get("servicio");
        String destinatario = datos.get("destinatario");
        String dni = datos.get("dni");
        String celular = datos.get("celular");
        String entrega = datos.get("entrega");
        String direccion = datos.get("direccion");
        String cupon = datos.get("cupon");
        String pago = datos.get("pago");

        // Ir a Registrar envío
        actor.attemptsTo(
                WaitUntil.the(InicioPage.BTN_ENVIAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(InicioPage.BTN_ENVIAR)
        );

        // Paso 1: Paquete
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.SPN_DESTINO, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(RegistrarPage.SPN_DESTINO),
                WaitUntil.the(RegistrarPage.opcionDestino(destino), isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.opcionDestino(destino)),
                Enter.theValue(peso).into(RegistrarPage.CAMPO_PESO),
                OcultarTeclado.siEstaVisible(),
                DesplazarHacia.elElemento(RegistrarPage.opcionServicio(servicio), idServicio(servicio)),
                Click.on(RegistrarPage.opcionServicio(servicio)),
                Click.on(RegistrarPage.BTN_CONTINUAR)
        );

        // Paso 2: Destinatario
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.CAMPO_DESTINATARIO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(destinatario).into(RegistrarPage.CAMPO_DESTINATARIO),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(dni).into(RegistrarPage.CAMPO_DNI),
                OcultarTeclado.siEstaVisible(),
                Enter.theValue(celular).into(RegistrarPage.CAMPO_CELULAR),
                OcultarTeclado.siEstaVisible(),
                DesplazarHacia.elElemento(RegistrarPage.opcionEntrega(entrega), idEntrega(entrega)),
                Click.on(RegistrarPage.opcionEntrega(entrega))
        );

        if ("Entrega a domicilio".equalsIgnoreCase(entrega) && direccion != null && !direccion.isBlank()) {
            actor.attemptsTo(
                    WaitUntil.the(RegistrarPage.CAMPO_DIRECCION, isVisible()).forNoMoreThan(10).seconds(),
                    Enter.theValue(direccion).into(RegistrarPage.CAMPO_DIRECCION),
                    OcultarTeclado.siEstaVisible()
            );
        }

        actor.attemptsTo(Click.on(RegistrarPage.BTN_CONTINUAR));

        // Paso 3: Pago
        actor.attemptsTo(
                WaitUntil.the(RegistrarPage.CAMPO_CUPON, isVisible()).forNoMoreThan(15).seconds()
        );

        if (cupon != null && !cupon.isBlank()) {
            actor.attemptsTo(
                    DesplazarHacia.elElemento(RegistrarPage.CAMPO_CUPON, "inp_cupon"),
                    Enter.theValue(cupon).into(RegistrarPage.CAMPO_CUPON),
                    OcultarTeclado.siEstaVisible(),
                    Click.on(RegistrarPage.BTN_APLICAR_CUPON),
                    WaitUntil.the(RegistrarPage.LBL_CUPON_APLICADO, isVisible()).forNoMoreThan(10).seconds()
            );
        }

        actor.attemptsTo(
                DesplazarHacia.elElemento(RegistrarPage.opcionPago(pago), idPago(pago)),
                Click.on(RegistrarPage.opcionPago(pago)),
                Click.on(RegistrarPage.BTN_CONTINUAR),
                WaitUntil.the(RegistrarPage.BTN_ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                Click.on(RegistrarPage.BTN_ACEPTAR_DIALOGO),
                WaitUntil.the(ConstanciaPage.LBL_CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );

        String codigo = Text.of(ConstanciaPage.LBL_CODIGO).answeredBy(actor).trim();
        actor.remember(CODIGO_ENVIO, codigo);
    }

    private String idServicio(String servicio) {
        return ("Exprés".equalsIgnoreCase(servicio) || "Expres".equalsIgnoreCase(servicio))
                ? "opc_expres"
                : "opc_estandar";
    }

    private String idEntrega(String entrega) {
        return "Entrega a domicilio".equalsIgnoreCase(entrega) ? "opc_domicilio" : "opc_agencia";
    }

    private String idPago(String pago) {
        if ("Tarjeta".equalsIgnoreCase(pago)) {
            return "opc_tarjeta";
        }
        if ("Efectivo en agencia".equalsIgnoreCase(pago) || "Efectivo".equalsIgnoreCase(pago)) {
            return "opc_efectivo";
        }
        return "opc_yape";
    }
}
