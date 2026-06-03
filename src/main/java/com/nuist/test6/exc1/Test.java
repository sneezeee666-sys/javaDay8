package com.nuist.test6.exc1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Test {
    public static void main(String[] args) {
        Random random = new Random();
        List<Product> productList = new ArrayList<>();
        for(int i = 0; i < 100; i++){
            productList.add(new Product(i,"Product"+i+"号",random.nextInt(1000), random.nextInt(1000)));
        }
        productList.stream()
                .filter(p -> p.getPrice() >= 200 && p.getPrice() <= 300)
                //筛选价格区间
                .sorted((p1, p2) -> p2.getPrice() - p1.getPrice())
                .skip(2)
                .limit(4)
                .map(p -> p.getSales())
//                仅获取销量信息
                .forEach(System.out::println);
    }
}
