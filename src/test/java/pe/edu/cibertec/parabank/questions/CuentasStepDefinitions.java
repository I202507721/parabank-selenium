package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElSaldoDeLaCuenta;
import pe.edu.cibertec.parabank.questions.ElTituloVisible;
import pe.edu.cibertec.parabank.questions.LosDatosDeLaTransferencia;
import pe.edu.cibertec.parabank.tasks.AbrirNuevaCuenta;
import pe.edu.cibertec.parabank.tasks.RegistrarClienteNuevo;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuLateral.ENLACE_RESUMEN_CUENTAS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.PRIMERA_CUENTA;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistradoEnParaBank(Actor actor) {
        actor.wasAbleTo(
                RegistrarClienteNuevo.conCuentaPrincipal()
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuentaDeTipo(String tipoCuenta) {
        theActorInTheSpotlight().attemptsTo(
                AbrirNuevaCuenta.deTipo(tipoCuenta)
        );
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensajeEsperado) {
        theActorInTheSpotlight().attemptsTo(
                Ensure.that(ElTituloVisible.enPantalla()).isEqualTo(mensajeEsperado)
        );
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolaresDeSuCuentaPrincipalALaNuevaCuenta(String monto) {
        theActorInTheSpotlight().attemptsTo(
                TransferirFondos.haciaLaNuevaCuenta(monto)
        );
    }

    @And("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerQueSeTransfirieronDeSuCuentaPrincipalALaNuevaCuenta(String montoFormateado) {
        var actor = theActorInTheSpotlight();
        String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

        actor.attemptsTo(
                Ensure.that(LosDatosDeLaTransferencia.montoTransferido()).isEqualTo(montoFormateado),
                Ensure.that(LosDatosDeLaTransferencia.cuentaOrigen()).isEqualTo(cuentaPrincipal),
                Ensure.that(LosDatosDeLaTransferencia.cuentaDestino()).isEqualTo(nuevaCuenta)
        );
    }

    @And("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeLaNuevaCuentaDeberiaAumentarEn(String incrementoFormateado) {
        var actor = theActorInTheSpotlight();
        String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        BigDecimal saldoInicial = actor.recall(ClavesMemoria.SALDO_INICIAL);
        BigDecimal incremento = ElSaldoDeLaCuenta.parsearMonto(incrementoFormateado);
        BigDecimal saldoEsperado = saldoInicial.add(incremento);

        actor.attemptsTo(
                Click.on(ENLACE_RESUMEN_CUENTAS),
                WaitUntil.the(PRIMERA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );

        BigDecimal saldoActual = ElSaldoDeLaCuenta.numero(nuevaCuenta).answeredBy(actor);
        actor.attemptsTo(
                Ensure.that(saldoActual).isEqualTo(saldoEsperado)
        );
    }
}