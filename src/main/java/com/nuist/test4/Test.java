package com.nuist.test4;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

public class Test {
    public static void main(String[] args) {
        //匿名内部类  本质是实现类的简写
        List<Product> list = new ArrayList<>();
        Random r = new Random();
        for (int i = 0; i < 100; i++){
            list.add(new Product("商品" + i, r.nextInt(100)+100,r.nextInt(1000)));
        }
        //排序
/*        Comparator<Product> c = new ProductPriceAscComparator();
        list.sort(c);
        for (Product product : list){
            System.out.println(product);
        }*/

        //用匿名内部类方式，创建指定接口的实现类对象
        //在很多场景中，我们需要的是指定接口的实现类对象，而并不关心实现类是什么。
        /*Comparator<Product> c = new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                if(o1.getPrice() > o2.getPrice()){
                    return 1;
                }else if(o1.getPrice() < o2.getPrice()){
                    return -1;
                }else {
                    return 0;
                }
            }
        };*/


        //函数式接口//lambda表达式
        //由匿名内部类延伸为lambda表达式
        //函数式接口是lambda表达式的前提
        //核心思想：将方法当作参数进行传递
        //lambda只需要提供重写的方法方法内容 不需要提供匿名内部类中所包含的：成员变量，构造方法，成员方法，方法参数类型，返回值类型

/*
        Comparator<Product> c = (o1, o2) -> (int)(o1.getPrice() - o2.getPrice());


        list.sort(c);
        for (Product product : list){
            System.out.println(product);
        }
        System.out.println(c.getClass().getName());
        //com.nuist.test4.Test$1

*/

        //（参数） -> （表达式）
        //参数类型不需要声明 可以有jvm编译器进行推断得出
        //当只有一个参数类型 括号可以忽略
        //-> 符号代表着 “被用于”的意思
        //表达式 可以是表达式或者代码块 是函数式接口中的方法实现内容
        //代码可以返回一个值或者什么都不返回 代码块等价于方法的方法体
        //（）->2 //无参方法返回一个值2
        //x -> x+1
        //(x,y)->x+y
        //(int x,int y)->x+y
        //(s) -> System.out.println(s);



        //流式计算（stream） 和应用parallelStream


    }
}











































