package observer;

import composite.Dispositivo;
import composite.ElementoCasa;

public class AlertaConsumo implements ObservadorCasa {
    private final ElementoCasa casa;
    private final double limite;
    private boolean acimaDoLimite = false;

    public AlertaConsumo(ElementoCasa casa, double limite) {
        this.casa = casa;
        this.limite = limite;
    }

    @Override
    public void dispositivoMudou(Dispositivo d) {
        double consumo = casa.consumoWatts();

        if (consumo > limite && !acimaDoLimite) {
            System.out.println("ALERTA: consumo de " + String.format("%.0f", consumo) + " W passou do limite de " + String.format("%.0f", limite) + " W!");
            acimaDoLimite = true;
        } else if (consumo <= limite) {
            acimaDoLimite = false;
        }
    }
}