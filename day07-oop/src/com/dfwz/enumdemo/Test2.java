package com.dfwz.enumdemo;

public class Test2 {
    public static void main(String[] args) {
        // 判断上下左右
        // 法一：常量
        move1(Constant.UP);
        // 法二：枚举
        move2(Direction.DOWN);
    }

    public static void move1(int direction){
        switch (direction){
            case Constant.UP:
                System.out.println("向上移动");
                break;

            case Constant.DOWN:
                System.out.println("向下移动");
                break;

            case Constant.LEFT:
                System.out.println("向左移动");
                break;

            case Constant.RIGHT:
                System.out.println("向右移动");
                break;

            default:
                System.out.println("无效的移动方向");
                break;
        }
    }

    public static void move2(Direction direction){
        switch (direction){
            case UP:
                System.out.println("向上移动");
                break;

            case DOWN:
                System.out.println("向下移动");
                break;

            case LEFT:
                System.out.println("向左移动");
                break;

            case RIGHT:
                System.out.println("向右移动");
                break;

            default:
                System.out.println("无效的移动方向");
        }
    }
}
