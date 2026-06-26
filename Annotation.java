public class Annotation {

    static class ItemAcervo {

        protected String nome;

        public ItemAcervo(String nome) {
            this.nome = nome;
        }

        // Método que poderá ser sobrescrito pelas subclasses
        public String descricao() {
            return "Item genérico de acervo: " + nome;
        }
    }

    static class ItemLivro extends ItemAcervo {

        private String autor;

        public ItemLivro(String nome, String autor) {
            super(nome); // chama o construtor da classe-mãe
            this.autor = autor;
        }


        @Override
        public String descricao() {
            return "Livro: " + nome + " (autor: " + autor + ")";
        }

        @Override
        public String toString() {
            return descricao();
        }
    }

    public static void demonstrar() {
        System.out.println("--- DEMONSTRAÇÃO: ANNOTATION @Override ---");

        ItemAcervo itemGenerico = new ItemAcervo("Revista sei la");
        ItemLivro itemLivro = new ItemLivro("Livro n sei", "Autor anônimo");

        System.out.println(itemGenerico.descricao());
        System.out.println(itemLivro.descricao()); // usa a versão SOBRESCRITA
        System.out.println("Imprimindo direto o objeto (chama toString() sobrescrito): " + itemLivro);

    }
}
