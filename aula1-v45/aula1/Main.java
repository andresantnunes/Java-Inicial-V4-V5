package aula1;

import java.util.Scanner; // Classe dentro do Java

public class Main { // Todo os códigos java acontecem detro de Classes

    // Todo código executavel acontece dentro de um método
    // Metodo é uma função dentro de uma classe
    // main() -> auto preenche o main completo
    // ponto de inicio do código Java
    public static void main(String[] args) {

        // Scanner é um tipo
        Scanner leitor = new Scanner(System.in); // Cria um novo leitor de dados no Console

        System.out.print("Escreva seu sobrenome: ");

        //String é um tipo
        String sobrenome = leitor.next(); // atribuição, colocar valor da direita para a esquerda

        System.out.print("Escreva seu nome: ");
        String nome = leitor.next();

        // sout snnipet de pritnln
        System.out.println(nome);
        System.out.println(nome.length());
        System.out.println(nome + " " + sobrenome); // + para strings é concatenar
        System.out.println(String.format("%s %s",nome, sobrenome)); // %s é string
        System.out.printf("%s %s%n",nome, sobrenome); // %n nova linha

        // numero primitivo, ou seja
        // o valor fica na memória variavel
        System.out.print("Escreva seu numero: ");
        double numeroLido = leitor.nextDouble(); // numeros com valores decimais
        int numeroInteiro = (int) numeroLido; // (int) converte o valor double em int

        System.out.println(numeroInteiro);

        // double é um tipo primitivo
        double decimalEscrito = 12.11;

        System.out.println("Hello World");


    }
}
