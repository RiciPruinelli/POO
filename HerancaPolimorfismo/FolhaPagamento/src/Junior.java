
public class Junior extends Desenvolvedor {
    public Junior(String nome, double salario) { super(nome, salario); }
    @Override
    public void codar() { System.out.println("Junior: Codando com ajuda de tutoriais."); }
    @Override
    public double calcularBonus() { return salario * 0.10; }
}

