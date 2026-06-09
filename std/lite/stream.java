package lava.std.lite;

import java.util.LinkedList;
import java.util.Queue;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import metaClass.jlite.testing.test_index;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

/**
 * JStream: I/O Stream Management System
 * Provides specialized streams for testing and data processing.
 */
public class stream {
    public static class BStream {
        private Queue<Boolean> BS = new LinkedList<Boolean>();

        public void in(boolean value) {
            BS.add(value);
        }

        public boolean out() {
            if (BS.poll() == null) {
                throw new IllegalStateException("The stream is empty.");
            }
            return BS.poll();
        }

        public void clear() {
            BS.clear();
        }
    }

    /**
     * TStream: Test Stream with comprehensive error tracking
     * Tracks test results, errors, and provides detailed reporting.
     */
    public static class TStream {

        /**
         * Inner class to store detailed error information
         */
        public static class ErrorRecord {
            public int errorIndex;
            public String testName;
            public boolean result;
            public boolean isVectorType;
            public LocalDateTime timestamp;
            public String errorMessage;

            public ErrorRecord(int errorIndex, String testName, boolean result,
                    boolean isVectorType, String errorMessage) {
                this.errorIndex = errorIndex;
                this.testName = testName;
                this.result = result;
                this.isVectorType = isVectorType;
                this.timestamp = LocalDateTime.now();
                this.errorMessage = errorMessage;
            }

            @Override
            public String toString() {
                return String.format(
                        "[%s] Test: %s | Index: %d | Result: %s | Type: %s | Message: %s",
                        timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                        testName, errorIndex, result,
                        isVectorType ? "Vector" : "Basic", errorMessage);
            }
        }

        private Map<Integer, String> FileIndex = new HashMap<>();
        private Queue<Boolean> Data = new LinkedList<>();
        private List<Boolean> BasidType = new ArrayList<>();
        private Map<Integer, Boolean> Error = new HashMap<>();

        // Enhanced error tracking
        private List<ErrorRecord> ErrorHistory = new ArrayList<>();
        private Map<String, Integer> TestNameIndex = new HashMap<>();
        private Map<String, Boolean> TestResults = new HashMap<>();
        private int totalTests = 0;
        private int passedTests = 0;
        private int failedTests = 0;

        public TStream() {
        }

        public TStream(int EndTest, String FileName) {
            FileIndex.put(EndTest, FileName);
        }

        public void set(int EndTest, String FileName) {
            FileIndex.put(EndTest, FileName);
        }

        /**
         * Records a test result with error tracking.
         * 
         * @param input  test result (true = passed, false = failed)
         * @param VBasid test type (true = vector, false = basic)
         */
        public void in(boolean input, boolean VBasid) {
            in(input, VBasid, "");
        }

        /**
         * Records a test result with error tracking and message.
         * 
         * @param input    test result (true = passed, false = failed)
         * @param VBasid   test type (true = vector, false = basic)
         * @param testName descriptive test name
         */
        public void in(boolean input, boolean VBasid, String testName) {
            in(input, VBasid, testName, "");
        }

        /**
         * Records a test result with comprehensive error information.
         * 
         * @param input        test result (true = passed, false = failed)
         * @param VBasid       test type (true = vector, false = basic)
         * @param testName     descriptive test name
         * @param errorMessage detailed error message if test failed
         */
        public void in(boolean input, boolean VBasid, String testName, String errorMessage) {
            Data.offer(input);
            totalTests++;

            // Update counters
            if (input) {
                passedTests++;
            } else {
                failedTests++;
            }

            // Register test result
            if (!testName.isEmpty()) {
                TestResults.put(testName, input);
                TestNameIndex.put(testName, totalTests - 1);
            }

            // Record errors
            if (!input) {
                int errorIdx = VBasid ? test_index.vector : test_index.basic;
                Error.put(errorIdx, input);
                BasidType.add(VBasid);

                // Create detailed error record
                String finalMessage = errorMessage.isEmpty() ? (VBasid ? "Vector test failed" : "Basic test failed")
                        : errorMessage;

                ErrorRecord record = new ErrorRecord(
                        errorIdx,
                        testName.isEmpty() ? "Test_" + totalTests : testName,
                        input,
                        VBasid,
                        finalMessage);
                ErrorHistory.add(record);
            }
        }

