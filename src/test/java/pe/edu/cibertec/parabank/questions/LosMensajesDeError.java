package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import java.util.List;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJES_ERROR;

public class LosMensajesDeError {

    public static Question<List<String>> delFormulario() {
        return Question.about("los mensajes de error del formulario de registro")
                .answeredBy(actor -> MENSAJES_ERROR.resolveAllFor(actor).texts());
    }

    private LosMensajesDeError() {
    }
}