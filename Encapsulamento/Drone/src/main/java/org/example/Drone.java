public class Drone {
    private String codigo;
    private float altura;
    private int bateria;
    private boolean emVoo;

    public Drone(String codigo, int bateria) {
        this.codigo = codigo;
        setBateria(bateria);
        this.altura = 0;
        this.emVoo = false;
    }

    public void setAltura(float a) {
        if (a >= 0 && a <= 120) {
            this.altura = a;
        } else {
            System.out.println("Aviso: Altura fora do limite permitido (0-120m).");
        }
    }

    public void setBateria(int b) {
        if (b >= 0 && b <= 100) {
            this.bateria = b;
        }
    }

    public void decolar() {
        if (this.bateria > 20) {
            if (testarMotores()) {
                this.emVoo = true;
                setAltura(2);
                System.out.println("Decolagem concluída.");
            }
        } else {
            System.out.println("Bateria muito baixa para decolar!");
        }
    }

    private boolean testarMotores() {
        System.out.println("Testando hélices... Calibrando GPS...");
        return (Math.random() * 10) < 8; // 80% de chance de sucesso
    }

    public void subir(float x) {
        if (emVoo) setAltura(this.altura + x);
    }

    public void descer(float x) {
        if (emVoo) setAltura(this.altura - x);
    }

    @Override
    public String toString() {
        return "Drone: " + codigo + " | Altura: " + altura + "m | Bateria: " + bateria + "% | Em voo: " + emVoo;
    }
}