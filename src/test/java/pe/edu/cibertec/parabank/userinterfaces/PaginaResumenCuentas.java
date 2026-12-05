package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResumenCuentas {

    public static final Target ENLACES_CUENTAS = Target.the("enlaces de cuentas en el resumen")
            .locatedBy("//table[@id='accountTable']//tbody/tr/td[1]/a");

    public static final Target PRIMERA_CUENTA = Target.the("primera cuenta del resumen")
            .locatedBy("(//table[@id='accountTable']//tbody/tr/td[1]/a)[1]");

    public static Target saldoDeCuenta(String numeroCuenta) {
        return Target.the("saldo de la cuenta " + numeroCuenta)
                .locatedBy("//table[@id='accountTable']//tbody/tr[td[1]/a[normalize-space()='" + numeroCuenta + "']]/td[2]");
    }

    private PaginaResumenCuentas() {
    }
}