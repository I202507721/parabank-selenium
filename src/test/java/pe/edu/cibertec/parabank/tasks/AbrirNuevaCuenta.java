package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuLateral.ENLACE_ABRIR_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAperturaCuenta.*;

public class AbrirNuevaCuenta {

    public static Performable deTipo(String tipoCuenta) {
        return Task.where("{0} abre una nueva cuenta de tipo " + tipoCuenta, actor -> {
            String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

            actor.attemptsTo(
                    Click.on(ENLACE_ABRIR_CUENTA),
                    WaitUntil.the(SELECT_TIPO_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    WaitUntil.the(OPCION_CUENTA_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                    SelectFromOptions.byVisibleText(tipoCuenta).from(SELECT_TIPO_CUENTA),
                    SelectFromOptions.byVisibleText(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN),
                    Click.on(BOTON_ABRIR_CUENTA),
                    WaitUntil.the(PANEL_RESULTADO_APERTURA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    WaitUntil.the(ENLACE_NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );

            String nuevaCuenta = ENLACE_NUEVA_CUENTA.resolveFor(actor).getText().trim();
            actor.remember(ClavesMemoria.NUEVA_CUENTA, nuevaCuenta);
        });
    }

    private AbrirNuevaCuenta() {
    }
}