import java.util.Objects;

public class MainAula3Condicioes {

    public static void main(String[] args) {
        String texto = "   ";
        if (texto.isBlank()){// Não podemos colocar apenas um objeto no if,
                    // ele precisa gerar um boolean
                    // isEmpty é o mais recomendado para validar um texto vazio
                    // isBlank valida se tem apenas espaços vazios
            System.out.println("Texto em branco "+texto);
        }

//        texto = null;
        if (texto.equals("")){ // equals compara objetos/referencias
            // se o texto for null ele vai gerar uma exception e parar o programa
            System.out.println("Texto vazio "+texto);
        }
        texto = null;
        if (Objects.equals(texto, "")){ // Objects.equals compara objetos/referencias
            // não é afetado pelo null, ele apenas valida a igualdade e não gera exceptions
            System.out.println("Texto vazio2 "+texto);
        }

//        int numero = null;
    }
}
