package com.junit5test.Services;

public class CalculatorService {

    public static int addTwoNumbers(int a, int b) {
        return a+b;
    }

    public static int addAnyNumbers(int ...nums) {

        int sum = 0;

        for (int num : nums) {
            sum += num;
        }
        return sum;
    }
}
