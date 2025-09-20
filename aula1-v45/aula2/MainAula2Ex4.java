import java.util.Scanner;

public class MainAula2Ex4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = scanner.nextInt();
        if (numero == 10) { // apenas o numero 10
            System.out.println("Dez");
        }
        else if (numero > 10 && numero < 50) { // essa condição intercala com a condição seguinte
            System.out.println("De 11 a 49"); // 11 ao 49, ele bloquei a próxima execução por causa do else if
        }
        else if (numero > 40 && numero < 80) { // só executa se a condição acima for false, ou for não verdadeira
            System.out.println("De 41/50 a 79"); // 41 ao 79
        }
        else { // 9 para baixo e 80 em diante
            System.out.println("Ultima opção, numero: " + numero );
        }
    }
}
