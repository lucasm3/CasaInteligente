package composite;

import observer.ObservadorCasa;
import java.util.ArrayList;
import java.util.List;

public class Grupo implements ElementoCasa {
    private final String nome;
    private final List<ElementoCasa> filhos = new ArrayList<>();

    public Grupo(String nome) {
        this.nome = nome;
    }

    @Override
    public String nome() {
        return nome;
    }

    @Override
    public void ligar() {
        for (ElementoCasa filho : filhos) {
            filho.ligar();
        }
    }

    @Override
    public void desligar() {
        for (ElementoCasa filho : filhos) {
            filho.desligar();
        }
    }

    @Override
    public double consumoWatts() {
        double total = 0;
        for (ElementoCasa filho : filhos) {
            total += filho.consumoWatts();
        }
        return total;
    }

    @Override
    public void exibir(int nivel) {
        for (int i = 0; i < nivel; i++) {
            System.out.print("  ");
        }
        System.out.println(nome + " (" + String.format("%.0f", consumoWatts()) + " W)");
        for (ElementoCasa filho : filhos) {
            filho.exibir(nivel + 1);
        }
    }

    public void adicionar(ElementoCasa elemento) {
        if (elemento == this) {
            throw new IllegalArgumentException("Um grupo não pode conter a si mesmo");
        }
        filhos.add(elemento);
    }

    public void remover(ElementoCasa elemento) {
        filhos.remove(elemento);
    }

    @Override
    public void inscreverEmTodos(ObservadorCasa o) {
        for (ElementoCasa filho : filhos) {
            filho.inscreverEmTodos(o);
        }
    }

    @Override
    public List<Dispositivo> dispositivos() {
        List<Dispositivo> lista = new ArrayList<>();
        for (ElementoCasa filho : filhos) {
            lista.addAll(filho.dispositivos());
        }
        return lista;
    }
}