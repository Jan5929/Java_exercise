package com.hspedu.poly_.detail_;

public class PolyDetail02 {
    public static void main(String[] args) {
        // 属性没有重写之说！，属性的值看编译类型
        Base base = new Sub();
        System.out.println(base.count); // 编译类型是 = 左边 所以打印10;

        Sub sub = new Sub();
        System.out.println(sub.count); // 编译类型是 = 左边 所以打印20;
    }
}


class Base {
    int count = 10;
}

class Sub extends Base {
    int count = 20;
}
