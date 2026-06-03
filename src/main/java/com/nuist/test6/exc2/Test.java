package com.nuist.test6.exc2;

import java.util.List;
import java.util.stream.Collectors;

public class Test {
    public static void main(String[] args) {
        //为什么题目没有初始化users？？？？？
        //还得自己写of
        List<User> users = List.of(
                new User(1, List.of(
                        new Order(List.of(
                                new OrderItem(1, new Product("商品1号", 1, 1)),
                                new OrderItem(2, new Product("商品2号", 2, 2))
                        ))
                )),
                new User(2, List.of(
                        new Order(List.of(
                                new OrderItem(3, new Product("商品3号", 3, 3)),
                                new OrderItem(4, new Product("商品4号", 4, 4))
                        ))
                ))
        );
        //尽力了
        //瞎编的数据

        List<OrderItem> orderItems = users.stream()
                .flatMap(user -> user.getOrders().stream())
                .flatMap(order -> order.getOrderItems().stream())
                .collect(Collectors.toList());
        System.out.println(orderItems);
        //获取所有用户所有订单中所有商品信息

        List<Product> distinctProducts = users.stream()
                .flatMap(user -> user.getOrders().stream())
                .flatMap(order -> order.getOrderItems().stream())
                .map(OrderItem::getProduct)
                .distinct()
                .collect(Collectors.toList());
        //获取product的信息

        //寻找价格第二高的商品信息
        List<Product> products1 = users.stream()
                .flatMap(user -> user.getOrders().stream())
                .flatMap(order -> order.getOrderItems().stream())
                .map(OrderItem::getProduct)
                .sorted((p1, p2) -> p2.getPrice() - p1.getPrice())
                //倒序排序
                .skip(1)
                .limit(1)
                .toList();
        System.out.println("价格第二高的商品是：");
        System.out.println(products1);

        //寻找销量倒数第三低的商品信息
        List<Product> products2 = users.stream()
                .flatMap(user -> user.getOrders().stream())
                .flatMap(order -> order.getOrderItems().stream())
                .map(OrderItem::getProduct)
                .sorted((p1, p2) -> p1.getSales() - p2.getSales())
                .skip(2)
                .limit(1)
                .toList();
        System.out.println("销量倒数第三低的商品是：");
        System.out.println(products2);

    }
}
