import java.util.Objects;
import java.util.Scanner;

import static java.lang.StringTemplate.STR;

public class MainAula3Condicioes2 {

    public static void main(String[] args) {
        int idade = 20;
        if( !(idade <= 0)){
            System.out.println("Idade valida");
        }
//
//        if (idade >= 18) {
//            System.out.println("Maior de Idade");
//            if (idade >= 60) {
//                System.out.println("Idoso");
//            }
//        }

//        int mesNumerico = 1;
//        String resultado;
//        switch (mesNumerico) {
//            case 1: // executa caso o mesNumerico seja igual a 1
//                resultado = "Janeiro";
//                System.out.println(resultado);
//                        // sem break, o próximo case também será executado até chegar em um break
//            case 2:
//                resultado = "Fevereiro";
//                System.out.println(resultado);
//                break; // para a execução do código do switch
//            case 3:
//                resultado = "Março";
//                break;
//            case 4, 5, 6: // executa caso o mesNumerico seja igual a 4, 5 ou 6
//                resultado = "Segundo trimestre";
//                break;
//            case 7,8,9,10,11,12:
//                resultado = "Segundo semestre";
//                break;
//            default: // executa se nenhum dos casos for executado
//                resultado = "Não foi possível identificar o mês";
//        }
//
//        System.out.println(resultado);

        int saldo1 = 20;
        int saldo2 = 1;
        // operador ternario é um if else encadeado em uma linha
        String maiorSaldo = saldo1 > saldo2 ? "saldo1" : "saldo2";
        System.out.println(maiorSaldo);

        Scanner scanner = new Scanner(System.in);
        String texto = "Sair";
        while(!texto.equalsIgnoreCase("sair")) { // executa um bloco de código até a validação ser false
            System.out.println("O texto é "+texto);
            System.out.print("Escreva um texto (Sair para encerrar): ");
            texto = scanner.nextLine();
        }

        String texto2 = "Texto inicial";
        do { // executa o bloco de código pelo menos uma vez, depois ele pode ou não repetir
            if(Objects.equals(texto2, "stop")){
                break;// para um loop nesse exato momento
            }
            if(Objects.equals(texto2, "jump")){
                continue;// para esse loop e continuar do próximo
            }

            System.out.println("O texto2 é "+texto2);
            System.out.print("Escreva um texto (Sair para encerrar): ");
            texto2 = scanner.nextLine();

        }while(!texto2.equalsIgnoreCase("Sair"));

        System.out.print("Escreva um numero: ");
        int contador = scanner.nextInt();
        //   indice com valor inicial, validação que executa o for, passo ou incremento ou decremento
//        for (int indice = 0; indice >= contador; indice += 2){
//            System.out.println(indice);
//        }
//
//        for (int indice = contador; indice >= 0; indice--){
//            System.out.println(indice);
//        }



        String bloco = """
                {
                    "chave":"valor",
                    "chave1":"valor1"
                }
                """;

        String bloco2 = STR."""
               String nova
               Json: 
               \{bloco}
               """;

        System.out.println(bloco2);
    }
}
