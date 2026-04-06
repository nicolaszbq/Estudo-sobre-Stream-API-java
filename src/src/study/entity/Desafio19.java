package src.study.entity;

import java.util.Arrays;
import java.util.List;
import java.util.stream.IntStream;

public class Desafio19 {
    public static void main(String[] args){
        //Encontre a soma dos números divisíveis por 3 e 5:
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        int soma = numeros.stream().filter(x1 -> x1%3==0 || x1%5==0).mapToInt(Integer::intValue).sum();
        System.out.println(soma);

    }
}
