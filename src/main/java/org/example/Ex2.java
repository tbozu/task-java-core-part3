package org.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class Ex2 {


    public void Ex2part1(){
        List<Integer> list = new ArrayList<>();
        for(int i = 1; i < 10; i++){
            list.add(i);
        }
        int[] arrayList = list.stream().mapToInt(Integer::intValue).toArray();
        for(int i = 0; i<arrayList.length-1;i++){
            System.out.println(arrayList[i]);
        }
    }


    public List<String> Ex2Part2(){
        List<String> myList = Arrays.asList("a1", "a2", "b1", "c2", "c1");

        List<String> stringStream = myList.stream().filter(element -> element.startsWith("c"))
                .map(String::toUpperCase)
                .sorted(Comparator.reverseOrder()).toList();
        return stringStream;
    }
}
