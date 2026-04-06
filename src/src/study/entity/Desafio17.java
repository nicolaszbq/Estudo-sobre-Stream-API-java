package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio17 {
    public static void main(String[] args){

        //Filtrar os números primos da lista:
        List<Integer> numeros = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        List<Integer> primos = numeros.stream().filter(x1 -> {
            if (x1 <= 1) return false;

            for (int i = 2; i <= Math.sqrt(x1); i++) {
                if (x1 % i == 0) {
                    return false;
                }
            }
            return true;
        }).toList();
        primos.forEach(System.out::println);
    }
}
