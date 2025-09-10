public class App {
    public static void main(String[] args) throws Exception {

        Biblioteca biblioteca = new Biblioteca(5);

        Livro livro1 = new Livro("Dom Casmurro", "Machado de Assis");
        Livro livro2 = new Livro("1984", "George Orwell");
        Livro livro3 = new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry");

        biblioteca.adicionarLivro(livro1);
        biblioteca.adicionarLivro(livro2);
        biblioteca.adicionarLivro(livro3);

        biblioteca.mostrarLivros();

        biblioteca.emprestarLivro("1984");

        biblioteca.devolverLivro("1984");

        biblioteca.mostrarLivros();
    }
}
