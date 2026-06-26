# Respostas da Revisão
**Aluna:** Laura Radünz Pedro

---

## Wrapper e Autoboxing
**Considere `Integer paginas = 320;` e `int x = paginas`. Explique o que acontece na atribuição:**

**a) O que aconteceu na atribuição `Integer paginas = 320;`?**
* O valor 320 é um literal do tipo primitivo int, mas a variável "paginas" foi declarada como Integer, que é uma classe Wrapper (um objeto que "embrulha" um valor primitivo).
* Como os tipos são diferentes, o Java realiza automaticamente o **AUTOBOXING**: ele converte o valor primitivo 320 em um objeto Integer equivalente.
* Por trás dos panos, o compilador transforma essa linha em algo equivalente a: `Integer paginas = Integer.valueOf(320);`.

**b) O que acontece em `int x = paginas;`?**
* Aqui ocorre o processo inverso, chamado **UNBOXING**: a variável "paginas" é um objeto Integer, e seu valor está sendo atribuído à variável "x", que é do tipo primitivo int.
* O Java extrai automaticamente o valor primitivo de dentro do objeto Integer. 
* Isso é equivalente a: `int x = paginas.intValue();`.

---

## Collections
**Por que utilizar ArrayList em vez de um vetor (array)?**

* **Tamanho dinâmico**: um vetor tem tamanho fixo, definido na criação. Para adicionar itens além do limite seria necessário criar um vetor novo maior e copiar todo o conteúdo manualmente. A ArrayList cresce e encolhe automaticamente quando chamamos `add()` e `remove()`.
* **Métodos prontos**: ArrayList já oferece `add()`, `remove()`, `contains()`, `indexOf()`, `isEmpty()`, `size()`, entre outros. Em um vetor comum, essa lógica precisaria ser implementada manualmente.
* **Integração com a API de Collections**: a ArrayList se integra facilmente com Iterator, Streams, `Collections.sort()`, `Collections.reverse()`, etc., recursos muito mais verbosos de implementar com vetores tradicionais.
* **Remoção segura durante a iteração**: usando Iterator, é possível remover elementos de uma ArrayList enquanto ela é percorrida, sem o risco de erros que ocorreriam ao tentar fazer o mesmo manualmente em um vetor.
* **Observação de desempenho**: Em contrapartida, um vetor primitivo tem um desempenho/uso de memória ligeiramente menor, mas essa diferença é irrelevante para a grande maioria das aplicações, como um sistema de biblioteca.

---

## Generics
**Explique por que `ArrayList<int>` não compila:**

* Generics em Java funcionam através de um mecanismo chamado "**type erasure**" (eliminação de tipos): em tempo de execução, o compilador troca o parâmetro genérico `<T>` por `Object` e insere automaticamente as conversões (casts) necessárias.
* Para que isso funcione, o parâmetro de tipo de um Generic precisa ser obrigatoriamente uma classe/objeto, e não um tipo primitivo.
* Tipos primitivos como int, double, char e boolean não são objetos — eles não possuem metadados de classe e não podem ser tratados como `Object`.
* Por isso, `ArrayList<int>` gera erro de compilação. O correto seria utilizar o seu respectivo Wrapper: `ArrayList<Integer>`.

---

## Annotations — @Override
**Explique por que a annotation @Override é útil:**

A annotation `@Override` é colocada sobre um método para indicar explicitamente que ele está sobrescrevendo (substituindo) um método já existente em uma superclasse ou implementando um método de uma interface. Ela é útil por dois motivos principais:

1. **Detecção de erros**: permite a detecção de erros em tempo de compilação — se o nome do método estiver digitado errado ou com parâmetros diferentes dos da superclasse, o compilador gera um erro imediatamente, em vez de deixar passar um bug silencioso em que um método novo seria criado por acidente, ao invés de sobrescrever o existente.
2. **Legibilidade**: melhora a legibilidade do código, deixando claro para quem lê que aquele método tem origem em uma classe-mãe ou interface, facilitando o entendimento da hierarquia de classes.

## 📁 Estrutura dos arquivos

| Arquivo                 | Conteúdo                                                              |
|-------------------------|-----------------------------------------------------------------------|
| `StatusLivro.java`      | Enum `StatusLivro` (DISPONIVEL, EMPRESTADO, MANUTENCAO)               |
| `Livro.java`            | Record `Livro` (titulo, autor, ano)                                   |
| `Wrapper.java`          | Wrapper, Autoboxing e Unboxing                                        |
| `Collectionso.java`     | ArrayList\<Livro\>                                                    |
| `IteratorCodigo.java`   | Iterator removendo livros publicados antes de 2015                    |
| `Generics.java`         | Classe genérica `Biblioteca<T>` e correção do array                   |
| `Excecao.java`          | Tratamento de exceção ao ler o ano digitado pelo usuário              |
| `Datas.java`            | LocalDate: data atual e cálculo de anos desde a publicação            |
| `Annotation.java`       | Uso de `@Override`                                                    |
| `Main.java`             | Classe principal                                                      |