public class TestaEdificio {
    public static void main(String[] args) {
        Edificio ed = new Edificio("Torre de Franca", "Rua das Flores, 123");

        // Passamos apenas os tipos primitivos (int, int)
        ed.construirApartamento(101, 1);
        ed.construirApartamento(201, 2);
        ed.construirApartamento(301, 3);

        ed.listarApartamentos();
    }
}