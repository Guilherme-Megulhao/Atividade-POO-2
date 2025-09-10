public class App {
    public static void main(String[] args) throws Exception {

        Pessoa pessoa1 = new Pessoa("Guilherme", 18);
        Pessoa pessoa2 = new Pessoa("Caliel", 19);

        System.out.println("Pessoa 1: Nome = " + pessoa1.nome + ", Idade = " + pessoa1.idade);
        System.out.println("Pessoa 2: Nome = " + pessoa2.nome + ", Idade = " + pessoa2.idade);
    }
}
