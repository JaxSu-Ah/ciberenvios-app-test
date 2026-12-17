package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Inicio;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Login;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.AbrirCiberEnvios;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.IniciarSesion;
import pe.edu.cibertec.ciberenvios.screenplay.ui.InicioPage;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class LoginStepDefinitions {

    @Given("que {actor} ingresó a CiberEnvíos")
    public void ingresoACiberEnvios(Actor actor) {
        actor.attemptsTo(
                AbrirCiberEnvios.enElLogin(),
                IniciarSesion.conCredenciales("ana", "Cibertec123"),
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(15).seconds()
        );
    }

    @When("inicia sesión con usuario {string} y contraseña {string}")
    public void iniciaSesion(String usuario, String clave) {
        theActorInTheSpotlight().attemptsTo(
                IniciarSesion.conCredenciales(usuario, clave)
        );
    }

    @Then("debería ver el saludo {string}")
    public void deberiaVerElSaludo(String saludoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(InicioPage.SALUDO, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(Inicio.saludo()).isEqualTo(saludoEsperado)
        );
    }

    @Then("debería ver el mensaje de error {string} en el login")
    public void deberiaVerElMensajeDeError(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.mensajeError()).isEqualTo(mensajeEsperado)
        );
    }

    @And("debería permanecer en la pantalla de login")
    public void deberiaPermanecerEnLogin() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Login.estaEnPantalla()).isTrue()
        );
    }
}
