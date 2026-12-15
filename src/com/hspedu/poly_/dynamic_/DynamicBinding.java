package com.hspedu.poly_.dynamic_;

public class DynamicBinding {
    public static void main(String[] args) {
        A a = new B();
        // 调用方法 看的是运行类型 
        System.out.println(a.sum()); // 40
        System.out.println(a.sum1()); // 30

        /*
         * 如果当前类没有sum方法 会调用到父类的方法，
         *  父类的sum会调用一个getI的方法 这个时候是调用哪个类下面的呢？
         *  动态绑定机制
         *      1. 当调用对象方法的时候，该方法会和该对象的内存地址/运行类型绑定
         *      2. 当调用对象属性时，没有动态绑定机制，哪里声明，哪里使用;
         *   所以执行a.sum 时候，运行类型时B，B里面有getI方法 返回的是属性 i，
         *   属性 i 没有动态绑定机制，所以返回B类里面的20
         */
        System.out.println(a.sum()); // 30;
        System.out.println(a.sum1()); // 20
    }
}


class A {
    public int i = 10;
    public int sum1() {
        return this.i + 10;
    }

    public int getI() {
        System.out.println("调用了这个方法，运行时绑定------A类");
        return this.i;
    }
    
    public int sum() {
        return getI() + 10;
    }

}


class B extends A {
    public int i = 20;
//    public int sum() {
//        return this.i + 20;
//    }
    public int getI() {
        System.out.println("调用了这个方法，运行时绑定------B类");
        return this.i;
    }
//    public int sum1() {
//        return this.i + 10;
//    }
}
