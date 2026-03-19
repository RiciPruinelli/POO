public class SmartTV {
    private String marca, modelo;
    private int volume;
    private boolean internet;
    public SmartTV(01,2
            3{
    }
})

    public SmartTV(Sting marca, String modelo, int volume, boolean internet) {

        this.setMarca(marca);
        this.setModelo(modelo);
        this.setVolume(volume);
        this.internet = internet;
    }

    public void setVolume(int volume) {
        if (volume >= 0 && volume <= 100) {
            this.volume = volume;
        } else System.out.println("Volume invalido");
    }
    public int getVolume(){
        return this.volume;
    }

    public void setMarca(String marca){
        //metodo lenght é de instancia
        if (marca.length() <= 30){
            this.marca = marca;
        }
        else System.out.println("Marca invalida");
    }

    public String getMarca() {
        return this.marca;
    }

    public void setModelo(String modelo){
        //metodo lenght é de instancia
        char letraInicial = modelo.charArt(0);
        boolean resp = Character.isUpperCase(letraInicial);
        if (resp){
            this.modelo = modelo;
        }
        else System.out.println("Modelo invalido");
    }

    public String getModelo(){
        return this.modelo;
    }
public void aumentaVolume(int x){
        this.setVolume(this.volume + x);
}

    public void diminuirVolume(int x) {
        this.setVolume(this.volume + x);
    }

    public void abrirYToutube(){
        //conecta Internet
        if(this.conectaInternet()){
            System.out.println("Youtube abrindo");
        }
        else System.out.println("Sem internet para abrir o Youtube");

    }

    private boolean conectaInternet(){
        System.out.println("Verificando conecxões disponiveis");
        System.out.println("Consultando as credenciais");
        int randomico = (int) (Math.random() * 10);
        if (randomico < 5){
            System.out.println("IP gerado com sucesso");
            return true;
        }
        else {
            System.out.println("Falha na conexão");
            return false;
        }
}