import java.util.ArrayList;

public class Venda {
    private Cliente cliente; // Agregação
    private ArrayList<ItemVenda> itens; // Composição

    public Venda(Cliente cliente) {
        this.cliente = cliente;
        this.itens = new ArrayList<>();
    }

    public void adicionarItem(int idItem, int qtd, Produto p) {
        // COMPOSIÇÃO: ItemVenda nasce aqui
        ItemVenda novoItem = new ItemVenda(idItem, qtd, p);
        this.itens.add(novoItem);
    }

    public void exibirResumo() {
        System.out.println("Venda para: " + cliente.getNome());
        double total = 0;
        for (ItemVenda i : itens) {
            System.out.println(i.toString());
            total += i.calcularSubtotal();
        }
        System.out.println("TOTAL DA VENDA: R$" + total);
    }
}