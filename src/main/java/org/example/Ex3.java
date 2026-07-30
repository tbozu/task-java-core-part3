package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ex3 {

    public void Ex3Part1(){
        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Abibaba");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");


        Stream<String> stringStream = memberNames.stream()
                .filter(name->name.startsWith("A")).filter(nameLenght-> nameLenght.length()>5)
                .map(String::toLowerCase)
                .sorted(Comparator.naturalOrder());
        stringStream.forEach(System.out::println);
    }

    public void Ex3Part2(){
        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Abibaba");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");

        boolean matchNamesWithS =
        memberNames.stream()
                .allMatch(s-> s.contains("S") || s.contains("s"));

        boolean matchNamesWithH = memberNames.stream()
                .noneMatch((s-> s.contains("H") || s.contains("h")));

        System.out.println("name contains s"+ matchNamesWithS);
        System.out.println("name contains h"+ matchNamesWithH);
    }

    public void countNamesWithA (){
        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Abibaba");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");
        Stream<String> stringStream = memberNames.stream()
                .filter(s->s.startsWith("A") || s.startsWith("a"));
        long countNumberOfNames = stringStream.count();
        System.out.println("Number of names with A letter"+ countNumberOfNames);
    }

    public void findFirstLetterL(){
        List<String> memberNames = new ArrayList<>();
        memberNames.add("Amitabh");
        memberNames.add("Shekhar");
        memberNames.add("Aman");
        memberNames.add("Rahul");
        memberNames.add("Shahrukh");
        memberNames.add("Abibaba");
        memberNames.add("Salman");
        memberNames.add("Yana");
        memberNames.add("Lokesh");
        Stream<String> stringStream = memberNames.stream().filter(s->s.startsWith("L"));
        stringStream.forEach(System.out::println);
    }

}
