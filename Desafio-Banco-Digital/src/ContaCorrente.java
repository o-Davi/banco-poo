class ContaCorrente extends Conta {
    private double taxaSaque = 1.50;

    public ContaCorrente(int numero, String agencia, String cliente) {
        super(numero, agencia, cliente);
    }

    @Override
    public boolean sacar(double valor) {
        double valorComTaxa = valor + taxaSaque;
        return super.sacar(valorComTaxa);
    }
}