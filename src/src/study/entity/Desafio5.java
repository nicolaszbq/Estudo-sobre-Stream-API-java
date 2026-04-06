package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio5 {
    public static void main(String[] args){
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        int soma = numeros.stream().filter(x1 -> x1 > 5).reduce(0,(x1,x2) -> x1 + x2);
        int quantity = Math.toIntExact(numeros.stream().filter(x1 -> x1 > 5).count());
        double res = soma/quantity;
        System.out.println(res);
    }
}
