package org.example;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;

public class ForEach {

    static void forEachString(List<String> listOfStrings, Consumer<String> consumer) {
        for (String s : listOfStrings) {
            consumer.accept(s);
        }
    }

    static <T> void forEach(List<T> lst, Consumer<T> consumer) {
        for (T t: lst) {
            consumer.accept(t);
        }
    }

    public static void main(String[] args) {
        Consumer<String> toUpper = x -> System.out.println(x.toUpperCase());
        toUpper.accept("Viggo");

        Consumer<Long> square = x -> System.out.println(x * x);
        square.accept(50L);

        List<String> lstStr = Arrays.asList("hej", "du", "der");
        forEachString(lstStr, toUpper);
        forEach(lstStr, toUpper);
        List<Integer> lstInt = Arrays.asList(1, 2, 3, 4, 5);
        Consumer<Integer> squareInt = x -> System.out.println(x * x);
        forEach(lstInt, squareInt);
        lstInt.forEach(squareInt);
        lstInt.forEach(x -> squareInt.accept(x));
    }


}
