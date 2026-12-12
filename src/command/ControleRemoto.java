package command;

import java.util.ArrayDeque;
import java.util.Deque;

public class ControleRemoto {
    private final Comando[] botoes = new Comando[6];
    private final Deque<Comando> pilhaDesfazer = new ArrayDeque<>();
    private final Deque<Comando> pilhaRefazer = new ArrayDeque<>();

    public void definirBotao(int numero, Comando comando) {
        if (numero < 0 || numero >= botoes.length) {
            System.out.println("Aviso: botão " + numero + " não existe.");
            return;
        }
        botoes[numero] = comando;
    }

    public void pressionar(int numero) {
        if (numero < 0 || numero >= botoes.length || botoes[numero] == null) {
            System.out.println("Aviso: botão " + numero + " está vazio.");
            return;
        }
        Comando c = botoes[numero];
        System.out.println(">> Botão " + numero + ": " + c.descricao());
        c.executar();
        pilhaDesfazer.push(c);
        pilhaRefazer.clear();
    }

    public void desfazer() {
        if (pilhaDesfazer.isEmpty()) {
            System.out.println("Aviso: nada para desfazer.");
            return;
        }
        Comando c = pilhaDesfazer.pop();
        System.out.println(">> Desfazer: " + c.descricao());
        c.desfazer();
        pilhaRefazer.push(c);
    }

    public void refazer() {
        if (pilhaRefazer.isEmpty()) {
            System.out.println("Aviso: nada para refazer.");
            return;
        }
        Comando c = pilhaRefazer.pop();
        System.out.println(">> Refazer: " + c.descricao());
        c.executar();
        pilhaDesfazer.push(c);
    }
}