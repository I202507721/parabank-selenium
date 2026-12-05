package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferencias.*;

public class LosDatosDeLaTransferencia {

    public static Question<String> montoTransferido() {
        return Question.about("el monto mostrado en el comprobante de transferencia")
                .answeredBy(actor -> MONTO_TRANSFERIDO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    public static Question<String> cuentaOrigen() {
        return Question.about("la cuenta de origen en el comprobante de transferencia")
                .answeredBy(actor -> CUENTA_ORIGEN_RESULTADO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    public static Question<String> cuentaDestino() {
        return Question.about("la cuenta de destino en el comprobante de transferencia")
                .answeredBy(actor -> CUENTA_DESTINO_RESULTADO.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private LosDatosDeLaTransferencia() {
    }
}