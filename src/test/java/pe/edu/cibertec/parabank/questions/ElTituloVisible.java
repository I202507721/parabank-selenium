package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPrincipal.TITULO;

public class ElTituloVisible {

    public static Question<String> enPantalla() {
        return Question.about("el título visible de la página")
                .answeredBy(actor -> TITULO.resolveAllFor(actor).stream()
                        .filter(WebElementFacade::isVisible)
                        .map(el -> el.getText().trim())
                        .findFirst()
                        .orElse(""));
    }

    private ElTituloVisible() {
    }
}