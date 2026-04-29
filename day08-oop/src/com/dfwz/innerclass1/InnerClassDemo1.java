package com.dfwz.innerclass1;

public class InnerClassDemo1 {
    public static void main(String[] args) {
        Outer.Inner oi=new Outer().new Inner();
        oi.setName("巅峰王者");
        oi.show();
        People.Heart ph=new People().new Heart();
        ph.show();
    }
}

class People{
    private int heartBeat=200;
    public class Heart{
        private int heartBeat=100;
        public void show(){
            int heartBeat=80;
            System.out.println(heartBeat);
            System.out.println(this.heartBeat);
            System.out.println(People.this.heartBeat);
        }
    }
}