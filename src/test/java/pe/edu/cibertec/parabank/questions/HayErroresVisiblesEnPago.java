package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJES_ERROR_PAGO;

public class HayErroresVisiblesEnPago {

    public static Question<Boolean> enElFormulario() {
        return Question.about("si existen errores visibles en Bill Pay")
                .answeredBy(actor -> MENSAJES_ERROR_PAGO.resolveAllFor(actor).stream()
                        .anyMatch(WebElementFacade::isVisible));
    }

    private HayErroresVisiblesEnPago() {
    }
}