import java.util.Scanner;

public class Excecao {

    public static void demonstrar() {
        System.out.println("--- DEMONSTRAÇÃO: TRATAMENTO DE EXCEÇÕES ---");

        final Scanner teclado = new Scanner(System.in);
        int ano = 0;
        boolean entradaValida = false;

        do {
            System.out.print("Digite o ano de publicação do livro: ");

            if (!teclado.hasNextLine()) {
                System.out.println("(Nenhuma entrada disponível no console — encerrando esta demonstração.)");
                break;
            }

            String entrada = teclado.nextLine();

            try {
                // Tentativa de converter o texto digitado para número inteiro.
                // Se o texto não for um número válido, uma exceção é lançada aqui.
                ano = Integer.parseInt(entrada);
                entradaValida = true; // só chega aqui se n houve exceção

            } catch (NumberFormatException e) {
                // Bloco executado só se a conversão falhar.
                System.out.println("Entrada inválida! Por favor, digite apenas números (ex: 2020).");
                System.out.println("Detalhe técnico da exceção: " + e.getMessage());
            }

        } while (!entradaValida);

        if (entradaValida) {
            System.out.println("Ano registrado com sucesso: " + ano);
        }
        System.out.println();
    }
}
