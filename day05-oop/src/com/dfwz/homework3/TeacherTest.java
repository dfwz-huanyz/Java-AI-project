package com.dfwz.homework3;

public class TeacherTest {
    public static void main(String[] args) {
        Teacher t1=new Teacher();
        t1.setName("杨");
        t1.setId("t001");
        t1.teach();

        Teacher t2=new Teacher("李","t002");
        t2.teach();
    }
}
