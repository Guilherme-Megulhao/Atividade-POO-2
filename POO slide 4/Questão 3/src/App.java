public class App {
    public static void main(String[] args) throws Exception {
        
        ContaBancaria conta = new ContaBancaria(77777, 1000.0);

        System.out.println("Saldo inicial: R$ " + conta.getSaldo());

        conta.depositar(500.0);
        System.out.println("Após depósito: R$ " + conta.getSaldo());

        conta.sacar(200.0);
        System.out.println("Após saque: R$ " + conta.getSaldo());

        conta.sacar(2000.0);
        System.out.println("Saldo final: R$ " + conta.getSaldo());
    }
}
