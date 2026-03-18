package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class SoldierMain {

    public static void main(String[] args) {

        List<Soldier> soldiers = new ArrayList<>();
        soldiers.add(new Soldier(4, "Jens"));
        soldiers.add(new Soldier(4, "Jens1"));
        soldiers.add(new Soldier(3, "Jens2"));
        soldiers.add(new Soldier(1, "Ole"));
        soldiers.add(new Soldier(5, "Kurt"));

        soldiers.forEach(s -> System.out.println(s));
        Predicate<Soldier> isHighRanked = soldier -> soldier.getRank()>3;

        List<Soldier> highRanked = soldiers.stream().filter(isHighRanked).toList();
        System.out.println(highRanked);

        Predicate<Soldier> startsWithJ = s -> s.getName().startsWith("J");

        List<Soldier> highRankedStartsWithJ = soldiers.stream()
                .filter(isHighRanked)
                .filter(startsWithJ)
                .toList();


        System.out.println(highRankedStartsWithJ);

        Function<Soldier, String> getnames = soldier -> soldier.getName();
        List<String> names = highRankedStartsWithJ.stream().map(getnames).toList();
        System.out.println(names);

    }

}
