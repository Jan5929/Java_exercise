package com.hspedu.encap;

/**
 * 那么在java中如何实现这种类似的控制呢?请大家看一个小程序（Encapsulation01.java）,
 * 不能随便查看人的年龄,工资等隐私，并对设置的年龄进行合理的验证。
 * 年龄合理就设置，否则给默认年龄，必须在1-150，年龄，工资不能直接查看，name的长度在2-6之间
 */
public class Encapsulation01 {
    public static void main(String[] args) {
        Person person = new Person("bug", 18, 12000, "程序员");
        System.out.println("名字是：" + person.getName());
        System.out.println("年龄是：" + person.getAge());
        System.out.println("薪水是：" + person.getSalary());
        System.out.println("工作是：" + person.getJob());
        person.setName("bug the aaa");
        person.setName("bug123");
        System.out.println("名字是：" + person.getName());
        person.setAge(121);
        person.setAge(28);
        System.out.println("年龄是：" + person.getAge());
    }
}


class Person {
    public String name;
    private int age;
    private double salary;
    private String job;

    Person(String name, int age, double salary, String job) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.job = job;
    };

    // 获取薪水
    double getSalary() {
        return this.salary;
    };
    // 设置年龄
    void setAge(int age) {
        if (age >= 1 && age <= 120) {
            this.age = age;
        } else {
            System.out.println("年龄必须在1~120之间");
        }
    };
    // 获取年龄
    int getAge() {
        return this.age;
    };
    // 获取名称
    String getName() {
        return this.name;
    };
    // 设置名称
    void setName(String name) {
        int nameLength = name.length();
        if (nameLength >= 2 && nameLength<= 6) {
            this.name = name;
        } else {
            System.out.println("名字的长度在2~6之间");
        }
    };
    // 获取工作
    String getJob() {
        return this.job;
    };
    // 设置job
    void setJob(String job) {
        this.job = job;
    };
}
