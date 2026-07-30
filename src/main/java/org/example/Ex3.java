package org.example;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ex3 {

    public List<String> Ex3Part1(){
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
                .filter(name->name.startsWith("A") || name.startsWith("a")).filter(nameLenght-> nameLenght.length()>5)
                .map(String::toLowerCase)
                .sorted(Comparator.naturalOrder());
        List<String> listNames = stringStream.toList();
        return listNames;
    }

    public Boolean Ex3Part2(){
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

        return matchNamesWithH && matchNamesWithS;
    }

    public long countNamesWithA (){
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
        return stringStream.count();
    }

    public List<String> findFirstLetterL(){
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
        List<String> stringList = stringStream.toList();
        return stringList;
    }

}
