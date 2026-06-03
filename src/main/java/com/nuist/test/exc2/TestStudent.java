package com.nuist.test.exc2;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Random;

public class TestStudent {
    public static void main(String[] args) {
        List<Student> studentList1 = new ArrayList<>();
        List<Student> studentList2 = new LinkedList<>();
        Random random = new Random();
        for (int i = 0; i < 100000; i++) {
            Student s = new Student("stu"+i, random.nextInt(83)+18);
            studentList1.add(s);
            studentList2.add(s);
        }
        System.out.println("运行时间1："+calRuntime(studentList1));
        System.out.println("运行时间2："+calRuntime(studentList2));
    }
    public static long calRuntime(List<Student> list){
        long start = System.nanoTime();
        int count = 0;
        for (Student student : list) {
            if(student.getAge() == 22){
                count++;
            }
        }
        System.out.println("找到了"+ count+"个22岁学生");
        return System.nanoTime() - start;
    }
}