        public boolean out() {
            Boolean output = Data.poll();
            if (output == null) {
                throw new IllegalStateException("The stream is empty.");
            }
            return output;
        }

        public Boolean check_value(int index) {
            return Error.get(index);
        }

        public boolean check_test_type(int index) {
            return BasidType.get(index);
        }

        public boolean result() {
            boolean result = true;
            for (Boolean value : Data) {
                result &= value;
            }
            return result;
        }

        public String FileName(int EndTest) {
            return FileIndex.get(EndTest);
        }

        /**
         * Gets the number of total tests recorded.
         */
        public int getTotalTests() {
            return totalTests;
        }

        /**
         * Gets the number of passed tests.
         */
        public int getPassedTests() {
            return passedTests;
        }

        /**
         * Gets the number of failed tests.
         */
        public int getFailedTests() {
            return failedTests;
        }

        /**
         * Gets the success rate as percentage.
         */
        public double getSuccessRate() {
            if (totalTests == 0)
                return 0;
            return (passedTests * 100.0) / totalTests;
        }

        /**
         * Gets detailed error history.
         */
        public List<ErrorRecord> getErrorHistory() {
            return new ArrayList<>(ErrorHistory);
        }

        /**
         * Gets result for a specific test by name.
         */
        public boolean getTestResult(String testName) {
            Boolean result = TestResults.get(testName);
            if (result == null) {
                throw new IllegalArgumentException("Test not found: " + testName);
            }
            return result;
        }

        /**
         * Gets count of errors by type.
         */
        public int getErrorCount(boolean isVectorType) {
            int count = 0;
            for (ErrorRecord record : ErrorHistory) {
                if (record.isVectorType == isVectorType) {
                    count++;
                }
            }
            return count;
        }

        /**
         * Prints comprehensive error report.
         */
        public void print_error() {
            System.out.println("\n========================================");
            System.out.println("       ERROR TRACKING REPORT");
            System.out.println("========================================");

            // Summary statistics
            System.out.println("\n[STATISTICS]");
            System.out.println("Total Tests: " + totalTests);
            System.out.println("Passed: " + passedTests);
            System.out.println("Failed: " + failedTests);
            System.out.printf("Success Rate: %.2f%%\n", getSuccessRate());
            System.out.println("Basic Test Errors: " + getErrorCount(false));
            System.out.println("Vector Test Errors: " + getErrorCount(true));

            // Error details
            if (ErrorHistory.isEmpty()) {
                System.out.println("\n[STATUS] No errors recorded.");
            } else {
                System.out.println("\n[ERROR DETAILS]");
                for (int i = 0; i < ErrorHistory.size(); i++) {
                    ErrorRecord record = ErrorHistory.get(i);
                    System.out.printf("[%d] %s\n", i + 1, record);
                }
            }

            System.out.println("\n========================================\n");
        }

        /**
         * Prints concise error summary.
         */
        public void print_summary() {
            System.out.println("\n--- Quick Summary ---");
            System.out.println("Tests: " + totalTests + " | Pass: " + passedTests +
                    " | Fail: " + failedTests +
                    String.format(" | Rate: %.1f%%", getSuccessRate()));
            if (!ErrorHistory.isEmpty()) {
                System.out.println("Errors: " + ErrorHistory.size());
            }
            System.out.println();
        }

        /**
         * Clears all test records and resets counters.
         */
        public void reset() {
            Data.clear();
            BasidType.clear();
            Error.clear();
            ErrorHistory.clear();
            TestNameIndex.clear();
            TestResults.clear();
            totalTests = 0;
            passedTests = 0;
            failedTests = 0;
        }
    }
}
