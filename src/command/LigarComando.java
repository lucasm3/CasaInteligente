package command;

import composite.Dispositivo;
import composite.ElementoCasa;

import java.util.ArrayList;
import java.util.List;

public class LigarComando implements Comando {
    private final ElementoCasa alvo;
    private final List<Dispositivo> desligadosAntes = new ArrayList<>();

    public LigarComando(ElementoCasa alvo) {
        this.alvo = alvo;
    }

    @Override
    public void executar() {
        desligadosAntes.clear();
        for (Dispositivo d : alvo.dispositivos()) {
            if (!d.estaLigado()) {
                desligadosAntes.add(d);
            }
        }
        alvo.ligar();
    }

    @Override
    public void desfazer() {
        for (Dispositivo d : desligadosAntes) {
            d.desligar();
        }
    }

    @Override
    public String descricao() {
        return "Ligar " + alvo.nome();
    }
}