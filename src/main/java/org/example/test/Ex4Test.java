package org.example.test;

import org.example.stream.Ex4;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class Ex4Test {


    private Ex4 ex4 = new Ex4();
    @Test
    public void flatMapConcatenate(){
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

        Assertions.assertEquals(expectedResult,ex4.flatMapConcatenate());

    }

    @Test
    public void stringArrayConvert(){
        String expectedResult = "[a, b, c, d, e, f, g, h]";
        Assertions.assertEquals(expectedResult, ex4.stringArrayConvert());
    }
    @Test
    public void removeDulicates(){
        List<Integer> removeDulicates = new ArrayList<>();
        removeDulicates.add(1);
        removeDulicates.add(2);
        removeDulicates.add(3);
        removeDulicates.add(4);
        removeDulicates.add(5);
        removeDulicates.add(6);
        removeDulicates.add(7);

        Assertions.assertEquals(removeDulicates,ex4.removeDistinct());
    }

    @Test
    public void arrayOccurs(){
        ex4.arrayOccurs();
    }

}
