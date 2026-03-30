import java.time.LocalDateTime;

public class TestaCinema {
    public static void main(String[] args) {
        // 1. Instanciar 2 Filmes
        Filme f1 = new Filme(1, "Batman", "Ação", 175);
        Filme f2 = new Filme(2, "Duna", "Ficção Científica", 155);

        // 2. Instanciar Sessão (20/07/2026 às 20h)
        Sessao s = new Sessao(100, LocalDateTime.of(2026, 7, 20, 20, 0), 1);

        // 3. Vincular filme (Agregação)
        s.vincularFilme(f1);

        // 4. Vender 3 ingressos (Composição)
        s.venderIngresso(1, "A1", "Inteira", 40.0f);
        s.venderIngresso(2, "A2", "Meia", 20.0f);
        s.venderIngresso(3, "A3", "Inteira", 40.0f);

        // 5. Imprimir tudo
        s.exibirDadosSessao();
    }
}