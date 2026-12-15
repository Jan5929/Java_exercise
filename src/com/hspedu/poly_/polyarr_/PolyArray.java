package com.hspedu.poly_.polyarr_;
/**
 * 数组的定义类型为父类型，里面保存的实际元素类型为子类型。
 */
public class PolyArray {
    public static void main(String[] args) {
        Person[] person = new Person[5];
        person[0] = new Person("jack", 20);
        person[1] = new Student("mary", 18, 100);
        person[2] = new Student("smith", 19, 30.1);
        person[3] = new Teacher("scott", 30, 20000);
        person[4] = new Teacher("king", 50, 30000);

        // 循环遍历多态数组，调用say
        for (int i = 0; i < person.length ; i++) {
            // person[i] 编译类型是 Person. 运行类型是根据实际情况JVM来判断;
            System.out.println(person[i].say());
            // 类型 `Person` 上没有方法 `teach`
//            person[i].teach();\
            if (person[i] instanceof Student) {
                Student student = (Student)person[i];
                student.study();
                continue;
            }

            if (person[i] instanceof Teacher) {
                Teacher teacher = (Teacher)person[i];
                teacher.teach();
            }
        }
    }
    
}
