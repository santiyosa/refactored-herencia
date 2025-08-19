public class Coche extends Vehiculo {
    private String numeroPuertas;
    private boolean aireAcondicionado;

    public Coche() {
    }

    public Coche(String numeroPuertas, boolean aireAcondicionado) {
        this.numeroPuertas = numeroPuertas;
        this.aireAcondicionado = aireAcondicionado;
    }

    public void reversa() {
        System.out.println("Reversando");
    }

    public void encerderAire() {
        System.out.println("Encendiendo aire");
    }

    public void apagarAire() {
        System.out.println("Apagando aire");

    }

    public String getNumeroPuertas() {
        return this.numeroPuertas;
    }

    public void setNumeroPuertas(String numeroPuertas) {
        this.numeroPuertas = numeroPuertas;
    }

    public boolean isAireAcondicionado() {
        return this.aireAcondicionado;
    }

    public boolean getAireAcondicionado() {
        return this.aireAcondicionado;
    }

    public void setAireAcondicionado(boolean aireAcondicionado) {
        this.aireAcondicionado = aireAcondicionado;
    }

}
