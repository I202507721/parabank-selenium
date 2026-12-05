package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.ElSaldoDeLaCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.math.BigDecimal;
import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuLateral.ENLACE_RESUMEN_CUENTAS;
import static pe.edu.cibertec.parabank.userinterfaces.MenuLateral.ENLACE_TRANSFERIR_FONDOS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.PRIMERA_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencias.*;

public class TransferirFondos {

    public static Performable haciaLaNuevaCuenta(String monto) {
        return Task.where("{0} transfiere $" + monto + " desde su cuenta principal a la nueva cuenta", actor -> {
            String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
            String nuevaCuenta = actor.recall(ClavesMemoria.NUEVA_CUENTA);

            actor.attemptsTo(
                    Click.on(ENLACE_RESUMEN_CUENTAS),
                    WaitUntil.the(PRIMERA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );

            BigDecimal saldoInicial = ElSaldoDeLaCuenta.numero(nuevaCuenta).answeredBy(actor);
            actor.remember(ClavesMemoria.SALDO_INICIAL, saldoInicial);

            actor.attemptsTo(
                    Click.on(ENLACE_TRANSFERIR_FONDOS),
                    WaitUntil.the(CAMPO_MONTO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    WaitUntil.the(OPCION_DESDE_CUENTA, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                    WaitUntil.the(OPCION_HACIA_CUENTA, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                    Enter.theValue(monto).into(CAMPO_MONTO),
                    SelectFromOptions.byVisibleText(cuentaPrincipal).from(SELECT_DESDE_CUENTA),
                    SelectFromOptions.byVisibleText(nuevaCuenta).from(SELECT_HACIA_CUENTA),
                    Click.on(BOTON_TRANSFERIR),
                    WaitUntil.the(PANEL_RESULTADO_TRANSFERENCIA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );
        });
    }

    private TransferirFondos() {
    }
}