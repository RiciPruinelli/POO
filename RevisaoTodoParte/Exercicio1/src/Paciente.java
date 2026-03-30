public class Paciente {
    private int id;
    private String nome, cpf;
    public Paciente(int id, String nome, String cpf) {
        this.id = id; this.nome = nome; this.cpf = cpf;
    }
    public String getNome() { return nome; }
}