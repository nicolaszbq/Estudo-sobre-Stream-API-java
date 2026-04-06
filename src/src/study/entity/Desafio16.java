package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio16 {
    public static void main(String[] args){
        //Agrupe os números em pares e ímpares:
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        List<Integer> pares = numeros.stream().filter(x1 -> x1%2!=1).toList();
        List<Integer> impares = numeros.stream().filter(x1 -> x1%2==1).toList();
        System.out.println("Pares: ");
        pares.forEach(System.out::println);
        System.out.println("Impares: ");
        impares.forEach(System.out::println);

    }
}
