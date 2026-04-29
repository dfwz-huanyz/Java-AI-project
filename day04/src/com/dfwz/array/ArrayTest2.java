package com.dfwz.array;

import java.util.Arrays;

public class ArrayTest2 {
    public static void main(String[] args) {
        int [] numbers = new int[3];
        System.out.println(Arrays.toString(numbers));       // [0, 0, 0]

        boolean [] bools = new boolean[3];
        System.out.println(Arrays.toString(bools));         // [false, false, false]

        String [] strs = new String[3];
        System.out.println(Arrays.toString(strs));          // [null, null, null]
    }
}
