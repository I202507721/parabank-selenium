package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferencias {

    public static final Target CAMPO_MONTO = Target.the("campo Amount")
            .locatedBy("//input[@id='amount']");

    public static final Target SELECT_DESDE_CUENTA = Target.the("selector From Account")
            .locatedBy("//select[@id='fromAccountId']");

    public static final Target OPCION_DESDE_CUENTA = Target.the("opciones cargadas en From Account")
            .locatedBy("//select[@id='fromAccountId']/option[1]");

    public static final Target SELECT_HACIA_CUENTA = Target.the("selector To Account")
            .locatedBy("//select[@id='toAccountId']");

    public static final Target OPCION_HACIA_CUENTA = Target.the("opciones cargadas en To Account")
            .locatedBy("//select[@id='toAccountId']/option[1]");

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//input[@value='Transfer']");

    public static final Target PANEL_RESULTADO_TRANSFERENCIA = Target.the("panel de transferencia completada")
            .locatedBy("//div[@id='showResult']");

    public static final Target MONTO_TRANSFERIDO = Target.the("monto transferido en el comprobante")
            .locatedBy("//span[@id='amountResult']");

    public static final Target CUENTA_ORIGEN_RESULTADO = Target.the("cuenta de origen en el comprobante")
            .locatedBy("//span[@id='fromAccountIdResult']");

    public static final Target CUENTA_DESTINO_RESULTADO = Target.the("cuenta de destino en el comprobante")
            .locatedBy("//span[@id='toAccountIdResult']");

    private PaginaTransferencias() {
    }
}