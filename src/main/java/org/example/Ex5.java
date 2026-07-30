package org.example;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ex5 {


    public void listMapOnlyLetters(){
        Map<String, List<String>> people = new HashMap<>();
        people.put("John", Arrays.asList("555-1123","s", "555-3389", "a"));
        people.put("Mary", Arrays.asList("555-2243","z", "555-5264"));
        people.put("Steve", Arrays.asList("555-6654", "555-3242", "d"));


        List<String> stringList = people.values().stream().flatMap(List::stream).filter(v->v.length()==1)
                .filter(v->v.matches("[A-Z a-z]")).toList();

        System.out.println(stringList);

    }

}
