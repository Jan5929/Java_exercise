package com.hspedu.extend;

public class ExtendsDetail {
    public static void main(String[] args) {
        System.out.println("===第一个对象===");
        Sub sub = new Sub();
        System.out.println("===第二个对象===");
        Sub sub2 = new Sub("jack");
//        sub.sayOk();
        // 可以通过父类提供的公共方法 可以调用私有方法
//        sub.callTest400();
    }
}
