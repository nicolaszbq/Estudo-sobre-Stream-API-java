package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio13 {
    public static void main(String[] args){
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        List<Integer> filtrados = numeros.stream().filter(x1 -> x1 >5 && x1 < 10).toList();
        filtrados.forEach(System.out::println);
    }
}
