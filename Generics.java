import java.util.ArrayList;

public class Generics {

    public static void demonstrar() {
        System.out.println("--- DEMONSTRAÇÃO: GENERICS ---");

        ArrayList<Livro> livros = new ArrayList<>();
        livros.add(new Livro("Percy Jackson e o Ladrão de Raios", "Rick Riordan", 2005));
        livros.add(new Livro("A Droga da Obediência", "Pedro Bandeira", 1984));
        livros.add(new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 1997));
        livros.add(new Livro("Metamorfose", "Franz Kafka", 1915));
        livros.add(new Livro("O Quinze", "Rachel de Queiroz", 1930));

        System.out.println("Lista corrigida funcionando (ArrayList<Livro>):");
        for (Livro l : livros) {
            System.out.println(" - " + l);
        }
        System.out.println();

        // 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟
        // Demonstração da classe genérica Biblioteca<T>
        // 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟
        System.out.println("--- Demonstração da classe genérica Biblioteca<T> ---");

        // Criando uma Biblioteca que armazena objetos do tipo Livro,
        Biblioteca<Livro> bibliotecaDeLivros = new Biblioteca<>();
        for (Livro l : livros) {
            bibliotecaDeLivros.adicionar(l);
        }
        bibliotecaDeLivros.listar();

        System.out.println();

        // A msm classe Biblioteca<T> funcionando com strings, provando que ela é
        // totalmente genérica/reutilizável.
        Biblioteca<String> bibliotecaDeAutores = new Biblioteca<>();
        bibliotecaDeAutores.adicionar("Machado de Assis");
        bibliotecaDeAutores.adicionar("J.R.R. Tolkien");
        bibliotecaDeAutores.listar();

        System.out.println();
    }
}

class Biblioteca<T> {

    // Lista interna que guarda os itens do tipo T definido na instanciação
    private ArrayList<T> itens = new ArrayList<>();

    // Adiciona um item genérico do tipo T à biblioteca.
    public void adicionar(T item) {
        itens.add(item);
    }

    // Imprime todos os itens armazenados na biblioteca, independentemente do tipo T
    // usado.
    public void listar() {
        System.out.println(
                "Itens na Biblioteca<" + (itens.isEmpty() ? "?" : itens.get(0).getClass().getSimpleName()) + ">:");
        for (T item : itens) {
            System.out.println(" - " + item);
        }
    }
}
