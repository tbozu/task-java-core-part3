package org.example;

import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Ex1 {

   public void Ex1Task1(){
       Stream<Integer> stream = Stream.of(1,2,3,4,5,6,7,8,9);
       stream.forEach(System.out::println);
   }


   public void Ex1Task2(){
       Random random = new Random();
       Stream<Integer> integerStream = Stream.generate(() -> random.nextInt(100));
       integerStream.limit(20).forEach(System.out::println);
   }

   public void Ex1Task3(){
       Stream<Integer> integerStream = Stream.of(1,2,3,4,6,7,8,9,10);
       integerStream.filter(s -> s % 2 == 0)
               .collect(Collectors.toList());

   }

}
