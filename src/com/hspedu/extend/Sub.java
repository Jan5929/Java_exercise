package com.hspedu.extend;

public class Sub extends Base{
    public Sub() {
//        super(); // 默认调用父类的无参构造器;
        /**
         * 但父类如果自己写了构造器，没有声明无参构造器，
         * 下面必须调用指定的构造器，不然代码会报错，无法编译
         */
        // super显示调用必须放在第一行
        // 在构造器中如果使用了super 就不能使用this 因为this也需要在构造器中的第一行
        super("smith", 10);
        System.out.println("sub()......");
    }
    public Sub(String name) {
        super("tom", 30);
        System.out.println("子类 Sub(String name)构造器被调用");
    }
    public void sayOk() {
        // 我们发现 父类的非private属性和方法 都可以访问

        // n4 无法访问
        System.out.println(n1 + " " + n2 + " " + n3 + " ");
        test100();
        test200();
        test300();
        // test400(); 报错;

        // 要通过父类提供公共的方法去访问
        System.out.println("n4=" + getN4());
    }
}
