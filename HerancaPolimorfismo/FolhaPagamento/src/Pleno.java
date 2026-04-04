
public class Pleno extends Desenvolvedor {
    public Pleno(String nome, double salario) { super(nome, salario); }
    @Override
    public void codar() { System.out.println("Pleno: Codando e resolvendo bugs complexos."); }
    @Override
    public double calcularBonus() { return salario * 0.15; }
}
