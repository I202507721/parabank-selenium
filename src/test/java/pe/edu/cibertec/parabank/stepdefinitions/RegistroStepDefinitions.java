package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensajeDeBienvenida;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.questions.LosMensajesDeError;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    @When("completa el formulario de registro con los siguientes datos:")
    public void completaElFormularioDeRegistro(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(
                RegistrarCliente.conDatos(cliente)
        );
    }

    @Then("debería ver el título de bienvenida para el usuario registrado")
    public void deberiaVerElTituloDeBienvenida() {
        String usuarioGenerado = theActorInTheSpotlight().recall(ClavesMemoria.USUARIO);
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + usuarioGenerado)
        );
    }

    @And("debería ver el mensaje de confirmación {string}")
    public void deberiaVerElMensajeDeConfirmacion(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElMensajeDeBienvenida.mostrado()).isEqualTo(mensajeEsperado)
        );
    }

    @Then("debería ver el mensaje de error {string}")
    public void deberiaVerElMensajeDeError(String mensajeError) {
        var actor = theActorInTheSpotlight();
        actor.attemptsTo(
                Ensure.that(LosMensajesDeError.delFormulario().answeredBy(actor)).contains(mensajeError)
        );
    }
}