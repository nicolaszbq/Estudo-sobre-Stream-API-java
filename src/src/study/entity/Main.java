package src.study.entity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<String> palavras = Arrays.asList("asdasd","asdaidkw","3jfiopop");
        palavras.stream()
                .filter(p -> p.length() > 5)
                .forEach(System.out::println);

        List<Integer> numeros = Arrays.asList(1,2,3,4,5);
        int resultado = numeros.stream().reduce(0,(x1,x2)-> x1 + x2);
        System.out.println(resultado);


    }

}
