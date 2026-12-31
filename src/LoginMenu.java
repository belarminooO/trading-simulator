import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginMenu extends JFrame {
    /**
     * 1.varriaveis do painel
     *
     * 2.construtor
     * 3.sets da janela
     * 3.1 layout da mesma
     * 4.criacao de rotulos
     * 5.campos de insercao de texto
     * 6.adicao dos campos a janela
     * 7.criacao de botoes
     * 8.adicao dos botoes
     *
     * 9.acoes para cada botao(Fora do construtor)
     */

    private JTextField N_contaField;
    private JPasswordField SenhaField;
    public LoginMenu(TraderXml traders){
        setTitle("Login Menu");
        setSize(520, 260);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 16));
        panel.setLayout(new GridLayout(3,2));

        JLabel N_ContaLabel = new JLabel ("Insira o Numero de Conta");
        JLabel SenhaLabel = new JLabel ("Insira a sua senha");

        N_contaField = new JTextField();
        SenhaField = new JPasswordField();

        panel.add(N_ContaLabel);
        panel.add(N_contaField);
        panel.add(SenhaLabel);
        panel.add(SenhaField);

        JButton RegistrarButton = new JButton("Registrar");
        JButton AvancarButton = new JButton("Avancar");
        AvancarButton.setBackground(Color.green);

        panel.add(RegistrarButton);
        panel.add(AvancarButton);

        add(panel);

        /**
         * Resumo:
         *  1 declaracao dos varriaveis dos JFields : private JTextField _____ ;
         *  2 Definicoes da janela: setTittle, Size, Location, DefaultCloserOperation
         *  3 Criacao do panel em si: JPanel panel = new Jpanel();..
         *  4 set do Layout : Panel.setLayout(new GridLayout ()).....
         *  5 Criacao dos Labels : JLabel ...Label =  new JLabel ("nome")...
         *  6 Criacao dos Fields : _____ = new JText/PasswordField
         *  7 Adicao dos Labels e Fields ao Pnael : Panel.add(...Label) e Panel.add(...Field)
         *  8 Ciracao dos Botoes: JButton ++++ = new JButton("nome");
         *  9 Adicao dos Botoes ao painel: panel.add(++++);
         *  10 adicao do panel a tela : add(panel),    setVisible(True);
         *  11 ACoes para os Botoes: ++++.addActionListener()
         */

        AvancarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String N_Conta = N_contaField.getText();
                String Senha = new String(SenhaField.getPassword());

                if (!LoginValido(N_Conta, Senha)) {
                    JOptionPane.showMessageDialog(LoginMenu.this, "Um dos campos encontra-se vazio.");
                    return;
                }

                try {
                    Trader trader = traders.login(N_Conta, Senha);

                    if (trader == null) {
                        JOptionPane.showMessageDialog(LoginMenu.this, "Conta ou senha erradas.");
                        SenhaField.setText("");
                        return;
                    }
                    dispose();
                    new DataTrader(trader, traders).setVisible(true);
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(LoginMenu.this, "Erro ao ler as contas.");
                }
            }
        });

        RegistrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
                new SignInMenu(traders).setVisible(true);
            }


        });
    }

    public boolean LoginValido(String N_Conta, String Senha) {
        if(N_Conta.isEmpty() || Senha.isEmpty()){return false;}
        return true;
    }



}
