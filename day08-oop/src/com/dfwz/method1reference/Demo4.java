package com.dfwz.method1reference;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class Demo4 {
    public static void main(String[] args) {
//        CarFactory cf=new CarFactory() {
//            @Override
//            public Car getCar(String name) {
//                return new Car(name);
//            }
//        };

//        CarFactory cf=name->new Car(name);

        // 构造器引用
        CarFactory cf=Car::new;

        Car c=cf.getCar("保时捷");
        System.out.println(c);
    }
}

@FunctionalInterface
interface CarFactory{
    Car getCar(String name);
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class Car{
    private String name;
}