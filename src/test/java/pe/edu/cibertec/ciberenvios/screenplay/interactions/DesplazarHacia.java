package pe.edu.cibertec.ciberenvios.screenplay.interactions;

import io.appium.java_client.AppiumBy;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;

import static net.serenitybdd.screenplay.Tasks.instrumented;

public class DesplazarHacia implements Interaction {

    private final Target objetivo;
    private final String idRecurso;

    public DesplazarHacia(Target objetivo, String idRecurso) {
        this.objetivo = objetivo;
        this.idRecurso = idRecurso;
    }

    public static DesplazarHacia elElemento(Target objetivo, String idRecurso) {
        return instrumented(DesplazarHacia.class, objetivo, idRecurso);
    }

    @Override
    @Step("{0} se desplaza hacia #objetivo")
    public <T extends Actor> void performAs(T actor) {
        if (!objetivo.resolveAllFor(actor).isEmpty() && objetivo.resolveFor(actor).isVisible()) {
            return;
        }
        String expresion = "new UiScrollable(new UiSelector().scrollable(true))"
                + ".scrollIntoView(new UiSelector().resourceIdMatches(\".*:id/" + idRecurso + "\"))";
        BrowseTheWeb.as(actor).getDriver().findElement(AppiumBy.androidUIAutomator(expresion));
    }
}
