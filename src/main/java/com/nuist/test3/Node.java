package com.nuist.test3;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Node<E extends Comparable> {
    private E value;
    private Node<E> leftSonNode;
    private Node<E> rightSonNode;

    public Node(E v) {
        this.value = v;
    }

    public void add(E v) {
        //如果当前节点没有值，则把值存入到当前节点中
        if (value == null) {
            value = v;
        } else {
            if (v.compareTo(value) <= 0) {
                //如果传入的v比当前节点的value小
                //则应该把v放在当前节点的左子树中
                if (leftSonNode == null) {
                    leftSonNode = new Node<>(v);
                }else {
                    leftSonNode.add(v);
                }
            } else {
                //如果传入的v比当前节点的value大
                //则应该把v放在当前节点的右子树中
                if (rightSonNode == null) {
                    rightSonNode = new Node<>(v);
                }
                else{
                    rightSonNode.add(v);
                }
            }

        }
    }
    //中序遍历(递归调用版)
    public List<E> middleOrder(){
        List<E> values = new ArrayList<>();
        // 如果左子节点不为空 则递归调用左子节点 并将左子节点的值加入到values中
        if(leftSonNode != null){
            values.addAll(leftSonNode.middleOrder());
        }
        //当前节点
        values.add(value);
        //遍历右子节点
        //如果右子节点不为空 则递归调用右子节点
        if(rightSonNode != null){
            values.addAll(rightSonNode.middleOrder());
        }
        return values;
    }

    //二叉树中序遍历（使用非递归版本）
    public List<E> middleOrder2(){
        List<E> values = new ArrayList<>();
        Node<E> cur = this;
        while (cur != null){
            if(cur.leftSonNode == null){
                //左子树是空的就直接添加自己。
                values.add(cur.value);
                cur = cur.rightSonNode;
                //添加完当前节点，就进入下一轮循环
                //为什么用rightSonNode可以访问左边节点的根节点？
                //是因为我们维护了一个指向前驱节点和根节点的指针箭头
            }else {
                //定义个前驱节点，也就是左子树的最右节点
                Node<E> prev = cur.leftSonNode;
                //去找到左子树的最右节点（也就是前驱节点）
                while (prev.rightSonNode != null && prev.rightSonNode != cur){
                    prev = prev.rightSonNode;
                }
                //这样就找到了这个最右节点，然后
                if(prev.rightSonNode == null){
                    prev.rightSonNode = cur;
                    //（维护指针箭头来了）把最右节点的右指针指向之前的root，也就是cur
                    cur = cur.leftSonNode;
                }else{
                    //如果，最右节点的右指针指向了当前节点，则说明最右节点已经访问过了
                    //也就是说，左子树已经被访问遍了
                    //那么就可以访问当前的节点了
                    prev.rightSonNode = null;
                    //顺便删除自己刚刚添加的指针箭头
                    values.add(cur.value);
                    cur = cur.rightSonNode;
                }
            }
        }
        return values;
    }
    //二叉树的前序遍历（使用非递归版本）
    public List<E> preOrder2(){
        List<E> values = new ArrayList<>();
        Node<E> cur = this;
        while (cur != null){
            if(cur.leftSonNode == null){
                //如果左子树是空的，则直接访问右子树,并且输出根节点
                values.add(cur.value);
                cur = cur.rightSonNode;
            }else {
                Node<E> prev = cur.leftSonNode;
                while (prev.rightSonNode != null && prev.rightSonNode != cur){
                    prev = prev.rightSonNode;
                }
                //跟之前一样去找那个左子树的最右节点，前驱节点
                if(prev.rightSonNode == null){
                    prev.rightSonNode = cur;
                    //建立连接
                    //直接访问当前节点（和中序遍历不一样）
                    values.add(cur.value);
                    cur = cur.leftSonNode;
                }else {
                    prev.rightSonNode = null;
                    //删除指针连接
                    cur = cur.rightSonNode;
                }
            }
        }
        return values;
    }
    //二叉树后序遍历（使用非递归版本）
    public List<E> postOrder2(){
        List<E> values = new ArrayList<>();
        Node<E> cur = this;
        while (cur != null){
            //其他的和前序一样，把left改成right，模拟一个根-右-左的顺序
            if(cur.rightSonNode == null){
                values.add(cur.value);
                cur = cur.leftSonNode;
            }else {
                Node<E> prev = cur.rightSonNode;
                while (prev.leftSonNode != null && prev.leftSonNode != cur){
                    prev = prev.leftSonNode;
                }
                if(prev.leftSonNode == null){
                    prev.leftSonNode = cur;
                    values.add(cur.value);
                    cur = cur.rightSonNode;
                }else {
                    prev.leftSonNode = null;
                    cur = cur.leftSonNode;
                }
            }
        }
        //最后反转就是左-右-根的顺序了
        Collections.reverse(values);
        return values;
    }


}
