public class Biblioteca {
    
    private Livro[] livros;
    private int contador;

    public Biblioteca(int capacidade) {
        livros = new Livro[capacidade];
        contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < livros.length) {
            livros[contador] = livro;
            contador++;
            System.out.println("Livro \"" + livro.getTitulo() + "\" adicionado à biblioteca.");
        } else {
            System.out.println("Não há espaço para adicionar mais livros.");
        }
    }

    public void emprestarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].emprestar();
                return;
            }
        }
        System.out.println("Livro \"" + titulo + "\" não encontrado.");
    }

    public void devolverLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (livros[i].getTitulo().equalsIgnoreCase(titulo)) {
                livros[i].devolver();
                return;
            }
        }
        System.out.println("Livro \"" + titulo + "\" não encontrado.");
    }

    // Mostrar todos os livros
    public void mostrarLivros() {
        System.out.println("\nLista de Livros:");
        for (int i = 0; i < contador; i++) {
            livros[i].mostrarInfo();
        }
        System.out.println();
    }
}
