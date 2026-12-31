import java.io.File;
import java.nio.file.Files;
import java.util.Random;

/**
 * Testes de validacao sem bibliotecas externas. Termina com erro se algum falhar.
 */
public class TradingTest {

    public static void main(String[] args) throws Exception {
        File file = File.createTempFile("traders", ".xml");
        file.delete();
        file.deleteOnExit();
        TraderXml traders = new TraderXml(file);

        verificar(traders.login("123", "abc!2345") == null, "sem ficheiro nao ha login");
        Trader ana = traders.registar("Ana", "0123", "abc!2345");
        verificar(ana.getN_Conta().equals("0123") && ana.getNome().equals("Ana"), "dados do trader");
        falha(() -> traders.registar("Rui", "0123", "xyz!2345"), "conta repetida");
        verificar(traders.login("0123", "errada") == null, "senha errada");
        verificar(!Files.readString(file.toPath()).contains("abc!2345"), "senha cifrada no XML");

        ana.getConta().comprar(10, 99.5);
        verificar(ana.getConta().getSaldo() == 9005 && ana.getConta().getAcoes() == 10, "compra");
        falha(() -> ana.getConta().comprar(1000, 99.5), "compra sem saldo");
        falha(() -> ana.getConta().vender(11, 99.5), "venda sem acoes");
        falha(() -> ana.getConta().comprar(-1, 99.5), "quantidade negativa");
        ana.getConta().vender(4, 100);
        verificar(ana.getConta().getValorTotal(100) == 10005, "valor total");

        traders.guardarConta(ana);
        conta lida = traders.login("0123", "abc!2345").getConta();
        verificar(lida.getSaldo() == 9405 && lida.getAcoes() == 6, "conta guardada no XML");

        Mercado mercado = new Mercado(100, new Random(3));
        for (int i = 0; i < 5000; i++) {
            mercado.avancar();
            if (mercado.getPreco() < 1) {
                throw new AssertionError("preco invalido");
            }
        }
        verificar(mercado.getPrecos().size() == 120, "historico limitado");
        System.out.println("Todos os testes passaram");
    }

    private interface Acao {
        void executar() throws Exception;
    }

    private static void falha(Acao acao, String nome) throws Exception {
        try {
            acao.executar();
        } catch (IllegalArgumentException e) {
            System.out.println("ok - " + nome);
            return;
        }
        throw new AssertionError("devia falhar: " + nome);
    }

    private static void verificar(boolean condicao, String nome) {
        if (!condicao) {
            throw new AssertionError(nome);
        }
        System.out.println("ok - " + nome);
    }
}
