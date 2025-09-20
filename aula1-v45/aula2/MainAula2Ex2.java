public class MainAula2Ex2 {

    public static void main(String[] args) {
        int numero = 10213141;
        String textoNumero = String.valueOf(numero); // Int para string
        String textoNumero2 = Integer.toString(numero); // Int para string
        Double numeroD = Double.valueOf(numero); // Int para double
        double numeroD2 = (double) numero;   // Int para double
        Integer numeroI = (int) numeroD2;    // double para int

        int numeroRecuperado = Integer.parseInt(textoNumero); // String para Int
//        String.valueOf(textoNumero.length()) - essa operação já é feita pelo print
//        System.out.println("Tamanho do textoNumero: " + textoNumero.length());
//        System.out.println(textoNumero2);

        String cobaia = "Rato de laboratorio ";

//        System.out.println(cobaia.toUpperCase());
//        System.out.println(cobaia.toLowerCase());
//        System.out.println(cobaia.concat(" no labirinto"));
//        System.out.println(cobaia.trim());
//        System.out.println(cobaia.equals("Rato de laboratorio "));
//        System.out.println(cobaia.equals("rato de laboratorio "));
//        System.out.println(cobaia.equalsIgnoreCase("RATO DE LABORATORIO "));
//        System.out.println(cobaia.charAt(0)); // 0 é a primeira posicão
//        System.out.println(cobaia.charAt(10)); // decima primira posição
//        System.out.println(cobaia.indexOf('a')); // primira posição que um caracter aparece
//        System.out.println(cobaia.lastIndexOf('a')); // ultima posicão que um caracter aparece
//        System.out.println(cobaia.replace('a','o'));
//        System.out.println(cobaia.substring(5)); // corte, vai selecionar de um ponto em diante
//        System.out.println(cobaia.substring(2,10)); // recorte, ou slice, de um texto, vai selecionar um intervalo de caracteres
                // Seleciona do item da 1º posição seleciona até o item anterior da ultima posição selecionada

        // "" - é Empty e Blank
        // " " - não é Empty, mas é Blank
//        System.out.println("       ".isBlank());
//        System.out.println("".isEmpty());
//        System.out.println("aa".isEmpty());

//        String textoSemPonteiro; // não tem nada na memória alem da variavel
//        String textoSemValor = null; // tem a variavel, mas ela não tem valor algum e nem pode rodar métodos
//        String textoComPonteiroEValor = ""; // é uma String completa, pode executar métodos
//        System.out.println(textoComPonteiroEValor.isEmpty()); // .isEmpty() é um método


        //isso é um comentário
        /*
        Isso é um bloco de comentários
        podemos ter várias linhas de comentários aqui
         */

        /*
        * Formato preferido para documentações de código
        * Comentários não devem descrever o código, eles devem explicar o motivo de um código
        * Comentários não devem descrever o código, eles devem explicar o motivo de um código
        * Comentários não devem descrever o código, eles devem explicar o motivo de um código
        * Comentários não devem descrever o código, eles devem explicar o motivo de um código
        * Comentários não devem descrever o código, eles devem explicar o motivo de um código
        * Comentários não devem descrever o código, eles devem explicar o motivo de um código
         */

        boolean xor = true ^ false; // apenas se os fatores forem diferentes ele da true
//        System.out.println(xor);

        System.out.println(3 > 2 + 5); // primeiro é a operação matematica, depois a comparacao
        System.out.println(7 % 3 == 0); // primeiro a operação de modal e depois a validação
        System.out.println(3 > 2 + 5 && 7 % 3 == 0); // and é a ultima operação nessa expressão,
                            // sempre vai da direita para a esquerda nos operadores lógicos
        System.out.println((((10 == 3) && 2 < 5) && 7 % 3 == 0) || true);
                            // and é a ultima operação nessa expressão


    }
}
