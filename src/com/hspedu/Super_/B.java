package com.hspedu.Super_;

public class B extends A {

    // 访问父类的属性，但不能访问父类的private属性[案例]super.属性名
    public void hi() {
        //n4 私有属性不能访问
        System.out.println(super.n1 + " " + super.n2 + " " + super.n3);
    }
    //访间父类的方法，不能访问父类的private方法super.方法名（参数列表）;
    public void ok() {
        super.test100();
        super.test200();
        super.test300();
        // super.test400() 私有方法
    }

    public void cal() {
        System.out.println("B类的cal()方法...");
    }
    public void sun() {
        System.out.println("B类的sum()");
        // 希望调用父类-A的cal方法
        /**
         * 这时，因为子类没有cal方法， 因此我们可以使用下面三种方式
         * 访问逻辑和属性的访问一样
         */
        cal();
        this.cal(); // 等价 cal
        super.cal(); //  直接查找父类，不会调用本类的
    }
    //访问父类的构造器（这点前面用过）：super（参数列表）;只能放在构造器的第一句，只能出现一句！
    public B() {
        super();
//        super("jack", 100);
//        super("jack");
    }
}
