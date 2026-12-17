package pe.edu.cibertec.ciberenvios.screenplay.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Constancia;
import pe.edu.cibertec.ciberenvios.screenplay.questions.Detalle;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RastrearEnvio;
import pe.edu.cibertec.ciberenvios.screenplay.tasks.RegistrarEnvio;

import java.util.Map;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class EnviosStepDefinitions {

    @When("registra un envío con los siguientes datos")
    public void registraUnEnvioConLosSiguientesDatos(DataTable tablaDatos) {
        Map<String, String> datos = tablaDatos.asMap(String.class, String.class);
        theActorInTheSpotlight().attemptsTo(
                RegistrarEnvio.conLosDatos(datos)
        );
    }

    @Then("debería recibir una constancia por {string}")
    public void deberiaRecibirUnaConstanciaPor(String montoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Constancia.monto()).isEqualTo(montoEsperado)
        );
    }

    @When("rastrea el envío con el código recibido")
    public void rastreaElEnvioConElCodigoRecibido() {
        theActorInTheSpotlight().attemptsTo(
                RastrearEnvio.conElCodigoRecibido()
        );
    }

    @Then("el envío debería estar {string}")
    public void elEnvioDeberiaEstar(String estadoEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.estado()).isEqualTo(estadoEsperado)
        );
    }

    @And("el detalle debería mostrar el código de la constancia")
    public void elDetalleDeberiaMostrarElCodigoDeLaConstancia() {
        String codigoEsperado = theActorInTheSpotlight().recall(RegistrarEnvio.CODIGO_ENVIO);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.codigo()).isEqualTo(codigoEsperado)
        );
    }

    @And("debería ver el mapa de la ruta")
    public void deberiaVerElMapaDeLaRuta() {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(Detalle.mapaEstaVisible()).isTrue()
        );
    }
}
