package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio8 {
    public static void main(String[] args){
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        int sum = numeros.stream().flatMapToInt(num -> String.valueOf(num)
                .chars()
                .map(c -> c-'0')
        ).sum();
        System.out.println(sum);
    }
}
