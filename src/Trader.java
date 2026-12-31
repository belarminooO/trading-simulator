public class Trader extends pessoa {
    private final String N_Conta;
    private final conta Conta;

    public Trader(String Nome, String N_Conta, conta Conta) {
        super(Nome);
        this.N_Conta = N_Conta;
        this.Conta = Conta;
    }

    // A senha nao faz parte do trader, so existe cifrada no XML
    @Override
    public String toString() {
        return getNome() + " " + N_Conta;
    }

    public String getN_Conta() {
        return N_Conta;
    }

    public conta getConta() {
        return Conta;
    }
}
