package flyweight;

import java.util.ArrayList;
import java.util.List;

public class Loja {
    private List<Produto> produtos = new ArrayList<>();

    public void adicionarProduto(String nomeProduto, String nomeCategoria, String descricaoCategoria) {
        Categoria categoria = CategoriaFactory.getCategoria(nomeCategoria, descricaoCategoria);
        Produto produto = new Produto(nomeProduto, categoria);
        produtos.add(produto);
    }

    public List<String> obterProdutos() {
        List<String> lista = new ArrayList<>();
        for (Produto produto : produtos) {
            lista.add(produto.obterProduto());
        }
        return lista;
    }
}
