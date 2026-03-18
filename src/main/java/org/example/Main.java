package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.*;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        LocalDate birthday = LocalDate.of(2023,9,7);
        Stream<LocalDate> tendates = IntStream.range(1, 10).mapToObj(i -> birthday.plusYears(i));
        var obj = tendates.map(date -> "Year=" + date.getYear() + " ugedag=" + date.getDayOfWeek());
        //obj.forEach(System.out::println); //forEach(d -> System.out.println(d));

        LocalDate birthdaySkud = LocalDate.of(1996,2,29);
        Stream<LocalDate> bdTen = IntStream.range(1, 10).mapToObj(i -> birthdaySkud.plusYears(i));
        bdTen.forEach(System.out::println);


        IntPredicate leapYear = year -> (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);

       var obj2 = IntStream.iterate(birthdaySkud.getYear(), year->year+1)
                .filter(leapYear)
                .limit(50);
                //.mapToObj(i->i)
                // .toList();
        obj2.forEach(System.out::println);

        //List<Integer> lst = obj2.mapToObj(i->i);
        //System.out.println(lst);


    }
}