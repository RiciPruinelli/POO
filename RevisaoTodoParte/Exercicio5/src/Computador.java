public class Computador {
    private int id;
    private String marca;
    private Processador processador; // Composição

    public Computador(int id, String marca, String marcaProc, String modeloProc, double freqProc) {
        this.id = id;
        this.marca = marca;
        // O processador nasce dentro do computador
        this.processador = new Processador(marcaProc, modeloProc, freqProc);
    }

    public void mostrarInfo() {
        System.out.println("PC: " + marca + " | Processador: " + processador.getModelo());
    }
}