package pe.edu.cibertec.parabank.models;

public record DatosPago(
        String beneficiario,
        String direccion,
        String ciudad,
        String estado,
        String codigoPostal,
        String telefono,
        String cuentaDestino,
        String verificarCuenta,
        String monto
) {
    public static DatosPago exitoso(String beneficiario, String monto) {
        return new DatosPago(
                beneficiario,
                "Av. Javier Prado 456",
                "Lima",
                "Lima",
                "15036",
                "987654321",
                "12345",
                "12345",
                monto
        );
    }

    public static DatosPago conCuentaVerificacionDistinta() {
        return new DatosPago(
                "Luz del Sur",
                "Av. Javier Prado 456",
                "Lima",
                "Lima",
                "15036",
                "987654321",
                "12345",
                "99999",
                "50"
        );
    }
}