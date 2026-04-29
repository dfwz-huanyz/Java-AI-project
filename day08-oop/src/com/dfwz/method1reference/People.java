package com.dfwz.method1reference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class People {
    private String name;
    private int age;
    private double height;

    public static int compareByAge(People o1,People o2){
        return o1.getAge()-o2.getAge();
    }

    public int compareByHeight(People o1,People o2){
        return Double.compare(o1.getHeight(),o2.getHeight());
    }
}