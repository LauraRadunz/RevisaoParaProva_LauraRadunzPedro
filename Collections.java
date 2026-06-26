import java.util.ArrayList;

public class Collections {

   public static void demonstrar() {
      System.out.println("=== DEMONSTRAÇÃO: COLLECTIONS - ArrayList<Livro> ===");

      // Criando a ArrayList que vai guardar objetos do tipo Livro
      ArrayList<Livro> livros = new ArrayList<>();

      // Adicionando 5 livros à coleção (método add())
      livros.add(new Livro("Percy Jackson e o Ladrão de Raios", "Rick Riordan", 2005));
      livros.add(new Livro("A Droga da Obediência", "Pedro Bandeira", 1984));
      livros.add(new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 1997));
      livros.add(new Livro("Metamorfose", "Franz Kafka", 1915));
      livros.add(new Livro("O Quinze", "Rachel de Queiroz", 1930));

      System.out.println("Lista de livros cadastrados (" + livros.size() + " livros):");

      for (Livro l : livros) {
         System.out.println(" - " + l);
      }

   }
}
