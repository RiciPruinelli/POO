import java.time.LocalDateTime;
public class TestaClinica {
    public static void main(String[] args) {
        Medico m = new Medico(1, "Dr. Silva", "Cardio");
        Paciente p = new Paciente(10, "Carlos", "123");
        Consulta c = new Consulta(LocalDateTime.of(2026, 5, 20, 14, 0), 200.0, m, p);
        c.exibir();
    }
}