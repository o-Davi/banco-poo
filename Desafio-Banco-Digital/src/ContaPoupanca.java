class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, String agencia, String cliente) {
        super(numero, agencia, cliente);
    }

    public void renderJuros(double taxa) {
        if (taxa > 0) {
            saldo += saldo * taxa;
        }
    }
}