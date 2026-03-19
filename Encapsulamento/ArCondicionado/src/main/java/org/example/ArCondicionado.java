public class ArCondicionado {
    private String marca;
    private String modelo;
    private int temperatura;
    private boolean ligado;
    
    public ArCondicionado() {}


    public ArCondicionado(String marca, String modelo, int temperatura, boolean ligado) {
        setMarca(marca);
        this.modelo = modelo;
        setTemperatura(temperatura);
        this.ligado = ligado;
    }


    public void setTemperatura(int t) {
        if (t >= 16 && t <= 30) {
            this.temperatura = t;
        } else {
            System.out.println("Temperatura fora da faixa");
        }
    }


    public void setMarca(String m) {
        if (m != null && m.length() >= 3) {
            this.marca = m;
        } else {
            System.out.println("Marca inválida (mínimo 3 caracteres)");
        }
    }

    public void ativarModoTurbo() {
        if (verificarCompressor()) {
            setTemperatura(16);
            System.out.println("Modo Turbo Ativado! Temperatura em 16°C.");
        } else {
            System.out.println("Falha no compressor. Não foi possível ativar o Turbo.");
        }
    }

    private boolean verificarCompressor() {
        // Math.random() gera de 0.0 a 1.0. Multiplicando por 10, temos 0 a 10.
        return (Math.random() * 10) > 2;
    }

    @Override
    public String toString() {
        return "Ar [Marca: " + marca + " | Modelo: " + modelo +
                " | Temp: " + temperatura + " | Ligado: " + ligado + "]";
    }
}