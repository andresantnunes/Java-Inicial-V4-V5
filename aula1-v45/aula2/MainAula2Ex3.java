import java.util.Scanner;

public class MainAula2Ex3 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um texto: ");
        String texto = scanner.nextLine();
        if (texto.equals("Oi")) { // validação de uma condição, ele espera true ou false
            // true executa o código
            // false passa para a proxima validação
            System.out.println("A terra diz oi");

        } else if (texto.equals("Ola")) { // se o if não funcionou, realize essa validação
            System.out.println("A terra diz ola");

        } else if (texto.equals("Tripulacao")) {
            System.out.println("Parte do navio e tripulação");

        } else {
            // executa uma vez que o if e os else-ifs não foram true
            System.out.println("Apresentação de dados");
        }


        if (texto.equals("Oi")) { // validação de uma condição, ele espera true ou false
            // true executa o código
            // false passa para a proxima validação
            System.out.println("A terra diz oi");
        }
        if (texto.equals("Ola") || texto.equals("Outro")) { // se o if não funcionou, realize essa validação
            System.out.println("A terra diz ola");
        }
        if (texto.equals("Tripulacao")) {
            System.out.println("Parte do navio e tripulação");
        }

    }
}
