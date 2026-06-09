package lava.std.lite;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * JTesting: Comprehensive Testing Framework
 * Provides testing utilities with state management and detailed reporting.
 */
public class testing {

    /**
     * Test states enumeration
     */
    public enum TestState {
        PENDING("Pending"),
        RUNNING("Running"),
        PASSED("Passed"),
        FAILED("Failed"),
        SKIPPED("Skipped"),
        ERROR("Error");

        public final String displayName;

        TestState(String displayName) {
            this.displayName = displayName;
        }
    }

    /**
     * Test result record with state tracking
     */
    public static class TestResult {
        public String testName;
        public TestState state;
        public boolean result;
        public long executionTimeMs;
        public LocalDateTime timestamp;
        public String errorMessage;
        public int assertionCount;
        public int assertionsPassed;

        public TestResult(String testName) {
            this.testName = testName;
            this.state = TestState.PENDING;
            this.result = false;
            this.executionTimeMs = 0;
            this.timestamp = LocalDateTime.now();
            this.errorMessage = "";
            this.assertionCount = 0;
            this.assertionsPassed = 0;
        }

        @Override
        public String toString() {
            return String.format("[%s] %s | State: %s | Result: %s | Time: %dms | Assertions: %d/%d",
                    timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                    testName, state.displayName, result ? "PASS" : "FAIL",
                    executionTimeMs, assertionsPassed, assertionCount);
        }
    }

    /**
     * Test suite for managing multiple tests
     */
    public static class TestSuite {
        private String suiteName;
        private List<TestResult> testResults = new ArrayList<>();
        private Map<String, TestState> testStates = new HashMap<>();
        private int totalTests = 0;
        private int passedTests = 0;
        private int failedTests = 0;
        private int skippedTests = 0;
        private long totalExecutionTime = 0;

        public TestSuite(String suiteName) {
            this.suiteName = suiteName;
        }

        public void addTest(String testName) {
            TestResult result = new TestResult(testName);
            testResults.add(result);
            testStates.put(testName, TestState.PENDING);
            totalTests++;
        }

        public void setTestState(String testName, TestState state) {
            TestResult result = findTestResult(testName);
            if (result != null) {
                result.state = state;
                testStates.put(testName, state);
            }
        }

        public void setTestResult(String testName, boolean passed, long executionTime, String errorMessage) {
            TestResult result = findTestResult(testName);
            if (result != null) {
                result.result = passed;
                result.executionTimeMs = executionTime;
                result.errorMessage = errorMessage;
                result.state = passed ? TestState.PASSED : TestState.FAILED;
                testStates.put(testName, result.state);

                if (passed)
                    passedTests++;
                else
                    failedTests++;

                totalExecutionTime += executionTime;
            }
        }

        public void skipTest(String testName, String reason) {
            TestResult result = findTestResult(testName);
            if (result != null) {
                result.state = TestState.SKIPPED;
                result.errorMessage = reason;
                testStates.put(testName, TestState.SKIPPED);
                skippedTests++;
            }
        }

        private TestResult findTestResult(String testName) {
            for (TestResult result : testResults) {
                if (result.testName.equals(testName)) {
                    return result;
                }
            }
            return null;
        }

        public TestState getTestState(String testName) {
            return testStates.getOrDefault(testName, TestState.PENDING);
        }

        public double getPassRate() {
            if (totalTests == 0)
                return 0;
            return (passedTests * 100.0) / totalTests;
        }

        public void printReport() {
            System.out.println("\n========================================");
            System.out.println("       TEST SUITE: " + suiteName);
            System.out.println("========================================");

            System.out.println("\n[SUMMARY]");
            System.out.println("Total Tests: " + totalTests);
            System.out.println("Passed: " + passedTests);
            System.out.println("Failed: " + failedTests);
            System.out.println("Skipped: " + skippedTests);
            System.out.printf("Pass Rate: %.2f%%\n", getPassRate());
            System.out.println("Total Execution Time: " + totalExecutionTime + "ms");

            System.out.println("\n[RESULTS]");
            for (TestResult result : testResults) {
                System.out.println(result);
            }

            System.out.println("\n========================================\n");
        }
    }

    public static class test_index {
        public static int function = 1;
        public static int vector = 1;
        public static int basic = 1;
    }

    /**
     * Converts test result to message string.
     */
    public static String test_message(boolean test_result) {
        return test_result ? "Success" : "Failed";
    }

    /**
     * Basic equality test.
     * 
     * @param realvalue actual value
     * @param expvalue  expected value
     * @return true if values are equal
     */
    public static <T> boolean basic(T realvalue, T expvalue) {
        test_index.basic++;
        return realvalue == expvalue;
    }

    /**
     * Basic equality test with detailed output.
     * 
     * @param realvalue   actual value
     * @param expvalue    expected value
     * @param detalis     whether to print details
     * @param seplen      separator length
     * @param white_space number of newlines
     * @param sepch       separator character
     * @return true if values are equal
     */
    public static <T> boolean basic(T realvalue, T expvalue, boolean detalis, int seplen, int white_space,
            char sepch) {
        if (detalis) {
            System.out.println("Details of the test(" + test_index.basic + "): ");
            JIO.print_test(test_index.basic, test_message(realvalue == expvalue));
            JIO.Separator(seplen, sepch);
            System.out.println("Real value: " + realvalue);
            System.out.println("Expected value: " + expvalue);
            JIO.Separator(seplen, sepch);
            JIO.NewLines(white_space);
        }
        test_index.basic++;
        return realvalue == expvalue;
    }

