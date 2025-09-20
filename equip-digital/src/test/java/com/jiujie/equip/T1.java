package com.jiujie.equip;

import org.apache.commons.lang3.time.DateUtils;
import org.junit.jupiter.api.Test;

import java.util.Date;

public class T1 {



    @Test
    public void test() {
        Date yesterday = DateUtils.addDays(new Date(),-1);
        System.out.println(yesterday);
    }
}
