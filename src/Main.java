import javax.swing.*;

public class Main {

    public static void main(String[] args) {
        Trader trader = new Trader("Belarmino ", "123456", "Rafaeate");
        System.out.println(trader);


        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                LoginMenu LoginMenu = new LoginMenu();
                LoginMenu.setVisible(true);
            }
        });



    /**
     * 1 para invocar um dos paineis: SwingUtilities.inVokeLater(new Runnable)
     * acemelha-se ao +++.addActionListiner(new ActionListiner), que E para as acoes dos botoes
     *
     * 1.1 para chamar temos de chamar o menu que queremos: ex: LoginMenu LoginMenu = new LoginMenu();
     * 1.2 Tornalo visivel: LoginMenu.setVisible(true);
     *
     */
}

