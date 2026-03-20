import java.util.ArrayList;

public class Disciplina {
    private int id;
    private String nome;
    private String professor;
    private ArrayList<Aluno> listaAlunos;
    private ArrayList<Avaliacao> listaAvaliacoes;

    public Disciplina(int id, String nome, String professor) {
        this.id = id;
        this.nome = nome;
        this.professor = professor;
        this.listaAlunos = new ArrayList<>();
        this.listaAvaliacoes = new ArrayList<>();
    }


    public void matricularAluno(Aluno a) {
        this.listaAlunos.add(a);
    }


    public void criarAvaliacao(int id, String nome) {
        Avaliacao novaAv = new Avaliacao(id, nome);
        this.listaAvaliacoes.add(novaAv);
    }


    public Avaliacao getAvaliacaoPorNome(String nome) {
        for (Avaliacao av : listaAvaliacoes) {
            if (av.toString().contains(nome)) return av;
        }
        return null;
    }

    @Override
    public String toString() {
        return "DISCIPLINA: " + nome + " (Prof. " + professor + ")" +
                "\nALUNOS MATRICULADOS: " + listaAlunos +
                "\nAVALIAÇÕES DA DISCIPLINA: " + listaAvaliacoes;
    }
}