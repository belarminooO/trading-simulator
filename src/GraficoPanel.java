import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

/**
 * Grafico de linha com os ultimos precos
 */
public class GraficoPanel extends JPanel {
    private static final int MARGEM = 60;
    private final Mercado mercado;

    public GraficoPanel(Mercado mercado) {
        this.mercado = mercado;
        setBackground(new Color(18, 22, 34));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        List<Double> precos = mercado.getPrecos();
        double min = Collections.min(precos);
        double max = Math.max(Collections.max(precos), min + 0.01);
        int largura = getWidth() - 2 * MARGEM;
        int altura = getHeight() - 2 * MARGEM;

        // Linhas horizontais com o preco ao lado
        g2.setFont(new Font("Arial", Font.PLAIN, 13));
        for (int i = 0; i <= 4; i++) {
            int y = MARGEM + altura * i / 4;
            g2.setColor(new Color(44, 50, 70));
            g2.drawLine(MARGEM, y, MARGEM + largura, y);
            g2.setColor(new Color(160, 168, 190));
            g2.drawString(String.format(Locale.US, "%.2f", max - (max - min) * i / 4), 10, y + 5);
        }

        Path2D linha = new Path2D.Double();
        for (int i = 0; i < precos.size(); i++) {
            double x = MARGEM + (double) largura * i / (precos.size() - 1);
            double y = MARGEM + altura * (max - precos.get(i)) / (max - min);
            if (i == 0) {
                linha.moveTo(x, y);
            } else {
                linha.lineTo(x, y);
            }
        }

        boolean subiu = mercado.getPreco() >= precos.get(0);
        g2.setColor(subiu ? new Color(60, 200, 120) : new Color(235, 87, 87));
        g2.setStroke(new BasicStroke(2.5f));
        g2.draw(linha);
    }
}
