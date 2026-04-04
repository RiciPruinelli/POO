public class Desenvolvedor {
    protected String nome;
    protected double salario;

    public Desenvolvedor(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void codar() {
        System.out.println("Desenvolvedor genérico escrevendo código...");
    }

    public double calcularBonus() {
        return salario * 0.05; // Bônus padrão de 5%
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Salário: R$" + salario;
    }
}