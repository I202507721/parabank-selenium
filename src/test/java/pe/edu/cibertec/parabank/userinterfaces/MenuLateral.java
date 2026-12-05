package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class MenuLateral {

    public static final Target ENLACE_ABRIR_CUENTA = Target.the("enlace Open New Account")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Open New Account']");

    public static final Target ENLACE_RESUMEN_CUENTAS = Target.the("enlace Accounts Overview")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Accounts Overview']");

    public static final Target ENLACE_TRANSFERIR_FONDOS = Target.the("enlace Transfer Funds")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Transfer Funds']");

    public static final Target ENLACE_PAGAR_SERVICIOS = Target.the("enlace Bill Pay")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Bill Pay']");

    private MenuLateral() {
    }
}