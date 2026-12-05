package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.MenuLateral.ENLACE_RESUMEN_CUENTAS;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.PRIMERA_CUENTA;

public class RegistrarClienteNuevo {

    public static Performable conCuentaPrincipal() {
        return Task.where("{0} se registra como un nuevo cliente en ParaBank", actor -> {
            Cliente clienteNuevo = new Cliente(
                    "Armando",
                    "Ramirez",
                    "Av. Arequipa 123",
                    "Lima",
                    "Lima",
                    "15001",
                    "987654321",
                    "123-45-6789",
                    "ALEATORIO",
                    "Cibertec2026",
                    "Cibertec2026"
            );

            actor.attemptsTo(
                    AbrirParaBank.enLaPaginaPrincipal(),
                    IrAlRegistro.desdeLaPaginaPrincipal(),
                    RegistrarCliente.conDatos(clienteNuevo),
                    Click.on(ENLACE_RESUMEN_CUENTAS),
                    WaitUntil.the(PRIMERA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
            );

            String cuentaPrincipal = PRIMERA_CUENTA.resolveFor(actor).getText().trim();
            actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, cuentaPrincipal);
        });
    }

    private RegistrarClienteNuevo() {
    }
}