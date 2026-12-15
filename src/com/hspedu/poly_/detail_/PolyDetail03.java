package com.hspedu.poly_.detail_;

public class PolyDetail03 {
    public static void main(String[] args) {
        BB bb = new BB();
        // 输出什么？
        System.out.println(bb instanceof BB);
        /**
         * instanceof 是判断对象的类型是否为xxx类型或者xxx类型的子类型
         *  输出true;
         */
        System.out.println(bb instanceof AA); // true

        // aa 的编译类型是AA，运行类型是BB
        AA aa = new BB();
        System.out.println(aa instanceof BB); // true
        System.out.println(aa instanceof AA); // true

        /**
         * 结论：instanceof 判断对象的运行类型
         */

        Object obj = new Object();
        System.out.println(obj instanceof AA); // false

        String str = "bug";

        System.out.println(str instanceof Object); // true

    }
}


class AA {

}

class BB extends AA {}
