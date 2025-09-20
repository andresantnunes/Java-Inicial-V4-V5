import java.math.BigDecimal;
import java.util.Scanner;

public class MainAula2 {

    public static void main(String[] args) {
        // printf -> texto formatado, contém comando
        // "texto, %s, %f, %n", "string do s", 100.0
        // %f - decimal, exibe no minimo 6 casas decimais
        // %.2f - decimal com limite de exibição de 2 casas decimais
        // %n - indica uma quebra de linha
        System.out.printf("Seu numero decimal: %.3f%n", 10.0324);
        System.out.printf("Seu numero decimal: %f%n", 10.0324);
        System.out.format("texto, %s, %f%n", "string do s", 100.0);

        String stringFormatada = String.format("texto, %s, %f%n", "string do s", 100.0);

        System.out.println(stringFormatada);

        // Referencia a dados na memória que tem a estrutura de Scanner
        // Alem de dados nos temos funções que podemos executar atraver do captor
        // Tipos são as definições de variáveis
        Scanner captor = new Scanner(System.in);

//        String texto = captor.next(); // so captura o primeiro texto antes de qualquer espaco
//        System.out.println(texto);

        System.out.print("Digite seu texto: ");
        String textoCompletoString = captor.nextLine(); // captura o texto completo que for digitado
        System.out.println("Texto digitado: " + textoCompletoString);



    }
}
