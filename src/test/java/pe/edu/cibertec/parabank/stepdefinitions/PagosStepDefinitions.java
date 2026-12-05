package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.DatosPago;
import pe.edu.cibertec.parabank.questions.ElComprobanteDePago;
import pe.edu.cibertec.parabank.questions.LosErroresDePago;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PagosStepDefinitions {

    @When("realiza un pago de servicio desde su cuenta principal con los siguientes datos:")
    public void realizaUnPagoDeServicio(DatosPago pago) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.conDatos(pago, true)
        );
    }

    @And("debería ver la confirmación del pago a {string} por {string} desde su cuenta principal")
    public void deberiaVerLaConfirmacionDelPago(String beneficiario, String montoFormateado) {
        var actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String mensajeEsperado = "Bill Payment to " + beneficiario
                + " in the amount of " + montoFormateado
                + " from account " + cuentaPrincipal + " was successful.";

        actor.attemptsTo(
                Ensure.that(ElComprobanteDePago.mensaje()).isEqualTo(mensajeEsperado)
        );
    }

    @When("intenta realizar un pago de servicio con los siguientes datos:")
    public void intentaRealizarUnPagoConCuentaDeVerificacionDistinta(DatosPago pago) {
        theActorInTheSpotlight().attemptsTo(
                PagarServicio.conDatos(pago, false)
        );
    }

    @Then("debería ver el error de validación de pago {string}")
    public void deberiaVerElErrorDeValidacionDePago(String mensajeError) {
        var actor = theActorInTheSpotlight();
        actor.attemptsTo(
                Ensure.that(LosErroresDePago.delFormulario().answeredBy(actor)).contains(mensajeError)
        );
    }
}