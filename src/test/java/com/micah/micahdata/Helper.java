package com.micah.micahdata;

import com.micah.micahdata.util.StringUtil;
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

    @Test
    void test3(){
        System.out.println(StringUtil.divideURL("http://localhost:63342/micahdata/static/baidu/test.html?_ijt=ehes85jr9ab88j6msp2a492s4i"));
    }
}
