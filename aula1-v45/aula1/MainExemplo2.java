package aula1;

import java.math.BigDecimal;

public class MainExemplo2 {
    public static void main(String[] args) {
        System.out.println("Hello World");
        System.out.println(.2 + .1);

        final int IDADE_MINIMA_DO_BRINQUEDO = 10; // constante
        int numeroTelefone = 10;
        int numeroCasa = 10;

//        IDADE_MINIMA_DO_BRINQUEDO = 12; // não funciona
        int idadeNova = IDADE_MINIMA_DO_BRINQUEDO + 12;

        BigDecimal valorBig = BigDecimal.valueOf(0.1);
        BigDecimal valorBig2 = BigDecimal.valueOf(0.2);

        System.out.println(valorBig.add(valorBig2));

        System.out.println(true);


        long valorLongo = 10000L; // padrão para valores em long é colocar o L no final
        float valorDouble = 1000.124f; //padrão colocar o f no final


        int valorInt = 0;
        int valorInt2 = -1;
        Integer valorIntWrapper = 0; // me permite ter null e operaçoes sobre um objeto
        Integer valorNovoInteiro = 213798;

        valorInt = valorIntWrapper;
        valorIntWrapper = valorInt;

        double valorD = 0.0;
        Double valorDoubleWrapper = 0.0;

        boolean valorBool = true;
        Boolean valorBooleanWrapper = true;
    }
}
