package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import java.util.List;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagoServicios.MENSAJES_ERROR_PAGO;

public class LosErroresDePago {

    public static Question<List<String>> delFormulario() {
        return Question.about("los mensajes de error visibles en Bill Pay")
                .answeredBy(actor -> MENSAJES_ERROR_PAGO.resolveAllFor(actor).stream()
                        .filter(WebElementFacade::isVisible)
                        .map(el -> el.getText().trim())
                        .toList());
    }

    private LosErroresDePago() {
    }
}