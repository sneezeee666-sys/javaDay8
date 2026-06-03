package com.nuist.test.exc3;

import java.util.HashSet;

public class TestSet {
    public static void main(String[] args) {
        String[] strs = new String[100];
        for (int i = 0; i < strs.length; i++) {
            strs[i] = StringUtil.getRandomString(2);
        }
        HashSet< String> set = new HashSet<>();
        int count = 0;
        for (String str : strs) {
            if(!set.add(str)){
                count++;
            }
        }
        System.out.println("重复的个数："+count);
    }
}
