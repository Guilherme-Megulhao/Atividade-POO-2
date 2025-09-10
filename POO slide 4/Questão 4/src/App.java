public class App {
    public static void main(String[] args) throws Exception {

         Produto produto1 = new Produto("Notebook", 3500.00);

        System.out.println("Produto 1: " + produto1.getNome() + " - R$" + produto1.getPreco());

        produto1.setPreco(-1000.00);

        System.out.println("Produto 1 (após tentativa de preço inválido): R$" + produto1.getPreco());

        Produto produto2 = new Produto("Smartphone", -500.00);

        System.out.println("Produto 2: " + produto2.getNome() + " - R$" + produto2.getPreco());

        produto2.setPreco(1200.00);
        
        System.out.println("Produto 2 (preço corrigido): " + produto2.getNome() + " - R$" + produto2.getPreco());
    }
}
