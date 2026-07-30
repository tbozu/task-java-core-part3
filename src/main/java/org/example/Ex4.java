package org.example;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ex4 {

    public void flatMapConcatenate(){
        List<Integer> list1 = Arrays.asList(1,2,3);
        List<Integer> list2 = Arrays.asList(4,5,6);
        List<Integer> list3 = Arrays.asList(7,8,9);

        List<Integer> listFlat = Stream.of(list1,list2,list3)
                .flatMap(List::stream)
                .toList();
        listFlat.forEach(System.out::println);
    }

    public void stringArrayConvert(){
        String[][] dataArray = new String[][]{{"a", "b"}, {"c", "d"}, {"e", "f"}, {"g", "h"}};

        String[] newArray = Arrays.stream(dataArray).flatMap(Arrays::stream)
                .toArray(String[]::new);
        System.out.println(Arrays.toString(newArray));
    }

    public void removeDistinct(){
        ArrayList<Integer> numbersList = new ArrayList<>(Arrays.asList(1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 7));
        List<Integer> cleanArray = numbersList.stream().distinct().toList();
        cleanArray.forEach(System.out::println);
    }

    public void arrayOccurs(){
        ArrayList<Integer> numbersList = new ArrayList<>(Arrays.asList(1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 7));
        Map<Integer, Long> integerIntegerMap = numbersList.stream().collect(Collectors.groupingBy(n->n, Collectors.counting()));
        System.out.println(integerIntegerMap);
    }


}
