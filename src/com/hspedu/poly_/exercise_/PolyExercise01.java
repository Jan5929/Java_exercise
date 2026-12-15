package com.hspedu.poly_.exercise_;

/**
 * 请说出下面的每条语言，哪些是正确的，哪些是错误的，为什么?
 */
public class PolyExercise01 {
    public static void main(String[] args) {
        // 正确
        double d = 13.5;
        // d本身是double类型 强转成long 正确 只是会舍弃小数部分
        long l = (long)d;
        // 打印 l
        System.out.println(l);
        int in = 5;
        // 错误，int类型不能强转成boolean;
//        boolean b = (boolean)in;
        Object obj = "hello";
        // 正确，向下转型(多态)
        String objStr = (String)obj;
        System.out.println("objStr");

        // 向上转型;
        Object objPri = new Integer(5);
        // 错误，执行的是Integer的父类引用，转成string不行
        String str = (String)objPri;
        // 正确，向下转型
        Integer str1 = (Integer)objPri;
    }
}
