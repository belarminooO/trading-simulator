import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SignInMenu extends JFrame {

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

    private JTextField NomeField;
    private JTextField N_ContaField;
    private JPasswordField SenhaField;
    private JPasswordField Senha2Field;

    public SignInMenu(){
        setTitle("Crie a Sua Conta");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 200);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(5,2));

        JLabel NomeLabel = new JLabel("Nome");
        JLabel N_ContaLabel = new JLabel("Numero da conta");
        JLabel SenhaLabel = new JLabel ("Senha");
        JLabel Senha2Label = new JLabel ("Confirme a sua Senha");

        NomeField = new JTextField();
        N_ContaField = new JTextField();
        SenhaField = new JPasswordField();
        Senha2Field = new JPasswordField();


        panel.add(NomeLabel);
        panel.add(NomeField);
        panel.add(N_ContaLabel);
        panel.add(N_ContaField);
        panel.add(SenhaLabel);
        panel.add(SenhaField);
        panel.add(Senha2Label);
        panel.add(Senha2Field);

        JButton CancelarButton = new JButton ("Cancelar");
        CancelarButton.setBackground(Color.red);
        JButton RegistrarButton = new JButton ("Registrar");

        panel.add(CancelarButton);
        panel.add(RegistrarButton);
        add(panel);
        setVisible(true);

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

        CancelarButton.addActionListener(new ActionListener(){
            @Override
            public void actionPerformed(ActionEvent e) {
                LoginMenu LoginMenu = new LoginMenu();
                LoginMenu.setVisible(true);

            }
        });


        RegistrarButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String Nome = NomeField.getText();
                String N_conta = N_ContaField.getText();
                String Senha = SenhaField.getText();
                String Senha2 = Senha2Field.getText();

                if (RegistroValido(Nome, N_conta, Senha, Senha2)){
                    JOptionPane.showMessageDialog(SignInMenu.this, "Registro efectuado com sucesso!");
                    Trader Trader = new Trader(Nome, N_conta, Senha);
                   SalvarUsuarioNoXml(Trader);
                   dispose();
                   AbrirNovoMenu();

}
//                else{
//                    JOptionPane.showMessageDialog(SignInMenu.this, "Algo correu mal, volte a tentar");
//                    NomeField.setText("");
//                    N_ContaField.setText("");
//                    SenhaField.setText("");
//                    Senha2Field.setText("");
//                }
            }
        });

    }


    public boolean RegistroValido(String Nome, String N_Conta, String Senha, String Senha2){

        if (Nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O Campo do Nome nao foi preenchido");
            return false;
        }
        if(!Senha.matches("^(?=.*[0-9])(?=.*[!@#$%^&*]).{8,}$")){
            Senha2Field.setText("");
            SenhaField.setText("");
            JOptionPane.showMessageDialog(this, "A senha deve ter no mínimo 8 caracteres, incluindo números e pelo menos um caractere especial.");
            return false;
        }

        if (!N_Conta.matches("\\d+")) {
            JOptionPane.showMessageDialog(this, "O número da conta deve conter apenas dígitos.");
            N_ContaField.setText("");
            return false;
        }
        if (!Senha.equals(Senha2)) {
            JOptionPane.showMessageDialog(this, "As senhas não correspondem.");
            Senha2Field.setText("");
            SenhaField.setText("");
            return false;
        }

        if (Nome.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O nome não pode estar vazio.");
            NomeField.setText("");
            return false;
        }

        return true;
    }

    public void SalvarUsuarioNoXml(Trader trader) {
    }

    public static void AbrirNovoMenu() {
        DataTrader DataTrader = new DataTrader();
        DataTrader.setVisible(true);
    }


}
