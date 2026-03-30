import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Consulta {
    private LocalDateTime data;
    private double valor;
    private Medico medico;
    private Paciente paciente;

    public Consulta(LocalDateTime data, double valor, Medico m, Paciente p) {
        this.data = data; this.valor = valor; this.medico = m; this.paciente = p;
    }

    public void exibir() {
        DateTimeFormatter f = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        System.out.println("Consulta: " + data.format(f) + " | Med: " + medico.getNome() + " | Pac: " + paciente.getNome());
    }
}