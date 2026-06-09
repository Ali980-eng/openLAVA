package tests.UTest.JUDT;

import java.util.Vector;

import JETP.JLite.*;
import JETP.JUDT.JBFS.*;

public class BFS {
    // public static
    public static boolean UTest_1() {
        BFS_8 tvalue = new BFS_8();
        return JTesting.basic(tvalue.get(), 255);
    }

    public static boolean UTest_2() {
        BFS_8 tvalue = new BFS_8((byte) 100);
        return JTesting.basic(tvalue.get(), 100);
    }

    public static boolean UTest_3() {
        BFS_8 tvalue_1 = new BFS_8((byte) 88);
        BFS_8 tvalue_2 = new BFS_8(tvalue_1);
        return JTesting.basic(tvalue_1.get(), tvalue_2.get());
    }

    public static boolean UTest_4() {
        BFS_8 tvalue = new BFS_8();
        tvalue.set((byte) 88);
        return JTesting.basic(tvalue.get(), 88);
    }

    public static boolean UTest_5() {
        BFS_8 tvalue = new BFS_8();
        tvalue.set(5);
        return JTesting.basic(tvalue.get(5), true);
    }

    public static boolean UTest_6() {
        BFS_8 tvalue = new BFS_8();
        tvalue.set(5);
        return JTesting.basic(tvalue.get(2), false);
    }

    public static boolean UTest_7() {
        BFS_8 tvalue = new BFS_8((byte) 19);
        tvalue.reset();
        return JTesting.basic(tvalue.get(), 0);
    }

    public static boolean UTest_8() {
        BFS_8 tvalue = new BFS_8();
        tvalue.set(7);
        tvalue.reset(7);
        return JTesting.basic(tvalue.get(7), false);
    }

    public static boolean UTest_9() {
        BFS_8 tvalue = new BFS_8();
        tvalue.set(7);
        tvalue.set(5);
        tvalue.reset(5);
        return JTesting.basic(tvalue.get(7), true);
    }

    public static boolean UTest_10() {
        BFS_8 tvalue = new BFS_8();
        return JTesting.basic(tvalue.size_byte(), 1);
    }

    public static boolean UTest_11() {
        BFS_8 tvalue = new BFS_8(6);
        String result = "01000000";
        return result.equals(tvalue.toString());
    }

    public static boolean UTest_12() {
        BFS_8 tvalue = new BFS_8();
        Vector<Boolean> vb = new Vector<Boolean>();
        tvalue.set(2);
        tvalue.set(7);
        for (int i = 7; i >= 0; i++) {
            if (i == 2 || i == 7) {
                vb.add(true);
            } else {
                vb.add(false);
            }
        }
        return vb.equals(tvalue.toVector());
    }

    public static boolean UTest_13() {
        BFS_16 tvalue = new BFS_16();
        tvalue.set(5);
        return tvalue.get(5) == true;
    }

    public static boolean UTest_14() {
        BFS_16 tvalue = new BFS_16();
        tvalue.set(7);
        return tvalue.get(6) == false;
    }

    public static boolean UTest_15() {
        BFS_16 tvalue = new BFS_16();
        tvalue.set((short) (2846));
        return tvalue.get() == 2846;
    }

    public static boolean UTest_16() {
        BFS_16 tvalue = new BFS_16((short) 8800);
        return tvalue.get() == 8800;
    }

    public static boolean UTest_17() {
        BFS_16 tv1 = new BFS_16((short) 7877);
        BFS_16 tv2 = new BFS_16(tv1);
        return tv1.equals(tv2);
    }

    public static boolean UTest_18() {
        BFS_8 tv1 = new BFS_8((byte) 200);
        BFS_16 tv2 = new BFS_16(tv1);
        return tv2.equals(tv1);
    }

    public static boolean UTest_19() {
        BFS_8 tv1 = new BFS_8((byte) 77);
        BFS_8 tv2 = new BFS_8((byte) 88);
        BFS_16 tv3 = new BFS_16(tv1, tv2);
        return tv3.equals(tv1, tv2);
    }

    public static boolean UTest_20() {
        BFS_16 tvalue = new BFS_16();
        tvalue.set(12);
        return tvalue.get(12);
    }

    public static boolean UTest_21() {
        BFS_16 tvalue = new BFS_16();
        tvalue.set((short) 7700);
        return tvalue.equals((short) 7700);
    }

    public static boolean UTest_22() {
        return true;
    }
}
