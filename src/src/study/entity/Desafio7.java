package src.study.entity;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Desafio7 {
    public static void main(String[] args){
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        int res = numeros.stream().sorted(Comparator.reverseOrder()).distinct().skip(1).findFirst().orElseThrow(null);
        System.out.println(res);
    }
}
