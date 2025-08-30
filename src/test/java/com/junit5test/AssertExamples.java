package com.junit5test;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

public class AssertExamples {

    @Test
    public void test1() {

        System.out.println("Testing some assertion methods");
        //for primitives
        float actual =13;
        Float expected = 13f;
        Assertions.assertEquals(actual, expected);

        //for arrays
        int actualArray[] = {1,2,3,4,5};
        int expectedArray[] = {1,2,3,4,5};
        int actualLength = actualArray.length;
        int expectedLength = 5;

        Assertions.assertArrayEquals(actualArray, expectedArray);
        Assertions.assertEquals(expectedLength, actualLength);

        //for strings
        String actualName = new String("Prathamesh");
        String expectedName = new String("Prathamesh");

        //Assertions.assertSame(expectedName, actualName);
        Assertions.assertEquals(expectedName, actualName);

        //for collections
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(1, 2, 3, 4, 5);

        Assertions.assertIterableEquals(list2, list1);

        //for exceptions
        Assertions.assertThrows(RuntimeException.class, () -> {
            System.out.println("This is testing exception");
            //throw new RuntimeException("This is testing exception");
        });

    }
}
