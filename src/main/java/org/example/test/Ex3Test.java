package org.example.test;

import org.example.stream.Ex3;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

public class Ex3Test {
    private Ex3 ex3 = new Ex3();

    @Test
    public void Ex3Part1(){
        List<String> stringList = new ArrayList<>();
        stringList.add("abibaba");
        stringList.add("amitabh");
        Assertions.assertEquals(stringList,ex3.Ex3Part1());
    }

    @Test
    public void Ex3Part2(){
    Assertions.assertFalse(ex3.Ex3Part2());
    Assertions.assertFalse(ex3.Ex3Part2());
    }
    @Test
    public void Ex3Part3(){
        Assertions.assertEquals(ex3.countNamesWithA(),3);
    }
    @Test
    public void Ex3Part4(){
        List<String> nameExpected = new ArrayList<>();
        nameExpected.add("Lokesh");
        Assertions.assertEquals(nameExpected, ex3.findFirstLetterL());
    }
}
