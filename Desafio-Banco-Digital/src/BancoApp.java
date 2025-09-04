public class BancoApp {
    public static void main(String[] args) {

        //Alguns comandos para testar a aplicação e seus métodos
        Conta cc = new ContaCorrente(123, "0001", "João");
        Conta cp = new ContaPoupanca(456, "0001", "Maria");

        cc.depositar(1000);
        cp.depositar(500);

        cc.transferir(200, cp);

        ((ContaPoupanca) cp).renderJuros(0.05);

        System.out.println("Saldo CC (João): " + cc.getSaldo());
        System.out.println("Saldo CP (Maria): " + cp.getSaldo());
    }
}