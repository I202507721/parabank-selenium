package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAperturaCuenta {

    public static final Target SELECT_TIPO_CUENTA = Target.the("selector tipo de cuenta")
            .locatedBy("//select[@id='type']");

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']");

    public static final Target OPCION_CUENTA_ORIGEN = Target.the("opciones cargadas en cuenta de origen")
            .locatedBy("//select[@id='fromAccountId']/option[1]");

    public static final Target BOTON_ABRIR_CUENTA = Target.the("botón Open New Account")
            .locatedBy("//input[@value='Open New Account']");

    public static final Target PANEL_RESULTADO_APERTURA = Target.the("panel de cuenta abierta")
            .locatedBy("//div[@id='openAccountResult']");

    public static final Target ENLACE_NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("//a[@id='newAccountId']");

    private PaginaAperturaCuenta() {
    }
}