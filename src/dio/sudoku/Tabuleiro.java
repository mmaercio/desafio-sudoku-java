package dio.sudoku;

public class Tabuleiro {
    private final Celula[][] grade = new Celula[9][9];

    public Tabuleiro() {
        inicializarTabuleiro();
    }

    private void inicializarTabuleiro() {
        int[][] valores = {
                {0, 0, 9, 0, 8, 6, 2, 0, 0},
                {0, 3, 0, 0, 7, 0, 0, 9, 6},
                {0, 6, 0, 0, 1, 0, 0, 0, 5},
                {5, 0, 3, 0, 0, 0, 0, 8, 0},
                {0, 9, 0, 1, 2, 5, 0, 6, 0},
                {0, 4, 0, 0, 0, 0, 1, 0, 7},
                {7, 0, 0, 0, 3, 0, 0, 1, 0},
                {9, 8, 0, 0, 4, 0, 0, 2, 0},
                {0, 0, 6, 8, 5, 0, 4, 0, 0}
        };

        boolean[][] fixas = {
                {false, false, true, false, true, true, true, false, false},
                {false, true, false, false, true, false, false, true, true},
                {false, true, false, false, true, false, false, false, true},
                {true, false, true, false, false, false, false, true, false},
                {false, true, false, true, true, true, false, true, false},
                {false, true, false, false, false, false, true, false, true},
                {true, false, false, false, true, false, false, true, false},
                {true, true, false, false, true, false, false, true, false},
                {false, false, true, true, true, false, true, false, false}
        };

        for (int linha = 0; linha < 9; linha++) {
            for (int coluna = 0; coluna < 9; coluna++) {
                grade[linha][coluna] = new Celula(valores[linha][coluna], fixas[linha][coluna]);
            }
        }
    }

    public void exibirTabuleiro() {
        System.out.println("\n===== SUDOKU =====");
        for (int linha = 0; linha < 9; linha++) {
            if (linha % 3 == 0) {
                System.out.println("+-------+-------+-------+");
            }

            for (int coluna = 0; coluna < 9; coluna++) {
                if (coluna % 3 == 0) {
                    System.out.print("| ");
                }

                int valor = grade[linha][coluna].getValor();
                System.out.print((valor == 0 ? "." : valor) + " ");
            }
            System.out.println("|");
        }
        System.out.println("+-------+-------+-------+");
    }

    public boolean inserirNumero(int linha, int coluna, int valor) {
        if (!posicaoValida(linha, coluna) || valor < 1 || valor > 9) {
            return false;
        }

        Celula celula = grade[linha][coluna];

        if (celula.isFixa()) {
            return false;
        }

        if (!movimentoValido(linha, coluna, valor)) {
            return false;
        }

        celula.setValor(valor);
        return true;
    }

    public boolean removerNumero(int linha, int coluna) {
        if (!posicaoValida(linha, coluna)) {
            return false;
        }

        Celula celula = grade[linha][coluna];

        if (celula.isFixa()) {
            return false;
        }

        celula.setValor(0);
        return true;
    }

    private boolean posicaoValida(int linha, int coluna) {
        return linha >= 0 && linha < 9 && coluna >= 0 && coluna < 9;
    }

    public boolean movimentoValido(int linha, int coluna, int valor) {
        for (int i = 0; i < 9; i++) {
            if (grade[linha][i].getValor() == valor && i != coluna) {
                return false;
            }
            if (grade[i][coluna].getValor() == valor && i != linha) {
                return false;
            }
        }

        int inicioLinha = (linha / 3) * 3;
        int inicioColuna = (coluna / 3) * 3;

        for (int i = inicioLinha; i < inicioLinha + 3; i++) {
            for (int j = inicioColuna; j < inicioColuna + 3; j++) {
                if (grade[i][j].getValor() == valor && (i != linha || j != coluna)) {
                    return false;
                }
            }
        }

        return true;
    }

    public boolean jogoCompleto() {
        for (int linha = 0; linha < 9; linha++) {
            for (int coluna = 0; coluna < 9; coluna++) {
                int valor = grade[linha][coluna].getValor();

                if (valor == 0) {
                    return false;
                }

                grade[linha][coluna].setValor(0);
                boolean valido = movimentoValido(linha, coluna, valor);
                grade[linha][coluna].setValor(valor);

                if (!valido) {
                    return false;
                }
            }
        }
        return true;
    }
}