package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.interactions.OcultarTeclado;
import pe.edu.cibertec.ciberenvios.screenplay.ui.ConstanciaPage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class RastrearEnvio implements Task {

    private final String codigoDirecto;
    private final boolean usarCodigoEnMemoria;

    public RastrearEnvio(String codigoDirecto, boolean usarCodigoEnMemoria) {
        this.codigoDirecto = codigoDirecto;
        this.usarCodigoEnMemoria = usarCodigoEnMemoria;
    }

    public static RastrearEnvio conElCodigo(String codigo) {
        return instrumented(RastrearEnvio.class, codigo, false);
    }

    public static RastrearEnvio conElCodigoRecibido() {
        return instrumented(RastrearEnvio.class, null, true);
    }

    @Override
    @Step("{0} rastrea el envío desde Inicio")
    public <T extends Actor> void performAs(T actor) {
        if (!ConstanciaPage.BTN_IR_INICIO.resolveAllFor(actor).isEmpty()
                && ConstanciaPage.BTN_IR_INICIO.resolveFor(actor).isVisible()) {
            actor.attemptsTo(
                    Click.on(ConstanciaPage.BTN_IR_INICIO),
                    WaitUntil.the(InicioPage.CAMPO_CODIGO, isVisible()).forNoMoreThan(15).seconds()
            );
        }

        String codigo = usarCodigoEnMemoria
                ? actor.recall(RegistrarEnvio.CODIGO_ENVIO)
                : codigoDirecto;

        actor.attemptsTo(
                WaitUntil.the(InicioPage.CAMPO_CODIGO, isVisible()).forNoMoreThan(15).seconds(),
                Enter.theValue(codigo).into(InicioPage.CAMPO_CODIGO),
                OcultarTeclado.siEstaVisible(),
                Click.on(InicioPage.BTN_RASTREAR),
                WaitUntil.the(DetallePage.LBL_CODIGO, isVisible()).forNoMoreThan(15).seconds()
        );
    }
}
