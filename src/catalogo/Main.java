package catalogo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Notebook", 3500.00));
        produtos.add(new Produto("Mouse", 80.00));
        produtos.add(new Produto("Teclado", 150.00));
        produtos.add(new Produto("Monitor", 900.00));
        produtos.add(new Produto("Caderno", 25.00));
        produtos.add(new Produto("Headset", 250.00));

        List<Produto> produtosMaiorQue100 = produtos.stream()
                .filter(produto -> produto.getPreco() > 100)
                .collect(Collectors.toList());

        System.out.println("Produtos com preço maior que 100:");
        produtosMaiorQue100.forEach(System.out::println);

        System.out.println("\n---------------------------\n");

        List<Produto> produtosOrdenados = produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());

        System.out.println("Produtos ordenados por nome:");
        produtosOrdenados.forEach(System.out::println);

        System.out.println("\n---------------------------\n");

        buscarProdutoPorNome(produtos, "Monitor");
        buscarProdutoPorNome(produtos, "Impressora");
    }

    public static void buscarProdutoPorNome(List<Produto> produtos, String nomeBuscado) {
        Optional<Produto> produtoOptional = produtos.stream()
                .filter(produto -> produto.getNome().equalsIgnoreCase(nomeBuscado))
                .findFirst();

        produtoOptional.ifPresentOrElse(
                produto -> System.out.println("Produto encontrado: " + produto.getNome() + " - R$ " + produto.getPreco()),
                () -> System.out.println("Produto não encontrado.")
        );
    }
}