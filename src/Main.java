import command.*;
import composite.*;
import observer.*;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        Lampada lampadaSala = new Lampada("Lâmpada da sala");
        Televisao tvSala = new Televisao("TV da sala");
        Lampada lampadaCozinha = new Lampada("Lâmpada da cozinha");
        Lampada lampadaQuarto = new Lampada("Lâmpada do quarto");
        ArCondicionado arQuarto = new ArCondicionado("Ar do quarto");

        Grupo casa = new Grupo("Casa");
        Grupo terreo = new Grupo("Térreo");
        Grupo superior = new Grupo("Andar superior");
        Grupo sala = new Grupo("Sala");
        Grupo cozinha = new Grupo("Cozinha");
        Grupo quarto = new Grupo("Quarto");

        sala.adicionar(lampadaSala);
        sala.adicionar(tvSala);
        cozinha.adicionar(lampadaCozinha);
        quarto.adicionar(lampadaQuarto);
        quarto.adicionar(arQuarto);
        terreo.adicionar(sala);
        terreo.adicionar(cozinha);
        superior.adicionar(quarto);
        casa.adicionar(terreo);
        casa.adicionar(superior);

        PainelConsumo painel = new PainelConsumo(casa);
        LogEventos log = new LogEventos();
        AlertaConsumo alerta = new AlertaConsumo(casa, 1000);
        casa.inscreverEmTodos(painel);
        casa.inscreverEmTodos(log);
        casa.inscreverEmTodos(alerta);

        List<Comando> passosBoaNoite = new ArrayList<>();
        passosBoaNoite.add(new DesligarComando(terreo));
        passosBoaNoite.add(new DesligarComando(lampadaQuarto));
        passosBoaNoite.add(new AjustarTemperaturaComando(arQuarto, 22));
        passosBoaNoite.add(new LigarComando(arQuarto));
        MacroComando boaNoite = new MacroComando("Boa noite", passosBoaNoite);

        ControleRemoto controle = new ControleRemoto();
        controle.definirBotao(0, new LigarComando(sala));
        controle.definirBotao(1, new LigarComando(lampadaCozinha));
        controle.definirBotao(2, boaNoite);
        controle.definirBotao(3, new AjustarTemperaturaComando(arQuarto, 18));

        titulo("Passo 1: início");
        casa.exibir(0);
        consumo(casa);

        titulo("Passo 2: pressionar(0)");
        controle.pressionar(0);
        consumo(casa);

        titulo("Passo 3: pressionar(1)");
        controle.pressionar(1);
        consumo(casa);

        titulo("Passo 4: pressionar(2)");
        controle.pressionar(2);
        consumo(casa);

        titulo("Passo 5: desfazer()");
        controle.desfazer();
        consumo(casa);

        titulo("Passo 6: refazer()");
        controle.refazer();
        consumo(casa);

        titulo("Passo 7: pressionar(3)");
        controle.pressionar(3);
        consumo(casa);

        titulo("Passo 8: desfazer()");
        controle.desfazer();
        consumo(casa);

        titulo("Passo 9: desfazer()");
        controle.desfazer();
        consumo(casa);

        titulo("Passo 10: desfazer() duas vezes");
        controle.desfazer();
        controle.desfazer();
        consumo(casa);

        titulo("Passo 11: desfazer()");
        controle.desfazer();
        consumo(casa);

        titulo("Log de eventos");
        log.imprimir();
    }

    private static void titulo(String texto) {
        System.out.println();
        System.out.println("===== " + texto + " =====");
    }

    private static void consumo(ElementoCasa casa) {
        System.out.println("Consumo total: " + String.format("%.0f", casa.consumoWatts()) + " W");
    }
}