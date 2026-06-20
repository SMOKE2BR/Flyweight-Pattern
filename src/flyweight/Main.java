package flyweight;

public class Main {
    public static void main(String[] args) {
        Loja loja = new Loja();

        loja.adicionarProduto("Notebook", "Eletrônicos", "Produtos de tecnologia");
        loja.adicionarProduto("Smartphone", "Eletrônicos", "Produtos de tecnologia");
        loja.adicionarProduto("Camisa", "Vestuário", "Roupas e acessórios");
        loja.adicionarProduto("Calça", "Vestuário", "Roupas e acessórios");

        for (String produto : loja.obterProdutos()) {
            System.out.println(produto);
        }

        System.out.println("\nTotal de categorias criadas: " + CategoriaFactory.getTotalCategorias());
    }
}
