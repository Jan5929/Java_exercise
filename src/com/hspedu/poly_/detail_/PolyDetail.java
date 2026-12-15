package com.hspedu.poly_.detail_;

/**
 * 多态的前提是：两个对象（类）存在继承关系
 * 多态的向上转型  Animal animal = new Cat()  就是向上转型， Cat类的父类是Animal;
 */
public class PolyDetail {
    public static void main(String[] args) {
        // 父类的引用指向了子类的对象---向上转型
        Animal animal = new Cat();
        Object obj = new Cat(); // 可以吗？ 可以 Object 也是 Cat的父类，Cat的父类-Animal的父类是-Object;
        System.out.println("ok~~~");

        //可以调用父类中的所有成员（需要遵守访问权限）;
        // 但是不能调用子类特有的成员 catchMouse 不可调用
        // 因为在编译阶段，能调用哪些成员，是由编译类型来决定的。
//        animal.catchMouse();

        // 最终运行效果还是看子类的具体实现
        animal.eat();
        animal.run();
        animal.show();
        animal.sleep();

        /**
         * 现在我希望可以调用Cat的catchMouse方法
         * 多态的向下转型
         * 语法：子类类型 引用名 = (子类类型) 父类引用
         */

        Cat cat = (Cat) animal;
        cat.catchMouse();
    }
}
