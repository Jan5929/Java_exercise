package com.hspedu.poly_;

public class Poly01 {
    public static void main(String[] args) {
        Master tom = new Master("汤姆");
//        Dog dog = new Dog("大黄");
//        Bone bone = new Bone("大棒骨");
//
//        tom.feed(dog, bone);
//
//        Cat cat = new Cat("小花猫");
//        Fish fish = new Fish("黄花鱼");
//        System.out.println("==========");
//        tom.feed(cat, fish);

        // 多态写法
        Animal animal = new Dog("大黄");
        Food food = new Bone("大棒骨");
        tom.feed(animal, food);

        
        animal = new Cat("小花猫");
        food = new Fish("黄花鱼");
        tom.feed(animal, food);

        animal = new Pig("小花猪");
        food = new Rice("米饭");
        tom.feed(animal, food);
        
    }
}
