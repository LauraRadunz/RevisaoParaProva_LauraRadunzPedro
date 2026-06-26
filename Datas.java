import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;

public class Datas {

    public static void demonstrar() {
        System.out.println("--- DEMONSTRAÇÃO: LocalDate ---");

        LocalDate hoje = LocalDate.now();

        DateTimeFormatter formatoBrasileiro = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Data atual do sistema: " + hoje.format(formatoBrasileiro));
        System.out.println("Data atual: " + hoje);
        System.out.println();

        Livro livro = new Livro("Percy Jackson", "Rick Riordan", 2005);
        System.out.println("Livro escolhido para o cálculo: " + livro);

        LocalDate dataPublicacao = LocalDate.of(livro.ano(), 1, 1);

        Period periodo = Period.between(dataPublicacao, hoje);

        System.out.println("Data de publicação considerada: " + dataPublicacao.format(formatoBrasileiro));
        System.out.println("Tempo desde a publicação: "
                + periodo.getYears() + " ano(s), "
                + periodo.getMonths() + " mes(es) e "
                + periodo.getDays() + " dia(s).");

        System.out.println("Usando o método livro.anosDesdePublicacao() q eu ja tinha feito antes: "
                + livro.anosDesdePublicacao() + " anos completos.");

        System.out.println();
    }
}
