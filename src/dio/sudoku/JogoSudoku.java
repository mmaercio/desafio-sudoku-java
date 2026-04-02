package dio.sudoku;

import java.util.Scanner;

public class JogoSudoku {
    private final Tabuleiro tabuleiro;
    private final Scanner scanner;

    public JogoSudoku() {
        this.tabuleiro = new Tabuleiro();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao;

        do {
            tabuleiro.exibirTabuleiro();
            System.out.println("\n1 - Inserir número");
            System.out.println("2 - Remover número");
            System.out.println("3 - Verificar status");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();

            switch (opcao) {
                case 1 -> inserirNumero();
                case 2 -> removerNumero();
                case 3 -> verificarStatus();
                case 4 -> System.out.println("Encerrando o jogo...");
                default -> System.out.println("Opção inválida.");
            }

        } while (opcao != 4 && !tabuleiro.jogoCompleto());

        if (tabuleiro.jogoCompleto()) {
            tabuleiro.exibirTabuleiro();
            System.out.println("Parabéns! Você concluiu o Sudoku.");
        }
    }

    private void inserirNumero() {
        System.out.print("Linha (0 a 8): ");
        int linha = scanner.nextInt();

        System.out.print("Coluna (0 a 8): ");
        int coluna = scanner.nextInt();

        System.out.print("Valor (1 a 9): ");
        int valor = scanner.nextInt();

        boolean inserido = tabuleiro.inserirNumero(linha, coluna, valor);

        if (inserido) {
            System.out.println("Número inserido com sucesso.");
        } else {
            System.out.println("Não foi possível inserir o número.");
        }
    }

    private void removerNumero() {
        System.out.print("Linha (0 a 8): ");
        int linha = scanner.nextInt();

        System.out.print("Coluna (0 a 8): ");
        int coluna = scanner.nextInt();

        boolean removido = tabuleiro.removerNumero(linha, coluna);

        if (removido) {
            System.out.println("Número removido com sucesso.");
        } else {
            System.out.println("Não foi possível remover o número.");
        }
    }

    private void verificarStatus() {
        if (tabuleiro.jogoCompleto()) {
            System.out.println("O jogo foi concluído com sucesso.");
        } else {
            System.out.println("O jogo ainda não foi concluído.");
        }
    }
}