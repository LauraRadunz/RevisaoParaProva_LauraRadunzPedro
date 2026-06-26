public enum StatusLivro {
    DISPONIVEL,
    EMPRESTADO,
    MANUTENCAO;

    public static void demonstrar() {
        System.out.println("🌟 DEMONSTRAÇÃO: ENUM StatusLivro 🌟");

        // Declarando uma variável usando o enum StatusLivro
        StatusLivro statusDoLivro = StatusLivro.DISPONIVEL;

        System.out.println("Status atual do livro: " + statusDoLivro);

        // Alterando o estado da variável (simulando um empréstimo)
        statusDoLivro = StatusLivro.EMPRESTADO;
        System.out.println("Após o empréstimo, status: " + statusDoLivro);

        if (statusDoLivro == StatusLivro.EMPRESTADO) {
            System.out.println("O livro não está disponível para novo empréstimo.");
        }

        // Percorrendo todos os valores possíveis do enum com values()
        System.out.println("Todos os status possíveis:");
        for (StatusLivro s : StatusLivro.values()) {
            System.out.println(" - " + s);
        }

        System.out.println();
    }
}
