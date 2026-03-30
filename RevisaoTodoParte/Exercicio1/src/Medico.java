public class Medico {
    private int id;
    private String nome, especialidade;
    public Medico(int id, String nome, String especialidade) {
        this.id = id; this.nome = nome; this.especialidade = especialidade;
    }
    public String getNome() { return nome; }
    public String getEspecialidade() { return especialidade; }
}