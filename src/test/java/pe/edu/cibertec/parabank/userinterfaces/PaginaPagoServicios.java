package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagoServicios {

    public static final Target CAMPO_BENEFICIARIO = Target.the("campo Payee Name")
            .locatedBy("//input[@name='payee.name']");

    public static final Target CAMPO_DIRECCION = Target.the("campo Address")
            .locatedBy("//input[@name='payee.address.street']");

    public static final Target CAMPO_CIUDAD = Target.the("campo City")
            .locatedBy("//input[@name='payee.address.city']");

    public static final Target CAMPO_ESTADO = Target.the("campo State")
            .locatedBy("//input[@name='payee.address.state']");

    public static final Target CAMPO_CODIGO_POSTAL = Target.the("campo Zip Code")
            .locatedBy("//input[@name='payee.address.zipCode']");

    public static final Target CAMPO_TELEFONO = Target.the("campo Phone")
            .locatedBy("//input[@name='payee.phoneNumber']");

    public static final Target CAMPO_CUENTA_DESTINO = Target.the("campo Account")
            .locatedBy("//input[@name='payee.accountNumber']");

    public static final Target CAMPO_VERIFICAR_CUENTA = Target.the("campo Verify Account")
            .locatedBy("//input[@name='verifyAccount']");

    public static final Target CAMPO_MONTO = Target.the("campo Amount")
            .locatedBy("//input[@name='amount']");

    public static final Target SELECT_CUENTA_ORIGEN = Target.the("selector From Account")
            .locatedBy("//select[@name='fromAccountId']");

    public static final Target OPCION_CUENTA_ORIGEN = Target.the("opciones cargadas en From Account")
            .locatedBy("//select[@name='fromAccountId']/option[1]");

    public static final Target BOTON_ENVIAR_PAGO = Target.the("botón Send Payment")
            .locatedBy("//input[@value='Send Payment']");

    public static final Target PANEL_RESULTADO_PAGO = Target.the("panel de pago completado")
            .locatedBy("//div[@id='billpayResult']");

    public static final Target MENSAJE_RESULTADO_PAGO = Target.the("mensaje de confirmación del pago")
            .locatedBy("//div[@id='billpayResult']/p[1]");

    public static final Target MENSAJES_ERROR_PAGO = Target.the("mensajes de error en Bill Pay")
            .locatedBy("//div[@id='billpayForm']//span[contains(@class,'error')]");

    private PaginaPagoServicios() {
    }
}