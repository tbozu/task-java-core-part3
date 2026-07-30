package org.example.test;

import org.example.stream.Ex5;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class Ex5Test {


    private Ex5 ex5 = new Ex5();
     @Test
    public void listMapOnlyLetters(){
        List<String> expectedResult = new ArrayList<>();
        expectedResult.add("d");
        expectedResult.add("s");
        expectedResult.add("a");
        expectedResult.add("z");
        Assertions.assertEquals(expectedResult, ex5.listMapOnlyLetters());
    }
}
