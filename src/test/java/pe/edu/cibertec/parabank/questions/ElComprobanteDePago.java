package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJE_RESULTADO_PAGO;

public class ElComprobanteDePago {

    public static Question<String> mensaje() {
        return Question.about("el mensaje del comprobante de pago")
                .answeredBy(actor -> MENSAJE_RESULTADO_PAGO.resolveFor(actor)
                        .waitUntilVisible()
                        .getText()
                        .replaceAll("\\s+", " ")
                        .trim());
    }

    private ElComprobanteDePago() {
    }
}