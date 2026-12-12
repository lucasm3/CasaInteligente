package composite;
import observer.ObservadorCasa;
import java.util.ArrayList;
import java.util.List;

public abstract class Dispositivo implements ElementoCasa {
    private final String nome;
    private final double potencia;
    private boolean ligado;
    private final List<ObservadorCasa> observadores = new ArrayList<>();

    public Dispositivo(String nome, double potencia) {
        this.nome = nome;
        this.potencia = potencia;
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public void ligar() {
        if (ligado) {
            return;
        }
        ligado = true;
        notificar();
    }

    @Override
    public void desligar() {
        if (!ligado) {
            return;
        }
        ligado = false;
        notificar();
    }

    private void notificar() {
        for (ObservadorCasa o : observadores) {
            o.dispositivoMudou(this);
        }
    }

    @Override
    public double consumoWatts() {
        if (ligado) {
            return potencia;
        } else {
            return 0;
        }
    }

    public boolean estaLigado() {
        return ligado;
    }

    @Override
    public void exibir(int nivel) {
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }

        String textoEstado;
        if (ligado) {
            textoEstado = "ligado";
        } else {
            textoEstado = "desligado";
        }

        System.out.println(nome + " [" + textoEstado + "]");
    }

    public void inscrever(ObservadorCasa o) {
        observadores.add(o);
    }

    public void cancelar(ObservadorCasa o) {
        observadores.remove(o);
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        inscrever(o);
    }

    @Override
    public List<Dispositivo> dispositivos() {
        List<Dispositivo> lista = new ArrayList<>();
        lista.add(this);
        return lista;
    }
}