    /**
     * Vector equality test.
     * 
     * @param real_v     actual vector
     * @param expected_v expected vector
     * @return true if vectors are equal
     */
    public static <T> boolean vector(List<T> real_v, List<T> expected_v) {
        if (real_v.isEmpty() || expected_v.isEmpty()) {
            throw new JException.InvalidInput("one or both of the vectors is empty");
        }
        if (real_v.size() != expected_v.size())
            return false;
        boolean result = true;
        for (int i = 0; i < real_v.size(); i++)
            result &= basic(real_v.get(i), expected_v.get(i));
        test_index.vector++;
        return result;
    }

    /**
     * Vector equality test with detailed output.
     */
    public static <T> boolean vector(List<T> real_v, List<T> expected_v, boolean detalis, int seplen,
            int white_space, char sepch) {
        if (real_v.isEmpty() || expected_v.isEmpty()) {
            throw new JException.InvalidInput("one or both of the vectors is empty");
        }
        System.out.print("\nVector test(" + test_index.vector + "): ");
        if (real_v.size() != expected_v.size()) {
            System.out.println(test_message(false));
            return false;
        }
        boolean result = true;
        for (int i = 0; i < real_v.size(); i++) {
            result &= basic(real_v.get(i), expected_v.get(i), detalis, seplen, white_space, sepch);
        }
        System.out.println("Overall result: " + test_message(result));
        test_index.vector++;
        return result;
    }

    /**
     * 2D vector equality test.
     */
    public static <T> boolean vector_2d(List<List<T>> real_2dv, List<List<T>> expected_2dv) {
        if (real_2dv.isEmpty() || expected_2dv.isEmpty()) {
            throw new JException.InvalidInput("one or both of the vectors is empty");
        }
        if (real_2dv.size() != expected_2dv.size()) {
            return false;
        }
        boolean result = true;
        for (int i = 0; i < real_2dv.size(); i++) {
            result &= vector(real_2dv.get(i), expected_2dv.get(i));
        }
        return result;
    }

    /**
     * 2D vector equality test with detailed output.
     */
    public static <T> boolean vector_2d(List<List<T>> real_2dv, List<List<T>> expected_2dv, boolean detalis,
            int seplen, int white_space, char sepch) {
        if (real_2dv.isEmpty() || expected_2dv.isEmpty()) {
            throw new JException.InvalidInput("one or both of the vectors is empty");
        }
        System.out.print("\n2D Vector test(" + test_index.vector + "): ");
        if (real_2dv.size() != expected_2dv.size()) {
            System.out.println(test_message(false));
            return false;
        }
        boolean result = true;
        for (int i = 0; i < real_2dv.size(); i++) {
            result &= vector(real_2dv.get(i), expected_2dv.get(i), detalis, seplen, white_space, sepch);
        }
        System.out.println("Overall result: " + test_message(result));
        test_index.vector++;
        return result;
    }

    /**
     * 3D vector equality test.
     */
    public static <T> boolean vector_3d(List<List<List<T>>> real_3dv, List<List<List<T>>> expected_3dv) {
        if (real_3dv.isEmpty() || expected_3dv.isEmpty()) {
            throw new JException.InvalidInput("one or both of the vectors is empty");
        }
        if (real_3dv.size() != expected_3dv.size()) {
            return false;
        }
        boolean result = true;
        for (int i = 0; i < real_3dv.size(); i++) {
            result &= vector_2d(real_3dv.get(i), expected_3dv.get(i));
        }
        return result;
    }

    /**
     * 3D vector equality test with detailed output.
     */
    public static <T> boolean vector_3d(List<List<List<T>>> real_3dv, List<List<List<T>>> expected_3dv,
            boolean detalis, int seplen, int white_space, char sepch) {
        if (real_3dv.isEmpty() || expected_3dv.isEmpty()) {
            throw new JException.InvalidInput("one or both of the vectors is empty");
        }
        System.out.print("\n3D Vector test(" + test_index.vector + "): ");
        if (real_3dv.size() != expected_3dv.size()) {
            System.out.println(test_message(false));
            return false;
        }
        boolean result = true;
        for (int i = 0; i < real_3dv.size(); i++) {
            result &= vector_2d(real_3dv.get(i), expected_3dv.get(i), detalis, seplen, white_space, sepch);
        }
        System.out.println("Overall result: " + test_message(result));
        test_index.vector++;
        return result;
    }

    /**
     * Resets all test indices.
     */
    public static void reset_index() {
        test_index.basic = 1;
        test_index.vector = 1;
        test_index.function = 1;
    }

    /**
     * Resets basic test index.
     */
    public static void reset_basic_index() {
        test_index.basic = 1;
    }

    /**
     * Resets vector test index.
     */
    public static void reset_vector_index() {
        test_index.vector = 1;
    }

    /**
     * Resets function test index.
     */
    public static void reset_function_index() {
        test_index.function = 1;
    }
}