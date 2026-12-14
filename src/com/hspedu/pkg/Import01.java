package com.hspedu.pkg;

import java.util.Arrays;

public class Import01 {
    public static void main(String[] args) {
        // 使用系统提供 Arrays 完成 数组排序
        int[] arr = {-1, 20, 2, 13, 3};
        // 传统方法
//        for (int i = 0; i < arr.length ; i++) {
//
//        }
        Arrays.sort(arr);
        for (int j = 0; j < arr.length; j++) {
            System.out.print(arr[j] + "\t");
        }
    }
}
