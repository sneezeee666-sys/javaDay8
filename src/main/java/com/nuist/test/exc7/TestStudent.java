package com.nuist.test.exc7;

import java.util.*;

public class TestStudent {
    public static void main(String[] args) {
        Map<Integer, List<Student>> studentMap = new HashMap<>();
        Random r = new Random();
        List<Student> studentList = new ArrayList<>();
        for (int i = 0; i < 1000000; i++){
            studentList.add(new Student("stu"+i, r.nextInt(1000)));
        }
        for (Student student : studentList) {
            if(studentMap.containsKey(student.getClassNo())){
                studentMap.put(student.getClassNo(),new ArrayList<Student>());
            }
            studentMap.get(student.getClassNo()).add(student);
        }
        System.out.println(studentMap.get(666).size());
    }
}
