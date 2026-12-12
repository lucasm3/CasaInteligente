package command;

import composite.Dispositivo;
import composite.ElementoCasa;

import java.util.ArrayList;
import java.util.List;

public class DesligarComando implements Comando {
    private final ElementoCasa alvo;
    private final List<Dispositivo> ligadosAntes = new ArrayList<>();

    public DesligarComando(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    @Override
    public void executar() {
        ligadosAntes.clear();
        for (Dispositivo d : alvo.dispositivos()) {
            if (d.estaLigado()) {
                ligadosAntes.add(d);
            }
        }
        alvo.desligar();
    }

    @Override
    public void desfazer() {
        for (Dispositivo d : ligadosAntes) {
            d.ligar();
        }
    }

    @Override
    public String descricao() {
        return "Desligar " + alvo.nome();
    }
}