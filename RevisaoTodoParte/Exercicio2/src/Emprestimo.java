import java.time.LocalDate;

public class Emprestimo {
    private LocalDate dataEmprestimo;
    private LocalDate dataDevolucaoPrevista;
    private Leitor leitor;
    private Livro livro;

    public Emprestimo(LocalDate dataE, LocalDate dataD, Leitor leitor, Livro livro) {
        this.dataEmprestimo = dataE;
        this.dataDevolucaoPrevista = dataD;
        this.leitor = leitor;
        this.livro = livro;
    }

    @Override
    public String toString() {
        return "Resumo do Empréstimo: [Leitor: " + leitor.getNome() +
                " | Livro: " + livro.getTitulo() +
                " | Devolução em: " + dataDevolucaoPrevista + "]";
    }
}