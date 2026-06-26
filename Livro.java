import java.time.LocalDate;
import java.time.Period;

public record Livro(String titulo, String autor, int ano) {

    public long anosDesdePublicacao() {
        LocalDate dataPublicacao = LocalDate.of(this.ano, 1, 1);
        LocalDate hoje = LocalDate.now();
        return Period.between(dataPublicacao, hoje).getYears();
    }

    public static void demonstrar() {
        System.out.println("🌟 DEMONSTRAÇÃO: RECORD Livro 🌟");

        // Criando dois objetos do tipo Livro (record)
        Livro livro1 = new Livro("Percy Jackson", "Rick Riordan", 2005);
        Livro livro2 = new Livro("Harry Potter e a Pedra Filosofal", "J.K. Rowling", 1997);

        System.out.println("Livro 1: " + livro1);
        System.out.println("Livro 2: " + livro2);

        System.out.println("Título do livro 1: " + livro1.titulo());
        System.out.println("Autor do livro 2: " + livro2.autor());

        // Demonstrando equals() automático: compara pelos VALORES dos atributos
        Livro livro1Copia = new Livro("Percy Jackson", "Rick Riordan", 2005);
        System.out.println("Livro1 é igual ao livro1Copia? " + livro1.equals(livro1Copia));
        System.out.println("O livro " + livro1.titulo() + " foi publicado há " + livro1.anosDesdePublicacao() + " anos.");
        System.out.println();
    }
}
