package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio10 {
    public static void main(String[] args){
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        List<Integer> res = numeros.stream().filter(x1 -> x1 % 2 != 0 && x1 % 3 == 0 || x1 % 5 == 0 && x1 % 2 !=0).toList();
        res.forEach(System.out::println);
    }
}
