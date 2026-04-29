package com.dfwz.interface3;

public class Test {
    public static void main(String[] args) {
        Student[] allStudents=new Student[10];
        allStudents[0]=new Student("张三",'男',85);
        allStudents[1]=new Student("李四",'女',90);
        allStudents[2]=new Student("王五",'男',75);
        allStudents[3]=new Student("赵六",'女',65);
        allStudents[4]=new Student("孙七",'男',95);
        allStudents[5]=new Student("周八",'女',88);
        allStudents[6]=new Student("吴九",'男',80);
        allStudents[7]=new Student("郑十",'女',92);
        allStudents[8]=new Student("王十一",'男',70);
        allStudents[9]=new Student("张十二",'女',97);

        ClassDataInter cdi=new ClassDataInterImpl2(allStudents);
        cdi.printAllStudentInfos();
        cdi.printAverageScore();
    }
}
