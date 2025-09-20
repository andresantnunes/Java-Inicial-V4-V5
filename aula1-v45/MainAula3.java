public class MainAula3 {
    public static void main(String[] args) {
        double numero = 10d/3d; // dividir doubles gera double
        double numeroInteiroDouble = 10/3; // dividir inteiros gera inteiros,
                    // nesse caso temos o casting para double
        int numeroInteiro = 10/3; // divisões de numeros inteiros apenas retornam a parte inteira do numero,
                        // ignora o decimal
//        System.out.println(numero);
//        System.out.println(numeroInteiroDouble);
//        System.out.println(numeroInteiro);

//        int numeroInteirod = 10d/3d; // um interio não pode receber uma divisão de doubles diretamente
        int valor = 10 + 10 * 5; // multiplicação vem antes da soma
//        System.out.println(valor);

        valor = valor + 1;
//        System.out.println(valor);

        valor += 1;//é a mesma coisa que resultado + 1;
//        System.out.println(valor);

        valor++; // - nesse momento o valor o mesmo de antes - 62
        // - nesse momento o valor valor+1                   - 63

        ++valor; // - nesse momento o valor é valor+1 - 64
        // - nesse momento o valor mantem o número    - 64

        --valor; // subitrai 1 do valor nessa mesma linha

//        System.out.println(valor++);// retorna e depois soma
//        System.out.println(++valor);// soma e depois retorna o resultado

//        int divisao = 10/0; // uma divisão por zero para a execução do código e gera uma excessão

        int restoDeDivisao = 501%2;// operador modal, ele retorna o resto de uma divisão

//        System.out.println(restoDeDivisao);

        System.out.println((6 - 3) % 3); // modal vem primeiro que subtracao

        // Ordem basica da matematica
        // Podemos usar Parenteses para inidicar ordem, ele vai do mais interno ao mais externo


        //Raiz quadrada
        System.out.println("Raiz Quadrada de 4 " + Math.sqrt(4)); // o retorno é em double
        System.out.println("Raiz Cubica de 3 " + Math.cbrt(27));
        System.out.println("Exponecia de 10 por 2 " + Math.pow(10,2));
        System.out.println("Absoluto " + Math.abs(-10));
        System.out.println("Arredonda pra baixo " + Math.floor(29.99));
        System.out.println("Arredonda pra cima " + Math.ceil(29.10));

        // podemos gerar numeros random com esse código
        double rand = Math.random() * (100-10) + 10;
        System.out.println("Numero Aleatorio " + (int) rand);


    }
}
