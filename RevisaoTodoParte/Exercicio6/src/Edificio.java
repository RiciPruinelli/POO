import java.util.ArrayList;

public class Edificio {
    private String nome;
    private String endereco;
    private ArrayList<Apartamento> apartamentos;

    public Edificio(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
        this.apartamentos = new ArrayList<>();
    }

    public void construirApartamento(int num, int andar) {
        // COMPOSIÇÃO: O objeto Apartamento é criado dentro do Edifício
        Apartamento novoApto = new Apartamento(num, andar);
        this.apartamentos.add(novoApto);
    }

    public void listarApartamentos() {
        System.out.println("Edifício: " + nome);
        for (Apartamento a : apartamentos) {
            System.out.println(a.toString());
        }
    }
}