import java.time.LocalDate;

public class TestaBiblioteca {
    public static void main(String[] args) {
        Leitor leitor = new Leitor(1, "Ana Maria");
        Livro livro = new Livro(101, "Dom Casmurro", "Machado de Assis");

        Emprestimo emp = new Emprestimo(LocalDate.now(), LocalDate.now().plusDays(7), leitor, livro);

        System.out.println(emp.toString());
    }
}