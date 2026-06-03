package com.nuist.test2;

public class Test {
    public static void main(String[] args) {
        FakeMap<String,String> fakeMap = new FakeHashMap<>();
        fakeMap.put("1", "1");
        fakeMap.put("2", "2");
        fakeMap.put("3", "3");
        System.out.println(fakeMap.get("1"));
        System.out.println(fakeMap.put("1","2"));
        System.out.println(fakeMap.get("1"));
        System.out.println(fakeMap.get("4"));
        //Question
        //set和hashmap的关系。 set利用的hashMap的key的特点 （set三个特性）
        //LinkedHashMap和hashmap LinkedHashmap 中存储和读取顺序一致
        //因为底层维护了一个链表来记录存储和读取的顺序

    }
}
