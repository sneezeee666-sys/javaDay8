package com.nuist.test5;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Collectors;


//lambda表达式的复杂应用
public class TestStudent {
    public static void main(String[] args) {
        //创建集合 集合中存放若干个学生对象
        //从集合中筛选出符合条件的学生对象
        Random random = new Random();
        List<Student> studentList = new ArrayList<>();
        for (int i = 0; i < 100; i++) {
            studentList.add(new Student("stu" + i, random.nextInt(5 + 18), random.nextInt(50) + 150));
        }
//        System.out.println("初始集合为" + studentList);

        //开始筛选年龄大于20,升高高于180的学生
        System.out.println("筛选后的集合为");
        //使用匿名内部类方式
        StudentCheck checker = new StudentCheck() {
            @Override
            public boolean check(Student s) {
                return s.getAge() > 20 && s.getHeight() > 180;
            }
        };
        filter(studentList, checker);

/*        //lambda表达式实现
        filter(studentList,s -> s.getAge() > 20 && s.getHeight() > 180);

        //使用lambda的静态方法引用，将已经定义好的静态方法 作为重写接口的方法内容
        filter(studentList,TestStudent::checkStudent);

        //成员方法也可以引用，但需要提供被引用类的对象(因为成员方法属于对象)
        TestStudent ts = new TestStudent();
        filter(studentList,ts::checkStu);*/

        //也可引用集合泛型类型的成员方法，进行引用
//        filter(studentList,Student::matched);

        //某些接口的方法会返回一个对象
        //可以借用lambda表达式 引用某一个类的构造方法进行对象创建
//        List list1 = getList(() -> new ArrayList<Student>());
        //构造方法在需要使用时也可以进行引用
//        List list2 = getList(ArrayList::new);


        //为什么要用lambda？
        //lambda用于流式计算
        //什么是流式计算？让数据像在流水线上一样 从一道工序，转到另一道工序
        //管道：对流所做的一系列操作都叫做管道
        //管道源 对应的是被遍历的集合
        //中间操作 每一个中间操作 都会返回一个stream流本身 每一个中间操作都只对数据进行筛选
        //结束操作 当结束操作被执行后 流相当于被用完了 无法在被操作
        //结束操作一定是流的最后一个操作（结束操作不会返回流，但是会返回具体类型的数据）

        //常见中间操作
        //1 filter 过滤/筛选
       /* studentList.stream()
                .filter(s -> s.getAge() > 20 && s.getHeight() > 180)
                .filter(s -> s.getHeight() < 190)
                .forEach(System.out::println);*/
        //2 distinct 去重(通过equals方法判断)
        //3 sorted 自然排序(流的泛型类型必须实现Comparable接口)
        //4.sorted(Comparator c) 自定义排序
        //5.limit 截取
        //6.skip 跳过
        //7.map 映射
        //8.mapTo 将流转化为其他类型
        //9 mapToXX 将流转化为其他XX类型
/*        studentList.stream()
                .filter(s -> s.getAge() > 20 && s.getHeight() > 170)
                .distinct()
                .sorted()
                .sorted((s1,s2) -> s1.getHeight()-s2.getHeight())
                .skip(3)
                .limit(3)
                .map(s -> s.getName())
                .forEach(System.out::println);*/

        //常用结束操作
        //forEach 遍历元素 无返回值
        //toArray 转换为一个数组
        //min(Comparator<T> c) 返回最小值
        //max(Comparator<T> c) 获取最大值
        //count 获取流中元素个数
        //findFirst 获取第一个元素
        //findAny 获取任意元素
        //collect 将流中的元素收集到一个集合中
        //isPresent 判断流中是否有元素
        //orElse 获取流中元素，如果流中有元素则返回元素，否则返回默认值
        //get() 获取流中元素，如果流中有元素则返回元素，否则返回null
        //返回身高最矮的学生信息
/*        Student minHeightStu = studentList.stream()
                .filter(s -> s.getAge() > 20 && s.getHeight() > 180)
                .min((s1, s2) -> s1.getHeight() - s2.getHeight())
                .get();
        //获取流中筛选信息的个数
        long count = studentList.stream()
                .filter(s -> s.getAge() > 20 && s.getHeight() > 180)
                .count();
        System.out.println(count);
        //取出流的第一个元素
        Student firstStu = studentList.stream()
                .filter(s -> s.getAge() > 20 && s.getHeight() > 180)
                .findFirst()
                .get();*/
        //使用流式计算方式，将身高第三高的学生姓名获取
/*        String thirdStu = studentList.stream()
                .filter(s -> s.getAge() > 20 && s.getHeight() > 180)
                .sorted((s1, s2) -> s1.getHeight() - s2.getHeight())
                .skip(2)
                .findFirst()
                .get().getName();
        System.out.println(thirdStu);*/

        //流式计算快速遍历多层嵌套集合
        //List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List<List
        //两层嵌套flatmap
/*        List<List<String>> list = List.of(
                List.of("1", "2", "3"),
                List.of("4", "5", "6")
        );*/
        //1直接遍历打印
/*        list.stream()
                .flatMap(List::stream)
                .forEach(System.out::println);*/
        //2将最底层集合中的所有元素收集到一个新的元素中
/*        List<String> result = list.stream()
                .flatMap(List::stream)
//                .collect(Collectors.toList())
                .toList();
        //效果一样
        System.out.println(result);*/

        //三层嵌套flatmap
/*        List<List<List<String>>> list = List.of(
                List.of(List.of("1", "2", "3"), List.of("4", "5", "6")),
                List.of(List.of("7", "8", "9"), List.of("10", "11", "12"))
        );
        list.stream()
                .flatMap(List::stream)
                .flatMap(List::stream)
                .forEach(System.out::println);*/

        //混合嵌套
        List<Map<String,List<String>>> list = List.of(
                Map.of("1", List.of("1", "2", "3"), "2", List.of("4", "5", "6")),
                Map.of("3", List.of("7", "8", "9"), "4", List.of("10", "11", "12"))
        );
        list.stream()
                .flatMap(map -> map.values().stream())
                .flatMap(List::stream)
                .forEach(System.out::println);


    }

    public static List getList(Supplier<List> s) {
        return s.get();
    }


    public boolean checkStu(Student s) {
        return s.getAge() > 20 && s.getHeight() > 180;
    }

    public static boolean checkStudent(Student s) {
        return s.getAge() > 20 && s.getHeight() > 180;
    }

    public static void filter(List<Student> stus, StudentCheck checker) {
        for (Student student : stus) {
            if (checker.check(student)) {
                System.out.println(student);
            }
        }
    }


}
