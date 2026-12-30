package tests;

import lava.lite;
import lava.lite.testing.TestSuite;
import lava.msl;
import lava.udt;

public final class LavaTests {
    private static final TestSuite SUITE = new TestSuite("Lava Java tests");

    private LavaTests() {
    }

    public static void main(String[] args) {
        runTest("Built-in test framework", LavaTests::testFramework);
        runTest("Bit flag sets", LavaTests::testBitFlags);
        runTest("Dynamic values", LavaTests::testDynamicValues);
        runTest("Math expressions", LavaTests::testMathExpressions);
        runTest("Cartesian vectors", LavaTests::testCartesianVectors);
        runTest("8086 register operations", LavaTests::testRegisterOperations);

        SUITE.printReport();
        if (SUITE.getPassRate() != 100.0) {
            System.exit(1);
        }
    }

    private static void testFramework() {
        assertTrue("boolean assertions use the built-in framework", true);
        TestSuite frameworkSuite = new TestSuite("framework behavior");
        frameworkSuite.addTest("completed test");
        frameworkSuite.setTestResult("completed test", true, 0, "");
        assertEquals("completed test state", lite.testing.TestState.PASSED,
                frameworkSuite.getTestState("completed test"));
        assertEquals("pass rate", 100.0, frameworkSuite.getPassRate());
    }

    private static void testBitFlags() {
        udt.BFS.BFS_8 flags = new udt.BFS.BFS_8();
        flags.set(0);
        flags.set(7);
        assertTrue("lowest bit is set", flags.get(0));
        assertTrue("highest bit is set", flags.get(7));
        assertEquals("8-bit rendering", "10000001", flags.toString());
        flags.reset(0);
        assertEquals("reset one bit", "10000000", flags.toString());

        udt.BFS.BFS_16 wideFlags = new udt.BFS.BFS_16((short) 0x8001);
        assertTrue("16-bit highest bit", wideFlags.get(15));
        assertTrue("16-bit lowest bit", wideFlags.get(0));
        assertEquals("16-bit round-trip", (long) (short) 0x8001, (long) wideFlags.get());
    }

    private static void testDynamicValues() {
        udt.dynamic value = new udt.dynamic(10);
        assertTrue("integer type", value.is_int());
        value.add(5.5);
        assertEquals("numeric addition", 15.5, value.get());

        udt.dynamic copy = new udt.dynamic(value);
        copy.multiply(2);
        assertEquals("copy can be changed independently", 31.0, copy.get());
        assertEquals("original stays unchanged", 15.5, value.get());
    }

    private static void testMathExpressions() {
        assertEquals("operator precedence", 14.0, msl.math.evaluate("2 + 3 * 4"));
        assertEquals("parentheses", 20.0, msl.math.evaluate("(2 + 3) * 4"));
        assertEquals("unary and power operators", -8.0, msl.math.evaluate("-2^3"));
        assertThrows("division by zero", ArithmeticException.class,
                () -> msl.math.evaluate("1 / 0"));
    }

    private static void testCartesianVectors() {
        msl.statics.CartesianVector vector = new msl.statics.CartesianVector(3.0, 4.0, 0.0);
        assertEquals("i component", 3.0, vector.get('i'));
        assertEquals("vector magnitude", 5.0, vector.Magnitude());
        assertEquals("vector dimension", "2D", vector.Component());

        vector.add(2.0, 'i');
        assertEquals("component addition", 5.0, vector.get('i'));
        assertEquals("copy is independent", 5.0,
                vector.get_copy().get('i'));
    }

    private static void testRegisterOperations() {
        msl.emulator.eum8086 cpu = new msl.emulator.eum8086();
        cpu.mov(msl.emulator.Ax, (short) 12);
        cpu.add(msl.emulator.Ax, (byte) 3);
        assertEquals("register addition", 15L, (long) cpu.get(msl.emulator.Ax));

        cpu.inc(msl.emulator.Ax);
        assertEquals("register increment", 16L, (long) cpu.get(msl.emulator.Ax));
        cpu.dec(msl.emulator.Ax);
        assertEquals("register decrement", 15L, (long) cpu.get(msl.emulator.Ax));
    }

    private static void runTest(String name, Runnable test) {
        SUITE.addTest(name);
        SUITE.setTestState(name, lite.testing.TestState.RUNNING);
        long start = System.nanoTime();
        try {
            test.run();
            SUITE.setTestResult(name, true, elapsedMilliseconds(start), "");
        } catch (AssertionError | RuntimeException failure) {
            SUITE.setTestResult(name, false, elapsedMilliseconds(start), failure.getMessage());
            System.err.println("FAILED: " + name + " - " + failure.getMessage());
        }
    }

    private static void assertTrue(String message, boolean condition) {
        if (!lite.testing.basic(Boolean.valueOf(condition), Boolean.TRUE)) {
            throw new AssertionError(message);
        }
    }

    private static void assertEquals(String message, long actual, long expected) {
        assertTrue(message + " (expected " + expected + ", got " + actual + ")",
                actual == expected);
    }

    private static void assertEquals(String message, double actual, double expected) {
        assertTrue(message + " (expected " + expected + ", got " + actual + ")",
                Math.abs(actual - expected) < 1e-9);
    }

    private static void assertEquals(String message, Object actual, Object expected) {
        assertTrue(message + " (expected " + expected + ", got " + actual + ")",
                java.util.Objects.equals(actual, expected));
    }

    private static void assertThrows(String message, Class<? extends RuntimeException> expectedType,
            Runnable operation) {
        try {
            operation.run();
        } catch (RuntimeException failure) {
            if (expectedType.isInstance(failure)) {
                assertTrue(message, true);
                return;
            }
            throw new AssertionError(message + " (expected " + expectedType.getSimpleName()
                    + ", got " + failure.getClass().getSimpleName() + ")", failure);
        }
        throw new AssertionError(message + " (expected " + expectedType.getSimpleName() + ")");
    }

    private static long elapsedMilliseconds(long startNanos) {
        return (System.nanoTime() - startNanos) / 1_000_000;
    }
}
