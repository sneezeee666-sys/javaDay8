/*
1.   定义商品类 id name price sales

   先筛选商品价格在 200-300之间的商品 对这些商品按照价格进行降序排序

 获取这这些商品中 价格第3到第6高的商品的销量信息

2.流式计算
   // User Order OrderItem Product
        /*@Data
        * class User{
		*  private int id;
        *  private List<Order> orders;
        * }
        * class Order{
        *  private List<>OrderItem> orderItems;
        * }
		* class OrderItem{
		* private int count;
		* private Product product;
		*}
        * class Product{
		* private String name;
		* private int price;
		* private int sales;
		*}
        * List<OrderItem> orderItems = users.stream()
        * .flatMap(user -> user.getOrders().stream())
        * .flatMap(order-> order.getOrderItems().stream())
        * .collect(Collectors.toList());
        * */
//利用流式计算 找到所有用户的所有订单中 价格第二高的商品信息和销量倒数第三低的商品信息
//
//3.给我们的FakeMap 新增isEmpty() size() entrySet() keySet() values()方法 具体的方法参数和返回值参考Map接口
//
//给出具体实现
//
//4.牛客网 java100题
//
//5.力扣 算法五题(这周少点 后面越来越难)
//
//6.部分单独要求过的同学做额外拓展
