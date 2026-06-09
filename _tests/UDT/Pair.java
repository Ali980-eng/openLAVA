package tests.UTest.JUDT;

import JETP.JLite.*;
import JETP.JUDT.JTuples.*;

public class Pair {
    boolean UTest_1() {
        pair_t<Integer> tvalue = new pair_t<>();
        return JTesting.basic(tvalue.get(true), 0);
    }

    boolean UTest_2() {
        pair_t<Integer> tvalue = new pair_t<>();
        return JTesting.basic(tvalue.get(false), 0);
    }

    boolean UTest_3() {
        pair_t<Integer> tvalue = new pair_t<>(88);
        return JTesting.basic(
                tvalue.get(true) == 88 &&
                        tvalue.get(false) == 88,
                true);
    }
}
