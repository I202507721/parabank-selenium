package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import org.openqa.selenium.support.ui.ExpectedCondition;
import pe.edu.cibertec.parabank.models.DatosPago;
import pe.edu.cibertec.parabank.questions.HayErroresVisiblesEnPago;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuLateral.ENLACE_PAGAR_SERVICIOS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.*;

public class PagarServicio {

    public static Performable conDatos(DatosPago pago, boolean esperaExito) {
        return Task.where("{0} realiza un pago de servicio a " + pago.beneficiario(), actor -> {
            String cuentaPrincipal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);

            actor.attemptsTo(
                    Click.on(ENLACE_PAGAR_SERVICIOS),
                    WaitUntil.the(CAMPO_BENEFICIARIO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                    WaitUntil.the(OPCION_CUENTA_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                    Enter.theValue(pago.beneficiario()).into(CAMPO_BENEFICIARIO),
                    Enter.theValue(pago.direccion()).into(CAMPO_DIRECCION),
                    Enter.theValue(pago.ciudad()).into(CAMPO_CIUDAD),
                    Enter.theValue(pago.estado()).into(CAMPO_ESTADO),
                    Enter.theValue(pago.codigoPostal()).into(CAMPO_CODIGO_POSTAL),
                    Enter.theValue(pago.telefono()).into(CAMPO_TELEFONO),
                    Enter.theValue(pago.cuentaDestino()).into(CAMPO_CUENTA_DESTINO),
                    Enter.theValue(pago.verificarCuenta()).into(CAMPO_VERIFICAR_CUENTA),
                    Enter.theValue(pago.monto()).into(CAMPO_MONTO),
                    SelectFromOptions.byVisibleText(cuentaPrincipal).from(SELECT_CUENTA_ORIGEN),
                    Click.on(BOTON_ENVIAR_PAGO)
            );

            if (esperaExito) {
                actor.attemptsTo(
                        WaitUntil.the(PANEL_RESULTADO_PAGO, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
                );
            } else {
                actor.attemptsTo(
                        WaitUntil.the((ExpectedCondition<Boolean>) driver ->
                                HayErroresVisiblesEnPago.enElFormulario().answeredBy(actor)
                        ).forNoMoreThan(Duration.ofSeconds(15))
                );
            }
        });
    }

    private PagarServicio() {
    }
}