package org.example;

import java.util.Random;

public class RandomUtil {

    private static Random rand = new Random();

    public static int randInt(int n) {
        int i = rand.nextInt(n);
        if (i > 0){
            return i;
        }
        return i + 1;
    }

    public static boolean nextBoolean() {
        return rand.nextBoolean();
    }
}
