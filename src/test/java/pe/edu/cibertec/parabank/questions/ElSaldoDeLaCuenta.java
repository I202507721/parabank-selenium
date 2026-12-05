package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class ElSaldoDeLaCuenta {

    public static Question<BigDecimal> numero(String numeroCuenta) {
        return Question.about("el saldo de la cuenta " + numeroCuenta)
                .answeredBy(actor -> {
                    String textoSaldo = PaginaResumenCuentas.saldoDeCuenta(numeroCuenta)
                            .resolveFor(actor)
                            .waitUntilVisible()
                            .getText();
                    return parsearMonto(textoSaldo);
                });
    }

    public static BigDecimal parsearMonto(String textoMonto) {
        String limpio = textoMonto.replace("$", "").replace(",", "").trim();
        return new BigDecimal(limpio).setScale(2, RoundingMode.HALF_UP);
    }

    private ElSaldoDeLaCuenta() {
    }
}