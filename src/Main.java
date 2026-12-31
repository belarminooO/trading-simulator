import javax.swing.*;
import java.io.File;

public class Main {
    public static void main(String[] args) {
        TraderXml traders = new TraderXml(new File("traders.xml"));

        SwingUtilities.invokeLater(() -> new LoginMenu(traders).setVisible(true));
    }
}
