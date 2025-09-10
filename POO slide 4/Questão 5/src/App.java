public class App {
    public static void main(String[] args) throws Exception {

        Endereco endereco1 = new Endereco("Diogo Moia", 777);
        Endereco endereco2 = new Endereco("Guanabara", 456);

        Pessoa pessoa1 = new Pessoa("Gui", 18, endereco1);
        Pessoa pessoa2 = new Pessoa("Heloísa", 20, endereco2);

        pessoa1.mostrarDados();
        pessoa2.mostrarDados();
    }
}
