package com.hspedu.extend.exercise;

/**
 * 编写NotePad子类，继承Computer类，添加特有属性【color】
 */
public class Notepad extends Computer {
    private String color;

    public Notepad(String cpu, int memory, int disk, String color) {
        super(cpu, memory, disk);
        this.color = color;
    }
    public String getColor() {
        return this.color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public void printInfo() {
        System.out.println("Notepad信息=");
        System.out.println(getDetails() + " color=" + this.color);
    }

}
