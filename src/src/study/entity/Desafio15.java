package src.study.entity;

import java.util.Arrays;
import java.util.List;

public class Desafio15 {
    public static void main(String[] args){
        //Verifique se a lista contém pelo menos um número negativo:
        List<Integer> numeros = Arrays.asList(-2, -3, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 5, 4, 3);
        List<Integer> negativos = numeros.stream().filter(x1 -> x1<0).toList();
        negativos.forEach(System.out::println);
    }
}
