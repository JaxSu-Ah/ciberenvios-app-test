package pe.edu.cibertec.ciberenvios.screenplay.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.ui.DetallePage;

import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class AnularEnvio implements Task {

    private final boolean confirmarDialogo;

    public AnularEnvio(boolean confirmarDialogo) {
        this.confirmarDialogo = confirmarDialogo;
    }

    public static AnularEnvio aceptandoDialogo() {
        return instrumented(AnularEnvio.class, true);
    }

    public static AnularEnvio intentando() {
        return instrumented(AnularEnvio.class, false);
    }

    @Override
    @Step("{0} anula el envío")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntil.the(DetallePage.BTN_ANULAR, isVisible()).forNoMoreThan(15).seconds(),
                Click.on(DetallePage.BTN_ANULAR)
        );

        if (confirmarDialogo) {
            actor.attemptsTo(
                    WaitUntil.the(DetallePage.BTN_ACEPTAR_DIALOGO, isVisible()).forNoMoreThan(10).seconds(),
                    Click.on(DetallePage.BTN_ACEPTAR_DIALOGO),
                    WaitUntil.the(DetallePage.LBL_ESTADO, isVisible()).forNoMoreThan(10).seconds()
            );
        } else {
            actor.attemptsTo(
                    WaitUntil.the(DetallePage.ERR_ANULAR, isVisible()).forNoMoreThan(10).seconds()
            );
        }
    }
}
