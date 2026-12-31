/**
 * Conta com dinheiro virtual e o numero de acoes que o trader tem
 */
public class conta {
    public static final double SALDO_INICIAL = 10000;

    private double saldo;
    private int acoes;

    public conta(double saldo, int acoes) {
        this.saldo = saldo;
        this.acoes = acoes;
    }

    public void comprar(int quantidade, double preco) {
        validar(quantidade);
        if (quantidade * preco > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
        saldo = arredondar(saldo - quantidade * preco);
        acoes += quantidade;
    }

    public void vender(int quantidade, double preco) {
        validar(quantidade);
        if (quantidade > acoes) {
            throw new IllegalArgumentException("Nao tem acoes suficientes.");
        }
        saldo = arredondar(saldo + quantidade * preco);
        acoes -= quantidade;
    }

    /**
     * Dinheiro mais o valor das acoes ao preco atual
     */
    public double getValorTotal(double preco) {
        return arredondar(saldo + acoes * preco);
    }

    public double getSaldo() {
        return saldo;
    }

    public int getAcoes() {
        return acoes;
    }

    private static void validar(int quantidade) {
        if (quantidade <= 0) {
            throw new IllegalArgumentException("A quantidade deve ser maior do que zero.");
        }
    }

    private static double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
