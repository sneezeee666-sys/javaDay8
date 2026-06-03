package com.nuist.test6.exc3;

import java.util.Map;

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
        System.out.println(fakeMap.entrySet());
        System.out.println(fakeMap.keySet());
        System.out.println(fakeMap.values());
    }
}
