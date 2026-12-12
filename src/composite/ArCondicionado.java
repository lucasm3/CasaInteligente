package composite;

public class ArCondicionado extends Dispositivo {
    private double temperatura = 24;

    public ArCondicionado(String nome) {
        super(nome, 1200);
    }

    public double getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
        System.out.println(nome() + ": temperatura ajustada para "
                + String.format("%.0f", temperatura) + " °C");
    }
}