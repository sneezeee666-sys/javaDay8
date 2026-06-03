package com.nuist.test.exc3;

import java.util.Random;

public class StringUtil {
    private final static String STRING_POLL;
    static {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 128; i++) {
            if(Character.isLetterOrDigit( i)){
                sb.append((char) i);
            }
        }
        STRING_POLL = sb.toString();
    }
    public static String getRandomString(int length){
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            sb.append(STRING_POLL.charAt(random.nextInt(26)));
        }
        return sb.toString();
    }
}
