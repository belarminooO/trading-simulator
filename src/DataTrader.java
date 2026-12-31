import javax.swing.*;
import java.awt.*;
import java.util.Locale;
import java.util.Random;

public class DataTrader extends JFrame {
    private final Trader trader;
    private final TraderXml traders;
    private final Mercado mercado = new Mercado(100, new Random());
    private final JLabel PrecoLabel = new JLabel();
    private final JLabel ContaLabel = new JLabel();
    private final JLabel MensagemLabel = new JLabel("Mercado simulado com dinheiro virtual");
    private final JSpinner QuantidadeField = new JSpinner(new SpinnerNumberModel(1, 1, 10000, 1));

    public DataTrader(Trader trader, TraderXml traders) {
        this.trader = trader;
        this.traders = traders;

        setTitle("DataTrade - " + trader.getNome());
        setSize(1000, 640);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        PrecoLabel.setFont(new Font("Arial", Font.BOLD, 28));
        ContaLabel.setFont(new Font("Arial", Font.PLAIN, 16));

        JPanel topo = new JPanel(new BorderLayout());
        topo.setBorder(BorderFactory.createEmptyBorder(14, 20, 14, 20));
        topo.add(PrecoLabel, BorderLayout.WEST);
        topo.add(ContaLabel, BorderLayout.EAST);

        JButton ComprarButton = new JButton("Comprar");
        JButton VenderButton = new JButton("Vender");
        ComprarButton.addActionListener(e -> negociar(true));
        VenderButton.addActionListener(e -> negociar(false));

        JPanel fundo = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 14));
        fundo.add(new JLabel("Quantidade"));
        fundo.add(QuantidadeField);
        fundo.add(ComprarButton);
        fundo.add(VenderButton);
        fundo.add(MensagemLabel);

        add(topo, BorderLayout.NORTH);
        add(new GraficoPanel(mercado), BorderLayout.CENTER);
        add(fundo, BorderLayout.SOUTH);
        atualizar();

        // Um preco novo a cada segundo
        new Timer(1000, e -> {
            mercado.avancar();
            atualizar();
        }).start();
    }

    private void negociar(boolean compra) {
        int quantidade = (int) QuantidadeField.getValue();
        double preco = mercado.getPreco();

        try {
            if (compra) {
                trader.getConta().comprar(quantidade, preco);
            } else {
                trader.getConta().vender(quantidade, preco);
            }
            traders.guardarConta(trader);
            MensagemLabel.setText(String.format(Locale.US, "%s %d a %.2f", compra ? "Comprou" : "Vendeu", quantidade, preco));
        } catch (IllegalArgumentException e) {
            MensagemLabel.setText(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
            MensagemLabel.setText("Erro ao guardar a conta.");
        }
        atualizar();
    }

    private void atualizar() {
        conta Conta = trader.getConta();
        PrecoLabel.setText(String.format(Locale.US, "$%.2f", mercado.getPreco()));
        ContaLabel.setText(String.format(Locale.US, "Saldo $%.2f   |   Acoes %d   |   Total $%.2f",
                Conta.getSaldo(), Conta.getAcoes(), Conta.getValorTotal(mercado.getPreco())));
        repaint();
    }
}
