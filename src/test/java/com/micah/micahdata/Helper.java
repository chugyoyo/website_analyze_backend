package com.micah.micahdata;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Helper {
    @Test
    void test1() {
        for (int i = 0; i < 365; i++) {
            System.out.println((int) (10000 * Math.random()) + ",");
        }
    }

    @Test
    void test2(){
        long nowMillis = System.currentTimeMillis();
        System.out.println(nowMillis);
    }
}
