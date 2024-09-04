public class Trader extends pessoa {
    //private String  Nome;
    //private String idade;
    private String N_Conta;
    private String Senha;


    public Trader (String Nome, String N_conta, String senha){
        this.Nome = Nome;
        this.Idade = Idade;
        this.N_Conta = N_Conta;
        this.Senha = Senha;
    }

    @Override
    public String toString(){
    return Nome+ " "+ N_Conta + " "+ Senha;
    }

    public int getN_Conta(){return Integer.parseInt(N_Conta);}

    public String getSenha(){return Senha;}


}
