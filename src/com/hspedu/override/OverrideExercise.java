package com.hspedu.override;

public class OverrideExercise {
    public static void main(String[] args) {
        Person jack = new Person("jack", 10);
        System.out.println(jack.say());

        Student student = new Student("smith", 20, 999, 98.8);
        System.out.println(student.say());

    }
}
