package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.models.DatosPago;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    // TODO Pregunta 1: agrega un @DataTableType que convierta la tabla del formulario en un Cliente.

    @DataTableType
    public Cliente clienteDesdeTablaVertical(DataTable tabla) {
        Map<String, String> datos = new HashMap<>();
        for (List<String> fila : tabla.cells()) {
            if (fila.size() >= 2 && fila.get(0) != null) {
                datos.put(fila.get(0).trim(), fila.get(1));
            }
        }
        return new Cliente(
                datos.get("nombre"),
                datos.get("apellido"),
                datos.get("direccion"),
                datos.get("ciudad"),
                datos.get("estado"),
                datos.get("codigoPostal"),
                datos.get("telefono"),
                datos.get("ssn"),
                datos.get("usuario"),
                datos.get("clave"),
                datos.get("confirmacion")
        );
    }

    @DataTableType
    public DatosPago datosPagoDesdeTablaVertical(DataTable tabla) {
        Map<String, String> datos = new HashMap<>();
        for (List<String> fila : tabla.cells()) {
            if (fila.size() >= 2 && fila.get(0) != null) {
                datos.put(fila.get(0).trim(), fila.get(1));
            }
        }
        return new DatosPago(
                datos.getOrDefault("beneficiario", ""),
                datos.getOrDefault("direccion", ""),
                datos.getOrDefault("ciudad", ""),
                datos.getOrDefault("estado", ""),
                datos.getOrDefault("codigoPostal", ""),
                datos.getOrDefault("telefono", ""),
                datos.getOrDefault("cuentaDestino", ""),
                datos.getOrDefault("verificarCuenta", ""),
                datos.getOrDefault("monto", "")
        );
    }
}
