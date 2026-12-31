import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Mercado simulado: o preco varia ao acaso, nao sao cotacoes reais
 */
public class Mercado {
    private static final int MAX_PRECOS = 120;
    private final List<Double> precos = new ArrayList<>();
    private final Random random;

    public Mercado(double precoInicial, Random random) {
        this.random = random;
        precos.add(precoInicial);

        // Preencher o grafico para nao comecar vazio
        for (int i = 1; i < MAX_PRECOS; i++) {
            avancar();
        }
    }

    public void avancar() {
        double variacao = random.nextGaussian() * 0.01; // cerca de 1% por passo
        double preco = Math.max(1, getPreco() * (1 + variacao));
        precos.add(Math.round(preco * 100.0) / 100.0);

        if (precos.size() > MAX_PRECOS) {
            precos.remove(0);
        }
    }

    public double getPreco() {
        return precos.get(precos.size() - 1);
    }

    public List<Double> getPrecos() {
        return precos;
    }
}
