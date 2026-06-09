package tests.UTest.JUDT;

import java.lang.String;
import java.lang.StringBuilder;

import JETP.JLite.*;
import JETP.JUDT.JRandom;

public class Random {
    public static void main(String[] args) {
        JRandom r = new JRandom("&&8=");
        JIO.NewLines(4);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 10; i++) {
            sb.append(r.generate_char());
        }
        System.out.println(sb.toString());
        return;
    }
}
