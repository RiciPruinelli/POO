public class TestaVenda {
    public static void main(String[] args) {
        // Produtos já existem (Estoque)
        Produto p1 = new Produto(1, "Arroz 5kg", 25.0);
        Produto p2 = new Produto(2, "Feijão 1kg", 8.5);

        // Cliente já existe
        Cliente c = new Cliente(10, "Maria Souza");

        // Realizando a venda
        Venda v = new Venda(c);
        v.adicionarItem(1, 2, p1); // 2 unidades de arroz
        v.adicionarItem(2, 3, p2); // 3 unidades de feijão

        v.exibirResumo();
    }
}