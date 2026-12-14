package com.hspedu.extend;

/**
 * 继承的本质
 */
public class ExtendsTheory {
    public static void main(String[] args) {
        Son son = new Son(); // 内存的布局
        /**
         * 首先看子类是否有该属性
         *      有：可以访问，输出该值
         *      没有：向上-父类
         *              有：可以访问：输出该值
         *              没有：继续找上一级，直到Object，如果都没有就会报错。
         */
        System.out.println(son.name); // 大头儿子
        System.out.println(son.getAge()); // 39
        System.out.println(son.hobby); // 旅游
    }
}

class GrandPa {
    String name = "大头爷爷";
    String hobby = "旅游";
}

class Father extends GrandPa {
    String name = "大头爸爸";
    private int age = 39;
//     int age = 39;
    public int getAge() {
        return this.age;
    }
}

class Son extends Father {
    String name = "大头儿子";
}
