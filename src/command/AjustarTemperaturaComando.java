package command;
import composite.ArCondicionado;

public class AjustarTemperaturaComando implements Comando {
    private final ArCondicionado ar;
    private final double graus;
    private double anterior;

    public AjustarTemperaturaComando(ArCondicionado ar, double graus) {
        this.ar = ar;
        this.graus = graus;
    }

    @Override
    public void executar() {
        anterior = ar.getTemperatura();
        ar.setTemperatura(graus);
    }

    @Override
    public void desfazer() {
        ar.setTemperatura(anterior);
    }

    @Override
    public String descricao() {
        return "Ajustar " + ar.nome() + " para " + String.format("%.0f", graus) + " °C";
    }
}