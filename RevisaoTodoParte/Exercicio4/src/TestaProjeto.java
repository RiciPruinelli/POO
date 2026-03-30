public class TestaProjeto {
    public static void main(String[] args) {
        Programador p1 = new Programador(1, "Alice", "Java");
        Programador p2 = new Programador(2, "Bob", "Python");

        Projeto proj = new Projeto(101, "Sistema de Gestão");
        proj.adicionarProgramador(p1);
        proj.adicionarProgramador(p2);

        proj.listarEquipe();
    }
}