public class Senior extends Desenvolvedor {
    public Senior(String nome, double salario) { super(nome, salario); }
    @Override
    public void codar() { System.out.println("Senior: Arquitetando soluções e revisando código."); }
    @Override
    public double calcularBonus() { return salario * 0.25; }
}