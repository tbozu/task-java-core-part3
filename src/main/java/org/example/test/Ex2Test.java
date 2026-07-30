package org.example.test;

import org.example.stream.Ex2;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class Ex2Test {

    private Ex2 ex2 = new Ex2();
   @Test
    public void ex2Part1(){
       ex2.Ex2part1();
    }

    @Test
    public void ex2Part2(){
        List<String> expectedResult = new ArrayList<>();
        expectedResult.add("C2");
        expectedResult.add("C1");
        Assertions.assertEquals(expectedResult,ex2.Ex2Part2());
    }
}
