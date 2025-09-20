import java.util.Scanner;

public class RespostaExercicioAula {

    public static void main(String[] args) {
        System.out.println(
                // text block, bloco de texto, /s é o enter
                // É um string em multiplas linhas
                // tem anotações proprias
                // muito incomum
                """ 
                Selecione uma das opções a seguir
                1 - Inicio
                2 - Usuario
                3 - Pedido
                4 - Suporte
                0 - Sair do sistema
                """
        );

        // scanner de entrada/input de usuario
        Scanner scanner = new Scanner(System.in);
        int valorSelecionado;

        do {
            System.out.print("Selecione uma opção: ");
            valorSelecionado = scanner.nextInt();

            // switch enhenced/"melhorado"
            // ele seleciona um valor para retornar com base em um switch
            String tela = switch (valorSelecionado){
                case 1 -> "Inicio";
                case 2 -> "Usuario";
                case 3 -> "Pedido";
                case 4 -> "Suporte";
                case 0 -> "Saida";
                default -> "";
            };

            if (tela.isEmpty()) {
                System.out.println("Opção inválida");
                continue; // interrompe e continua o loop do inicio
            }

            if (tela.equals("Saida")) {
                break; // interrompe e para o loop por completo
            }

            System.out.printf("Tela selecionada %s%n", tela);

        }while (valorSelecionado != 0);
            // condição que deve ser true para manter o código rodando
    }
}
