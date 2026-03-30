public class ItemVenda {
    private int id;
    private int quantidade;
    private Produto produto; // Agregação de Produto

    public ItemVenda(int id, int quantidade, Produto produto) {
        this.id = id;
        this.quantidade = quantidade;
        this.produto = produto;
    }

    public double calcularSubtotal() {
        return quantidade * produto.getPreco();
    }

    @Override
    public String toString() {
        return quantidade + "x " + produto.getNome() + " = R$" + calcularSubtotal();
    }
}