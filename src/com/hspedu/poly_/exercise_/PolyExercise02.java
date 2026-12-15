package com.hspedu.poly_.exercise_;

public class PolyExercise02 {
    public static void main(String[] args) {
        Sub s = new Sub();
        System.out.println(s.count); // 20
        s.display(); // 20
        Base b = s;
        /**
         * 我：// false
         * 答案：true
         * 原因:
         *      向上转型，s是子类，Base 是父类，
         *      b 和 s 都执行 sub这个对象;
         */
        System.out.println(b == s);
        System.out.println(b.count); // 10
        b.display(); // 20
    }
}


class Base {
    int count = 10;

    public void display() {
        System.out.println(this.count);
    }
}


class Sub extends Base {
    int count = 20;
    public void display() {
        System.out.println(this.count);
    }
}
