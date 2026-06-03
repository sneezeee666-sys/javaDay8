package com.nuist.test5;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student implements Comparable<Student>{
    private String name;
    private int age;
    private int height;



    @Override
    public int compareTo(Student o) {
        return this.age - o.age;
    }
    public boolean matched(){
        return age > 20 && height > 180;
    }
}
