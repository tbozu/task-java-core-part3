package org.example.test;

import org.example.stream.Ex1;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class Ex1Test {

    private Ex1 ex1 = new Ex1();

    @Test
    public void testEx1Task1(){
        List<Integer> expectedResult = new ArrayList<>();
        expectedResult.add(1);
        expectedResult.add(2);
        expectedResult.add(3);
        expectedResult.add(4);
        expectedResult.add(5);
        expectedResult.add(6);
        expectedResult.add(7);
        expectedResult.add(8);
        expectedResult.add(9);
        Assertions.assertEquals(expectedResult,ex1.Ex1Task1());
    }

    @Test
    public void testEx1Task2(){
        Assertions.assertEquals(ex1.Ex1Task2(), 20);
    }
    @Test
    public void testEx1Task3(){
        List<Integer> expectedResult = new ArrayList<>();
        expectedResult.add(2);
        expectedResult.add(4);
        expectedResult.add(6);
        expectedResult.add(8);
        expectedResult.add(10);
        Assertions.assertEquals(expectedResult,ex1.Ex1Task3());
    }


}
