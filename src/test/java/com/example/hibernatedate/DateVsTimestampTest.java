package com.example.hibernatedate;

import org.junit.jupiter.api.Test;

import java.sql.Timestamp;
import java.util.Arrays;
import java.util.Date;

class DateVsTimestampTest {
    @Test
    void testWithZeros() {
        Date d = new Date(1000L);

        Timestamp t1 = new Timestamp(1000L);
        Timestamp t2 = new Timestamp(1000L);

        boolean[] vals = new boolean[]{
                d.equals(t1),
                d.equals(t2),
                t1.equals(t2)
        };
        System.out.println(Arrays.toString(vals));

        t1.setNanos(100);
        t2.setNanos(200);

        vals = new boolean[]{
                d.equals(t1),
                d.equals(t2),
                t1.equals(t2)
        };
        System.out.println(Arrays.toString(vals));
    }
}
