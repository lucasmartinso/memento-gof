package org.example;

public class PacienteEstadoUTI implements PacienteEstado {
    private PacienteEstadoUTI() {};
    private static PacienteEstadoUTI instance = new PacienteEstadoUTI();
    public static PacienteEstadoUTI getInstance() { return instance; }

    public String getNomeEstado() {
        return "UTI";
    }
}