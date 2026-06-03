package com.nuist.test3;

import java.util.List;

public class Test {
    public static void main(String[] args) {
        //准备一系列数字，用于测试节点
        List<Integer> list = List.of(3, 11, 9, 21, 17, 18, 23, 12, 10, 77);
        Node root = new Node();
        for (Integer integer : list) {
            root.add(integer);
        }
        System.out.println(root.getRightSonNode());
        //前序后序中序遍历
        //前序 根左右
        //后序 左右根
        //中序 左根右
        //中序遍历最简单的实现方式是递归
        //用集合的addAll方法完成参数的传递
        System.out.println(root.middleOrder());
        //考虑非递归前中后序遍历实现
        //考虑B+Tree树实现
        //考虑红黑树实现？
        System.out.println(root.middleOrder2());
        System.out.println(root.preOrder2());
        System.out.println(root.postOrder2());
    }
}
