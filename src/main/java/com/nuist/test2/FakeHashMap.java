package com.nuist.test2;

import java.util.LinkedList;


//手撕青春版hashMap
public class FakeHashMap<K,V> implements FakeMap<K,V>{
    private LinkedList<Entry<K,V>>[] table = new LinkedList[2000];
    //真实的会扩容，为了学习，不扩容，规定2000
    //存放所有的链表的数据 规定数组下标就是hashcode值
    //链表中存放键值对。

    @Override
    public V put(K key, V value) {
        //真实情况 应该是直接调用key的hashcode方法
        //但是因为数组长度固定
        //所以
        int hashCode = key.hashCode() % table.length;

        //判断hashcode的下标是否存在链表
        if(table[hashCode] == null){
            //创建一个链表
            table[hashCode] = new LinkedList<>();
            //说明从未使用过，键值对直接存入
            table[hashCode].add(new Entry<>(key,value));
            return null;
        }else {
            if(!table[hashCode].isEmpty()){
                //需要遍历 判断已有的key是否和当前的put的key重复
                //如果有 则不创建新的Entry 使用 而是使用新值替换旧值 并返回旧值
                //如果没有 则说明这个key没有对应的键值对 直接存入
                for (Entry<K,V> entry : table[hashCode]) {
                    if(entry.getKey().equals(key)){
                        V oldValue = entry.getValue();
                        //说明已经存在了
                        entry.setValue(value);
                        return oldValue;
                    }
                }
                table[hashCode].add(new Entry<>(key,value));
                return null;
            }else{
                table[hashCode].add(new Entry<>(key,value));
                return null;
            }
        }

    }

    @Override
    public V get(K key) {
        int hashCode = key.hashCode() % table.length;
        //判断hashcode的下标是否存在链表
        if(table[hashCode] == null){
            //为空就直接返回 null
            return null;
        }else {
            //不为空则遍历链表 寻找链表中是否有key和当前参数key一样的
            for (Entry<K,V> entry : table[hashCode]) {
                if(entry.getKey().equals(key)){
                    return entry.getValue();
                }
            }
            return null;
        }
    }
}
