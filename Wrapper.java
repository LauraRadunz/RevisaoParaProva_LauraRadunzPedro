public class Wrapper {

    public static void demonstrar() {
        System.out.println("=== DEMONSTRAÇÃO: WRAPPER e AUTOBOXING/UNBOXING ===");

        Integer paginas = 320; // Autoboxing aqui (int -> Integer)
        System.out.println("a) Integer paginas = 320;");
        System.out.println("Autoboxing automático: o valor primitivo 320 foi convertido para um objeto Integer (Integer.valueOf(320)).");
        System.out.println("paginas = " + paginas + " | Tipo do objeto: " + paginas.getClass().getSimpleName());
        System.out.println();

        int x = paginas; // Unboxing aqui (Integer -> int)
        System.out.println("b) int x = paginas;");
        System.out.println("Unboxing automático: o valor guardado dentro do objeto Integer foi extraído (paginas.intValue()) e atribuído à variável primitiva x.");
        System.out.println("x = " + x);
        System.out.println();

    }
}
