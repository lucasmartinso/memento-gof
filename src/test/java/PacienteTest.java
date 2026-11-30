import org.example.*;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class PacienteTest {
    @Test
    void deveArmazenarEstados() {
        Paciente paciente = new Paciente();
        paciente.setEstado(PacienteEstadoTriagem.getInstance());
        paciente.setEstado(PacienteEstadoInternado.getInstance());
        assertEquals(2, paciente.getEstados().size());
    }

    @Test
    void deveRetornarEstadoInicial() {
        Paciente paciente = new Paciente();
        paciente.setEstado(PacienteEstadoTriagem.getInstance());
        paciente.setEstado(PacienteEstadoInternado.getInstance());
        paciente.restauraEstado(0);
        assertEquals(PacienteEstadoTriagem.getInstance(), paciente.getEstado());
    }

    @Test
    void deveRetornarEstadoAnterior() {
        Paciente paciente = new Paciente();
        paciente.setEstado(PacienteEstadoTriagem.getInstance());
        paciente.setEstado(PacienteEstadoInternado.getInstance());
        paciente.setEstado(PacienteEstadoUTI.getInstance());
        paciente.setEstado(PacienteEstadoAlta.getInstance());
        paciente.restauraEstado(2);
        assertEquals(PacienteEstadoUTI.getInstance(), paciente.getEstado());
    }

    @Test
    void deveRetornarExcecaoIndiceInvalido() {
        try {
            Paciente paciente = new Paciente();
            paciente.restauraEstado(0);
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Indice invalido", e.getMessage());
        }
    }
}