import java.util.ArrayList;
import java.util.Iterator;

public class IteratorCodigo {

    public static void demonstrar() {
        System.out.println("--- DEMONSTRAÇÃO: ITERATOR ---");

        // Criamos uma nova lista de livros para esta demonstração
        ArrayList<Livro> livros = new ArrayList<>();
        livros.add(new Livro("Percy Jackson e o Ladrão de Raios", "Rick Riordan", 2005));
        livros.add(new Livro("A Droga da Obediência", "Pedro Bandeira", 1984));
        livros.add(new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 1997));
        livros.add(new Livro("Metamorfose", "Franz Kafka", 1915));
        livros.add(new Livro("O Quinze", "Rachel de Queiroz", 1930));

        System.out.println("Lista ANTES da remoção:");
        for (Livro l : livros) {
            System.out.println(" - " + l);
        }

        // Obtendo um Iterator a partir da ArrayList
        Iterator<Livro> it = livros.iterator();

        // Percorrendo a coleção manualmente com o Iterator
        while (it.hasNext()) {
            Livro livroAtual = it.next(); // avança e retorna o elemento atual

            // Critério de remoção: livros publicados ANTES de 2015
            if (livroAtual.ano() < 2015) {
                System.out.println("Removendo (publicado antes de 2015): " + livroAtual);
                it.remove(); // remoção segura através do próprio Iterator
            }
        }

        System.out.println();
        System.out.println("Lista DEPOIS da remoção (apenas livros de 2015 em diante):");
        for (Livro l : livros) {
            System.out.println(" - " + l);
        }

        System.out.println();
    }
}
