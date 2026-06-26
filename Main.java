/**
 * ============================================================
 *  MAIN — Sistema de Biblioteca (Trabalho do Bimestre)
 * ============================================================
 *
 * Esta classe é o PONTO DE ENTRADA do programa (contém o método main).
 * Ela apenas CHAMA, em ordem, cada uma das demonstrações desenvolvidas
 * para atender aos itens solicitados no enunciado do trabalho:
 *
 *   1) Enum               -> StatusLivro.java
 *   2) Record             -> Livro.java
 *   3) Wrapper/Autoboxing  -> WrapperDemo.java
 *   4) Collections        -> CollectionsDemo.java
 *   5) Iterator           -> IteratorDemo.java
 *   6) Generics           -> GenericsDemo.java (inclui a classe Biblioteca<T>)
 *   7) Exceções           -> ExcecaoDemo.java (interativo: pede o ano)
 *   8) Datas (LocalDate)  -> DataDemo.java
 *   9) Annotations        -> AnnotationDemo.java
 *
 * Cada classe tem seus próprios comentários detalhados explicando
 * os conceitos. Esta classe Main apenas organiza a EXECUÇÃO de tudo,
 * na mesma ordem em que os tópicos aparecem no enunciado.
 */
public class Main {

    public static void main(String[] args) {

        System.out.println("🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟");
        System.out.println("🌟 ----- 🌟 SISTEMA DE BIBLIOTECA — TRABALHO 2° BIMESTRE 🌟 ----- 🌟");
        System.out.println("🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟 --- 🌟");
        System.out.println();

        // 1) ENUM
        //StatusLivro.demonstrar();

        // 2) RECORD
        //Livro.demonstrar();

        // 3) WRAPPER E AUTOBOXING/UNBOXING
        //Wrapper.demonstrar();

        // 4) COLLECTIONS (ArrayList<Livro>)
        //Collections.demonstrar();

        // 5) ITERATOR (Remoção de livros antes de 2015)
        //IteratorCodigo.demonstrar();

        // 6) GENERICS (Classe Biblioteca<T>)
        //Generics.demonstrar();

        // 7) TRATAMENTO DE EXCEÇÕES (pede o ano ao usuário via teclado)
        //Excecao.demonstrar();

        // 8) DATAS (LocalDate)
        ///Datas.demonstrar();

        // 9) ANNOTATIONS (@Override)
        Annotation.demonstrar();

    }
}
