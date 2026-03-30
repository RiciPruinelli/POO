import java.util.ArrayList;

public class Projeto {
    private int id;
    private String nomeProjeto;
    private ArrayList<Programador> programadores;

    public Projeto(int id, String nomeProjeto) {
        this.id = id;
        this.nomeProjeto = nomeProjeto;
        this.programadores = new ArrayList<>();
    }

    public void adicionarProgramador(Programador p) {
        this.programadores.add(p);
    }

    public void listarEquipe() {
        System.out.println("Equipe do Projeto: " + nomeProjeto);
        for (Programador p : programadores) {
            System.out.println("- " + p.getNome() + " (Linguagem: " + p.getLinguagem() + ")");
        }
    }
}