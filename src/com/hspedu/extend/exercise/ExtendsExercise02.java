package com.hspedu.extend.exercise;

public class ExtendsExercise02 {
    public static void main(String[] args) {
        E e = new E();
        /**
         * 执行步骤
         * new E(); 执行无参构造器，
         *  执行this("hello");
         *  super("bug");
         *  输出
         *      System.out.println("我是C类");
         *      bug 我是D类的有参构造
         *      hello 我是E类的有参构造
         *      我是E类的无参构造
         */
    }
}

class C {
    public C() {
        System.out.println("我是C类");
    }
}

class D extends C {
    public D() {
        System.out.println("我是D类的无参构造");
    }
    public D(String name) {
        // super() 默认
        System.out.println(name + "我是D类的有参构造");
    }
}

class E extends D {
    public E() {
        this("hello");
        System.out.println("我是E类的无参构造");
    }
    public E(String name) {
        super("bug");
        System.out.println(name + "我是E类的有参构造");

    }

}
