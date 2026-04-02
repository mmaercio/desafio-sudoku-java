package dio.sudoku;

public class Celula {
    private int valor;
    private final boolean fixa;

    public Celula(int valor, boolean fixa) {
        this.valor = valor;
        this.fixa = fixa;
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        this.valor = valor;
    }

    public boolean isFixa() {
        return fixa;
    }

    public boolean estaVazia() {
        return valor == 0;
    }
}