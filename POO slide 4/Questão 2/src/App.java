public class App {
    public static void main(String[] args) throws Exception {
        Carro carro1 = new Carro("Fusca", 1952);

        System.out.println("Carro:");
        System.out.println("Marca: " + carro1.getMarca());
        System.out.println("Ano: " + carro1.getAno());
    }
}
