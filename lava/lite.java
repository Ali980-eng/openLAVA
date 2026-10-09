package lava;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Vector;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;

public class lite {
        
    public class io {

        // ANSI Color codes for terminal output
        public static final String RESET = "\u001B[0m";
        public static final String RED = "\u001B[31m";
        public static final String GREEN = "\u001B[32m";
        public static final String YELLOW = "\u001B[33m";
        public static final String BLUE = "\u001B[34m";
        public static final String CYAN = "\u001B[36m";
        public static final String BOLD = "\u001B[1m";

        /**
         * Prints the specified number of blank lines to console.
         * Negative values are converted to their absolute value.
         * 
         * @param n number of newlines to print (ignores if n <= 0)
         * @throws IllegalArgumentException if n is extremely large
         * 
         *                                  Example: NewLines(3) outputs 3 blank lines
         */
        public static void NewLines(int n) {
            if (n <= 0) {
                return;
            }
            if (n > 10000) {
                throw new IllegalArgumentException("Number of lines too large: " + n);
            }
            for (int i = 0; i < n; i++) {
                System.out.println();
            }
        }

        /**
         * Prints the specified number of tab characters to console.
         * Negative values are converted to their absolute value.
         * 
         * @param n number of tabs to print (ignores if n <= 0)
         * 
         *          Example: Tabs(2) outputs 2 tab characters
         */
        public static void Tabs(int n) {
            if (n <= 0) {
                return;
            }
            for (int i = 0; i < n; i++) {
                System.out.print("\t");
            }
        }

        /**
         * Prints the specified number of space characters to console.
         * Negative values are converted to their absolute value.
         * 
         * @param n number of spaces to print (ignores if n <= 0)
         * 
         *          Example: Spaces(5) outputs 5 space characters
         */
        public static void Spaces(int n) {
            if (n <= 0) {
                return;
            }
            for (int i = 0; i < n; i++) {
                System.out.print(" ");
            }
        }

        /**
         * Prints a test result with test number and output.
         * Supports collections and single values.
         * 
         * @param testNumber the test number identifier
         * @param output     collection to print
         * @param <T>        generic type
         * 
         *                   Example: print_test(1, myList) outputs "Test 1: [element1,
         *                   element2, ...]"
         */
        public static <T> void print_test(int testNumber, List<T> output) {
            System.out.println("Test " + testNumber + ": " + output.toString());
        }

        /**
         * Prints a test result with test number and output value.
         * 
         * @param testNumber the test number identifier
         * @param output     value to print
         * @param <T>        generic type
         * 
         *                   Example: print_test(1, "Success") outputs "Test 1: Success"
         */
        public static <T> void print_test(int testNumber, T output) {
            System.out.println("Test " + testNumber + ": " + output);
        }

        /**
         * Prints a colored test result.
         * 
         * @param testNumber the test number identifier
         * @param output     value to print
         * @param color      ANSI color code (RED, GREEN, BLUE, etc.)
         * @param <T>        generic type
         * 
         *                   Example: print_test(1, "Success", GREEN)
         */
        public static <T> void print_test(int testNumber, T output, String color) {
            System.out.println(color + "Test " + testNumber + ": " + output + RESET);
        }

        /**
         * Prints a separator line using specified character and length.
         * Allowed separators: ~, -, #, *, =
         * 
         * @param length    number of characters to print
         * @param character separator character (~, -, #, *, =)
         * @throws JException.InvalidInput if separator character is not allowed
         * 
         *                                 Example: Separator(20, '-') outputs
         *                                 "--------------------"
         */
        public static void Separator(int length, char character) {
            if (character != '~' && character != '-' && character != '#'
                    && character != '*' && character != '=') {
                throw new exception.InvalidInput(
                        "Invalid separator character: " + character +
                                ". Allowed: ~, -, #, *, =");
            }
            if (length <= 0)
                return;
            for (int i = 0; i < length; i++)
                System.out.print(character);
            System.out.println();
        }

        /**
         * Backward compatibility wrapper for Separator.
         * 
         * @deprecated Use {@link #Separator(int, char)} instead
         */
        @Deprecated
        public static void Seperator(int length, char ch) {
            Separator(length, ch);
        }

        /**
         * Prints a category header with default formatting.
         * Uses dashes as separator with automatic spacing.
         * 
         * @param category category name to display
         * 
         *                 Example: print_category("Results") outputs a formatted header
         */
        public static void print_category(String category) {
            if (category == null || category.isEmpty()) {
                return;
            }
            int sepLength = Math.max(2 * category.length(), 20);
            Separator(sepLength, '-');
            int tabs = Math.max(1, category.length() / 10);
            Tabs(tabs);
            System.out.println(BOLD + category + RESET);
            Separator(sepLength, '-');
        }

        /**
         * Prints a category header with custom formatting.
         * 
         * @param category        category name to display
         * @param tabsNumber      number of tabs for indentation
         * @param separatorLength length of separator line
         * @param separatorChar   separator character (~, -, #, *, =)
         * 
         *                        Example: print_category("Results", 2, 30, '=')
         */
        public static void print_category(String category, int tabsNumber, int separatorLength, char separatorChar) {
            if (category == null || category.isEmpty()) {
                return;
            }
            Separator(separatorLength, separatorChar);
            Tabs(tabsNumber);
            System.out.println(BOLD + category + RESET);
            Separator(separatorLength, separatorChar);
        }

        /**
         * Prints text centered within a specified width.
         * 
         * @param text  text to center
         * @param width total width
         * 
         *              Example: center_text("Hello", 20) centers "Hello" in 20
         *              characters
         */
        public static void center_text(String text, int width) {
            if (text == null || text.isEmpty() || width <= 0) {
                System.out.println(text);
                return;
            }
            int padding = (width - text.length()) / 2;
            Spaces(Math.max(0, padding));
            System.out.println(text);
        }

        /**
         * Prints a box-formatted message.
         * 
         * @param message    message to display in box
         * @param width      box width
         * @param borderChar character for border (~, -, #, *, =)
         * 
         *                   Example:
         *                   print_box("Warning", 20, '*')
         *                   Output:
         *                   ********************
         *                   * Warning *
         *                   ********************
         */
        public static void print_box(String message, int width, char borderChar) {
            if (message == null) {
                message = "";
            }
            if (width < message.length() + 4) {
                width = message.length() + 4;
            }

            Separator(width, borderChar);

            int padding = (width - 2 - message.length()) / 2;
            System.out.print(borderChar);
            Spaces(padding);
            System.out.print(message);
            Spaces(width - 2 - padding - message.length());
            System.out.println(borderChar);

            Separator(width, borderChar);
        }

        /**
         * Prints a header section for organized output.
         * 
         * @param title header title
         */
        public static void print_header(String title) {
            if (title == null || title.isEmpty()) {
                return;
            }
            NewLines(1);
            print_box(title, Math.max(40, title.length() + 4), '=');
        }

        /**
         * Prints a footer section to close output blocks.
         */
        public static void print_footer() {
            Separator(40, '=');
            NewLines(1);
        }

        /**
         * Prints a table row with columns.
         * 
         * @param columns     column values
         * @param columnWidth width of each column
         */
        public static void print_table_row(Object[] columns, int columnWidth) {
            if (columns == null || columns.length == 0) {
                return;
            }
            for (Object column : columns) {
                System.out.print("|");
                String text = column == null ? "" : column.toString();
                int padding = columnWidth - text.length();
                Spaces(padding / 2);
                System.out.print(text);
                Spaces(padding - padding / 2);
            }
            System.out.println("|");
        }

        /**
         * Prints a colored message.
         * 
         * @param message message to print
         * @param color   color code (RED, GREEN, BLUE, etc.)
         */
        public static void print_colored(String message, String color) {
            System.out.println(color + message + RESET);
        }

        /**
         * Prints a success message in green.
         * 
         * @param message success message
         */
        public static void print_success(String message) {
            print_colored("✓ " + message, GREEN);
        }

        /**
         * Prints an error message in red.
         * 
         * @param message error message
         */
        public static void print_error(String message) {
            print_colored("✗ " + message, RED);
        }

        /**
         * Prints a warning message in yellow.
         * 
         * @param message warning message
         */
        public static void print_warning(String message) {
            print_colored("⚠ " + message, YELLOW);
        }

        /**
         * Prints an info message in cyan.
         * 
         * @param message info message
         */
        public static void print_info(String message) {
            print_colored("ℹ " + message, CYAN);
        }
    }

    public class exception {

        /**
         * Base exception class with enhanced error tracking.
         * Provides common functionality for all custom exceptions.
         */
        public static class BaseException extends RuntimeException {
            private String errorCode;
            private LocalDateTime timestamp;
            private String context;
            private int errorSeverity; // 1-5, 5 being critical

            /**
             * Constructor with message and error code.
             * 
             * @param message   detailed error message
             * @param errorCode unique error code identifier
             * @param severity  severity level (1-5)
             */
            public BaseException(String message, String errorCode, int severity) {
                super(message);
                this.errorCode = errorCode;
                this.timestamp = LocalDateTime.now();
                this.errorSeverity = Math.max(1, Math.min(5, severity));
                this.context = "";
            }

            /**
             * Constructor with cause chain support.
             * 
             * @param message   detailed error message
             * @param errorCode unique error code identifier
             * @param severity  severity level (1-5)
             * @param cause     the underlying cause
             */
            public BaseException(String message, String errorCode, int severity, Throwable cause) {
                super(message, cause);
                this.errorCode = errorCode;
                this.timestamp = LocalDateTime.now();
                this.errorSeverity = Math.max(1, Math.min(5, severity));
                this.context = "";
            }

            /**
             * Sets additional context information.
             * 
             * @param context context description
             * @return this exception for method chaining
             */
            public BaseException withContext(String context) {
                this.context = context;
                return this;
            }

            /**
             * Gets the error code.
             * 
             * @return error code string
             */
            public String getErrorCode() {
                return errorCode;
            }

            /**
             * Gets the timestamp when exception was created.
             * 
             * @return LocalDateTime of exception creation
             */
            public LocalDateTime getTimestamp() {
                return timestamp;
            }

            /**
             * Gets the severity level.
             * 
             * @return severity (1-5)
             */
            public int getSeverity() {
                return errorSeverity;
            }

            /**
             * Gets detailed exception information.
             * 
             * @return formatted exception details
             */
            public String getDetailedInfo() {
                return String.format(
                        "[%s] %s | Code: %s | Severity: %d | Time: %s | Context: %s",
                        this.getClass().getSimpleName(),
                        this.getMessage(),
                        errorCode,
                        errorSeverity,
                        timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                        context.isEmpty() ? "N/A" : context);
            }

            @Override
            public String toString() {
                return getDetailedInfo();
            }
        }

        /**
         * Exception for invalid input data or format.
         * Thrown when input validation fails.
         * 
         * Example: user provides string when integer expected
         */
        public static class InvalidInput extends BaseException {

            /**
             * Creates InvalidInput exception with default message.
             */
            public InvalidInput() {
                super("Invalid input provided.", "ERR_INVALID_INPUT", 2);
            }

            /**
             * Creates InvalidInput exception with custom message.
             * 
             * @param msg detailed error message
             */
            public InvalidInput(String msg) {
                super("Invalid Input: " + msg, "ERR_INVALID_INPUT", 2);
            }

            /**
             * Creates InvalidInput exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public InvalidInput(String msg, Throwable cause) {
                super("Invalid Input: " + msg, "ERR_INVALID_INPUT", 2, cause);
            }
        }

        /**
         * Exception for invalid method arguments.
         * Thrown when argument values don't meet requirements.
         * 
         * Example: negative array size, null pointer when not allowed
         */
        public static class InvalidArgument extends BaseException {

            /**
             * Creates InvalidArgument exception with default message.
             */
            public InvalidArgument() {
                super("Invalid argument detected.", "ERR_INVALID_ARGUMENT", 2);
            }

            /**
             * Creates InvalidArgument exception with custom message.
             * 
             * @param msg detailed error message
             */
            public InvalidArgument(String msg) {
                super("Invalid Argument: " + msg, "ERR_INVALID_ARGUMENT", 2);
            }

            /**
             * Creates InvalidArgument exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public InvalidArgument(String msg, Throwable cause) {
                super("Invalid Argument: " + msg, "ERR_INVALID_ARGUMENT", 2, cause);
            }
        }

        /**
         * Exception for out-of-range values.
         * Thrown when value exceeds allowed boundaries.
         * 
         * Example: array index out of bounds, value exceeds maximum
         */
        public static class OutOfRange extends BaseException {

            /**
             * Creates OutOfRange exception with default message.
             */
            public OutOfRange() {
                super("Value is out of allowed range.", "ERR_OUT_OF_RANGE", 3);
            }

            /**
             * Creates OutOfRange exception with custom message.
             * 
             * @param msg detailed error message
             */
            public OutOfRange(String msg) {
                super("Out Of Range: " + msg, "ERR_OUT_OF_RANGE", 3);
            }

            /**
             * Creates OutOfRange exception with specific bounds.
             * 
             * @param value the problematic value
             * @param min   minimum allowed value
             * @param max   maximum allowed value
             */
            public OutOfRange(Number value, Number min, Number max) {
                super(String.format("Out Of Range: %s (allowed: %s to %s)",
                        value, min, max), "ERR_OUT_OF_RANGE", 3);
            }

            /**
             * Creates OutOfRange exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public OutOfRange(String msg, Throwable cause) {
                super("Out Of Range: " + msg, "ERR_OUT_OF_RANGE", 3, cause);
            }
        }

        /**
         * Exception for null value errors.
         * Thrown when null is encountered where it's not allowed.
         * 
         * Example: dereferencing null pointer, null in collection
         */
        public static class NullValue extends BaseException {

            /**
             * Creates NullValue exception with default message.
             */
            public NullValue() {
                super("Null value is not allowed.", "ERR_NULL_VALUE", 4);
            }

            /**
             * Creates NullValue exception with custom message.
             * 
             * @param msg detailed error message
             */
            public NullValue(String msg) {
                super("Null Value Error: " + msg, "ERR_NULL_VALUE", 4);
            }

            /**
             * Creates NullValue exception with variable name.
             * 
             * @param variableName name of null variable
             */
            public NullValue(String variableName, boolean isVariable) {
                super("Null Value Error: " + variableName + " is null",
                        "ERR_NULL_VALUE", 4);
            }

            /**
             * Creates NullValue exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public NullValue(String msg, Throwable cause) {
                super("Null Value Error: " + msg, "ERR_NULL_VALUE", 4, cause);
            }
        }

        /**
         * Exception for general runtime errors.
         * Thrown for unexpected execution errors.
         * 
         * Example: operation failed unexpectedly, resource unavailable
         */
        public static class RunTime extends BaseException {

            /**
             * Creates RunTime exception with default message.
             */
            public RunTime() {
                super("Runtime error occurred.", "ERR_RUNTIME", 3);
            }

            /**
             * Creates RunTime exception with custom message.
             * 
             * @param msg detailed error message
             */
            public RunTime(String msg) {
                super("Run Time Error: " + msg, "ERR_RUNTIME", 3);
            }

            /**
             * Creates RunTime exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public RunTime(String msg, Throwable cause) {
                super("Run Time Error: " + msg, "ERR_RUNTIME", 3, cause);
            }
        }

        /**
         * Exception for numeric overflow.
         * Thrown when numeric operation produces value exceeding maximum.
         * 
         * Example: integer multiplication resulting in overflow
         */
        public static class OverFlow extends BaseException {

            /**
             * Creates OverFlow exception with default message.
             */
            public OverFlow() {
                super("OverFlow error occurred.", "ERR_OVERFLOW", 4);
            }

            /**
             * Creates OverFlow exception with custom message.
             * 
             * @param msg detailed error message
             */
            public OverFlow(String msg) {
                super("OverFlow Error: " + msg, "ERR_OVERFLOW", 4);
            }

            /**
             * Creates OverFlow exception with operation details.
             * 
             * @param operation  description of operation
             * @param resultType type of result
             */
            public OverFlow(String operation, String resultType) {
                super(String.format("OverFlow Error: %s resulted in %s overflow",
                        operation, resultType), "ERR_OVERFLOW", 4);
            }

            /**
             * Creates OverFlow exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public OverFlow(String msg, Throwable cause) {
                super("OverFlow Error: " + msg, "ERR_OVERFLOW", 4, cause);
            }
        }

        /**
         * Exception for numeric underflow.
         * Thrown when numeric operation produces value below minimum.
         * 
         * Example: floating point operation resulting in underflow
         */
        public static class UnderFlow extends BaseException {

            /**
             * Creates UnderFlow exception with default message.
             */
            public UnderFlow() {
                super("UnderFlow error occurred.", "ERR_UNDERFLOW", 4);
            }

            /**
             * Creates UnderFlow exception with custom message.
             * 
             * @param msg detailed error message
             */
            public UnderFlow(String msg) {
                super("UnderFlow Error: " + msg, "ERR_UNDERFLOW", 4);
            }

            /**
             * Creates UnderFlow exception with operation details.
             * 
             * @param operation  description of operation
             * @param resultType type of result
             */
            public UnderFlow(String operation, String resultType) {
                super(String.format("UnderFlow Error: %s resulted in %s underflow",
                        operation, resultType), "ERR_UNDERFLOW", 4);
            }

            /**
             * Creates UnderFlow exception with cause chain.
             * 
             * @param msg   detailed error message
             * @param cause underlying cause
             */
            public UnderFlow(String msg, Throwable cause) {
                super("UnderFlow Error: " + msg, "ERR_UNDERFLOW", 4, cause);
            }
        }

        /**
         * Exception handler utility class.
         * Provides methods for handling and logging exceptions.
         */
        public static class ExceptionHandler {

            /**
             * Logs and prints exception details.
             * 
             * @param exception exception to log
             */
            public static void logException(BaseException exception) {
                System.err.println("=======================================");
                System.err.println("EXCEPTION LOGGED");
                System.err.println("=======================================");
                System.err.println(exception.getDetailedInfo());
                System.err.println("---------------------------------------");
                exception.printStackTrace(System.err);
                System.err.println("=======================================");
            }

            /**
             * Gets exception severity description.
             * 
             * @param severity severity level (1-5)
             * @return severity description
             */
            public static String getSeverityDescription(int severity) {
                return switch (severity) {
                    case 1 -> "LOW";
                    case 2 -> "MEDIUM";
                    case 3 -> "HIGH";
                    case 4 -> "CRITICAL";
                    case 5 -> "FATAL";
                    default -> "UNKNOWN";
                };
            }

            /**
             * Safely executes code with exception handling.
             * 
             * @param operation operation to execute
             * @param onError   error handler
             */
            public static void safeExecute(SafeOperation operation, ErrorHandler onError) {
                try {
                    operation.execute();
                } catch (BaseException e) {
                    onError.handle(e);
                }
            }
        }

        /**
         * Functional interface for safe operations.
         */
        @FunctionalInterface
        public interface SafeOperation {
            void execute() throws BaseException;
        }

        /**
         * Functional interface for error handling.
         */
        @FunctionalInterface
        public interface ErrorHandler {
            void handle(BaseException exception);
        }
    }

    public class benchmark {

        /**
         * Time unit constants for conversions.
         */
        public static class TimeUnit {
            public static final long NANOSECOND = 1L;
            public static final long MICROSECOND = 1000L;
            public static final long MILLISECOND = 1000000L;
            public static final long SECOND = 1000000000L;
        }

        /**
         * Memory unit constants for conversions.
         */
        public static class MemoryUnit {
            public static final long BYTE = 1L;
            public static final long KILOBYTE = 1024L;
            public static final long MEGABYTE = 1024L * 1024L;
            public static final long GIGABYTE = 1024L * 1024L * 1024L;
        }

        /**
         * Base timer class with enhanced precision measurement.
         * Provides nanosecond-level timing accuracy.
         */
        public static abstract class BaseTimer {
            protected long startTime;
            protected long endTime;
            protected List<Long> measurements;
            protected LocalDateTime recordedTime;
            protected String timerName;
            protected boolean isRunning;

            /**
             * Constructor with timer name.
             * 
             * @param name name for identification
             */
            public BaseTimer(String name) {
                this.timerName = name;
                this.measurements = new ArrayList<>();
                this.isRunning = false;
                this.recordedTime = LocalDateTime.now();
            }

            /**
             * Default constructor.
             */
            public BaseTimer() {
                this("BaseTimer");
            }

            /**
             * Starts the timer.
             * 
             * @throws IllegalStateException if timer is already running
             */
            public void start() {
                if (isRunning) {
                    throw new exception.RunTime("Timer " + timerName + " is already running");
                }
                startTime = System.nanoTime();
                isRunning = true;
            }

            /**
             * Stops the timer and records measurement.
             * 
             * @throws IllegalStateException if timer is not running
             * @return elapsed time in nanoseconds
             */
            public long stop() {
                if (!isRunning) {
                    throw new exception.RunTime("Timer " + timerName + " is not running");
                }
                endTime = System.nanoTime();
                isRunning = false;
                long elapsed = getElapsedTime();
                measurements.add(elapsed);
                return elapsed;
            }

            /**
             * Gets elapsed time in nanoseconds.
             * 
             * @return time in nanoseconds
             */
            public long getElapsedTime() {
                return endTime - startTime;
            }

            /**
             * Gets elapsed time converted to specified unit.
             * 
             * @param unit target time unit
             * @return time in specified unit
             */
            public double getElapsedTime(long unit) {
                return (double) getElapsedTime() / unit;
            }

            /**
             * Gets formatted time string.
             * 
             * @return formatted elapsed time (auto-selects best unit)
             */
            public String getFormattedTime() {
                long elapsed = getElapsedTime();

                if (elapsed >= TimeUnit.SECOND) {
                    return String.format("%.4f s", (double) elapsed / TimeUnit.SECOND);
                } else if (elapsed >= TimeUnit.MILLISECOND) {
                    return String.format("%.4f ms", (double) elapsed / TimeUnit.MILLISECOND);
                } else if (elapsed >= TimeUnit.MICROSECOND) {
                    return String.format("%.4f µs", (double) elapsed / TimeUnit.MICROSECOND);
                } else {
                    return String.format("%d ns", elapsed);
                }
            }

            /**
             * Gets all recorded measurements.
             * 
             * @return list of measurements in nanoseconds
             */
            public List<Long> getMeasurements() {
                return new ArrayList<>(measurements);
            }

            /**
             * Gets minimum measurement.
             * 
             * @return minimum time in nanoseconds
             */
            public long getMinimum() {
                if (measurements.isEmpty()) {
                    return 0;
                }
                return Collections.min(measurements);
            }

            /**
             * Gets maximum measurement.
             * 
             * @return maximum time in nanoseconds
             */
            public long getMaximum() {
                if (measurements.isEmpty()) {
                    return 0;
                }
                return Collections.max(measurements);
            }

            /**
             * Gets average of all measurements.
             * 
             * @return average time in nanoseconds
             */
            public double getAverage() {
                if (measurements.isEmpty()) {
                    return 0;
                }
                long sum = measurements.stream().mapToLong(Long::longValue).sum();
                return (double) sum / measurements.size();
            }

            /**
             * Gets median of all measurements.
             * 
             * @return median time in nanoseconds
             */
            public long getMedian() {
                if (measurements.isEmpty()) {
                    return 0;
                }
                List<Long> sorted = new ArrayList<>(measurements);
                Collections.sort(sorted);
                int middle = sorted.size() / 2;
                if (sorted.size() % 2 == 0) {
                    return (sorted.get(middle - 1) + sorted.get(middle)) / 2;
                }
                return sorted.get(middle);
            }

            /**
             * Gets standard deviation of measurements.
             * 
             * @return standard deviation
             */
            public double getStandardDeviation() {
                if (measurements.size() < 2) {
                    return 0;
                }
                double avg = getAverage();
                double sumSquares = measurements.stream()
                        .mapToDouble(m -> Math.pow(m - avg, 2))
                        .sum();
                return Math.sqrt(sumSquares / (measurements.size() - 1));
            }

            /**
             * Gets total measurement count.
             * 
             * @return number of measurements
             */
            public int getMeasurementCount() {
                return measurements.size();
            }

            /**
             * Resets all measurements and timer state.
             */
            public void reset() {
                measurements.clear();
                startTime = 0;
                endTime = 0;
                isRunning = false;
            }

            /**
             * Gets statistical summary report.
             * 
             * @return formatted report string
             */
            public String getStatisticalReport() {
                if (measurements.isEmpty()) {
                    return "No measurements recorded";
                }

                StringBuilder report = new StringBuilder();
                report.append(String.format("=== Timer: %s ===%n", timerName));
                report.append(String.format("Measurements: %d%n", getMeasurementCount()));
                report.append(String.format("|- Minimum: %s%n", formatNanoseconds(getMinimum())));
                report.append(String.format("|- Maximum: %s%n", formatNanoseconds(getMaximum())));
                report.append(String.format("|- Average: %s%n", formatNanoseconds((long) getAverage())));
                report.append(String.format("|- Median:  %s%n", formatNanoseconds(getMedian())));
                report.append(String.format("|- Std Dev: %s%n", formatNanoseconds((long) getStandardDeviation())));
                report.append(String.format("Recorded: %s%n",
                        recordedTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"))));

                return report.toString();
            }

            /**
             * Helper method to format nanoseconds to readable string.
             * 
             * @param nanos nanoseconds value
             * @return formatted string
             */
            protected String formatNanoseconds(long nanos) {
                if (nanos >= TimeUnit.SECOND) {
                    return String.format("%.4f s", (double) nanos / TimeUnit.SECOND);
                } else if (nanos >= TimeUnit.MILLISECOND) {
                    return String.format("%.4f ms", (double) nanos / TimeUnit.MILLISECOND);
                } else if (nanos >= TimeUnit.MICROSECOND) {
                    return String.format("%.4f µs", (double) nanos / TimeUnit.MICROSECOND);
                } else {
                    return String.format("%d ns", nanos);
                }
            }
        }

        /**
         * Timer for measuring code compilation time.
         * Tracks compilation performance metrics.
         * 
         * Usage:
         * 
         * <pre>
         * CompilationTimer timer = new CompilationTimer();
         * timer.start();
         * // compilation code
         * timer.stop();
         * </pre>
         */
        public static class CompilationTimer extends BaseTimer {
            /**
             * Default constructor.
             */
            public CompilationTimer() {
                super("CompilationTimer");
            }

            /**
             * Constructor with custom name.
             * 
             * @param name timer identifier
             */
            public CompilationTimer(String name) {
                super(name);
            }
        }

        /**
         * Timer for measuring code execution time.
         * Tracks runtime performance metrics.
         * 
         * Usage:
         * 
         * <pre>
         * ExecutionTimer timer = new ExecutionTimer();
         * timer.start();
         * // execution code
         * timer.stop();
         * </pre>
         */
        public static class ExecutionTimer extends BaseTimer {
            /**
             * Default constructor.
             */
            public ExecutionTimer() {
                super("ExecutionTimer");
            }

            /**
             * Constructor with custom name.
             * 
             * @param name timer identifier
             */
            public ExecutionTimer(String name) {
                super(name);
            }
        }

        /**
         * Generic custom timer for measuring arbitrary operations.
         * Useful for measuring specific code sections.
         */
        public static class CustomTimer extends BaseTimer {
            /**
             * Constructor with operation name.
             * 
             * @param operationName description of what's being timed
             */
            public CustomTimer(String operationName) {
                super(operationName);
            }
        }

        /**
         * Memory usage tracker.
         * Measures memory consumption and garbage collection impact.
         */
        public static class MemoryTracker {
            private long initialMemory;
            private long finalMemory;
            private String trackedOperation;
            private static final Runtime runtime = Runtime.getRuntime();

            /**
             * Constructor with operation name.
             * 
             * @param operationName description of operation
             */
            public MemoryTracker(String operationName) {
                this.trackedOperation = operationName;
            }

            /**
             * Starts memory tracking by performing garbage collection.
             */
            public void start() {
                System.gc();
                initialMemory = runtime.totalMemory() - runtime.freeMemory();
            }

            /**
             * Stops memory tracking and calculates usage.
             */
            public void stop() {
                System.gc();
                finalMemory = runtime.totalMemory() - runtime.freeMemory();
            }

            /**
             * Gets memory used in bytes.
             * 
             * @return memory difference in bytes
             */
            public long getMemoryUsed() {
                return finalMemory - initialMemory;
            }

            /**
             * Gets memory used in specified unit.
             * 
             * @param unit target memory unit
             * @return memory in specified unit
             */
            public double getMemoryUsed(long unit) {
                return (double) getMemoryUsed() / unit;
            }

            /**
             * Gets formatted memory usage string.
             * 
             * @return formatted memory string (auto-selects best unit)
             */
            public String getFormattedMemory() {
                long used = getMemoryUsed();

                if (used >= MemoryUnit.GIGABYTE) {
                    return String.format("%.4f GB", (double) used / MemoryUnit.GIGABYTE);
                } else if (used >= MemoryUnit.MEGABYTE) {
                    return String.format("%.4f MB", (double) used / MemoryUnit.MEGABYTE);
                } else if (used >= MemoryUnit.KILOBYTE) {
                    return String.format("%.4f KB", (double) used / MemoryUnit.KILOBYTE);
                } else {
                    return String.format("%d bytes", used);
                }
            }

            /**
             * Gets total available memory.
             * 
             * @return memory in bytes
             */
            public long getTotalMemory() {
                return runtime.totalMemory();
            }

            /**
             * Gets free memory.
             * 
             * @return memory in bytes
             */
            public long getFreeMemory() {
                return runtime.freeMemory();
            }

            /**
             * Gets memory report.
             * 
             * @return formatted report string
             */
            public String getReport() {
                return String.format(
                        "=== Memory Tracker: %s ===%n" +
                                "├─ Used: %s%n" +
                                "├─ Total: %s%n" +
                                "└─ Free: %s%n",
                        trackedOperation,
                        getFormattedMemory(),
                        String.format("%.2f MB", (double) getTotalMemory() / MemoryUnit.MEGABYTE),
                        String.format("%.2f MB", (double) getFreeMemory() / MemoryUnit.MEGABYTE));
            }
        }

        /**
         * Batch benchmarking utility for running multiple iterations.
         */
        public static class BatchBenchmark {
            private String benchmarkName;
            private int iterations;
            private ExecutionTimer timer;

            /**
             * Constructor with name and iteration count.
             * 
             * @param name       benchmark identifier
             * @param iterations number of times to run
             */
            public BatchBenchmark(String name, int iterations) {
                this.benchmarkName = name;
                this.iterations = Math.max(1, iterations);
                this.timer = new ExecutionTimer(name);
            }

            /**
             * Runs a benchmark operation multiple times.
             * 
             * @param operation operation to benchmark
             */
            public void run(Runnable operation) {
                if (operation == null) {
                    throw new exception.NullValue("operation cannot be null");
                }

                for (int i = 0; i < iterations; i++) {
                    timer.start();
                    operation.run();
                    timer.stop();
                }
            }

            /**
             * Gets benchmark results.
             * 
             * @return statistical report
             */
            public String getResults() {
                String report = timer.getStatisticalReport();
                return String.format("Benchmark: %s%n%s", benchmarkName, report);
            }

            /**
             * Gets execution timer.
             * 
             * @return timer object
             */
            public ExecutionTimer getTimer() {
                return timer;
            }
        }
    }

    public class error {
        private final static byte CAST_ERROR = 1,
                INTERNAL_ERROR = 2,
                STATIC_ERROR = 3;
        private static short error_index = 0;
        private static Vector<Byte> error_type = new Vector<Byte>();
        private static Vector<Short> error_postions = new Vector<Short>();

        public static class cast_error {
            public cast_error() {
                System.out.println("Cast Error");
                error_type.add(CAST_ERROR);
                error_postions.add(error_index++);
            }

            public cast_error(String msg) {
                System.out.println("Cast Error: " + msg);
                error_type.add(CAST_ERROR);
                error_postions.add(error_index++);
            }
        }

        public static class internal_error {
            public internal_error() {
                System.out.println("Internal Error");
                error_type.add(INTERNAL_ERROR);
                error_postions.add(error_index++);
            }

            public internal_error(String msg) {
                System.out.println("Internal Error: " + msg);
                error_type.add(INTERNAL_ERROR);
                error_postions.add(error_index++);
            }
        }

        public static class static_error {
            public static_error() {
                System.out.println("Static Error");
                error_type.add(STATIC_ERROR);
                error_postions.add(error_index++);
            }

            public static_error(String msg) {
                System.out.println("Static Error: " + msg);
                error_type.add(STATIC_ERROR);
                error_postions.add(error_index++);
            }
        }
    }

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
                io.print_test(test_index.basic, test_message(realvalue == expvalue));
                io.Separator(seplen, sepch);
                System.out.println("Real value: " + realvalue);
                System.out.println("Expected value: " + expvalue);
                io.Separator(seplen, sepch);
                io.NewLines(white_space);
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
                throw new exception.InvalidInput("one or both of the vectors is empty");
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
                throw new exception.InvalidInput("one or both of the vectors is empty");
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
                throw new exception.InvalidInput("one or both of the vectors is empty");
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
                throw new exception.InvalidInput("one or both of the vectors is empty");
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
                throw new exception.InvalidInput("one or both of the vectors is empty");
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
                throw new exception.InvalidInput("one or both of the vectors is empty");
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
                    int errorIdx = VBasid ? testing.test_index.vector : testing.test_index.basic;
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

    public class warning {

        /**
         * Warning severity levels
         */
        public enum SeverityLevel {
            LOW(1), MEDIUM(2), HIGH(3), CRITICAL(4);

            public final int value;

            SeverityLevel(int value) {
                this.value = value;
            }
        }

        /**
         * Warning record containing complete warning information
         */
        public static class WarningRecord {
            public String warningType;
            public String message;
            public SeverityLevel severity;
            public LocalDateTime timestamp;
            public StackTraceElement[] stackTrace;

            public WarningRecord(String warningType, String message, SeverityLevel severity) {
                this.warningType = warningType;
                this.message = message;
                this.severity = severity;
                this.timestamp = LocalDateTime.now();
                this.stackTrace = Thread.currentThread().getStackTrace();
            }

            @Override
            public String toString() {
                return String.format("[%s] [%s] [%s] %s: %s",
                        timestamp.format(DateTimeFormatter.ofPattern("HH:mm:ss")),
                        severity.name(),
                        warningType,
                        message.isEmpty() ? "See details" : message,
                        "");
            }
        }

        public static int warning_index = 0;
        private static final List<Byte> warning_flag = new ArrayList<>();
        private static final List<WarningRecord> warning_history = new ArrayList<>();
        private static final Map<String, Integer> warning_count = new HashMap<>();

        // Warning type codes
        private static final byte OORCode = 1, WICode = 2, BICode = 3,
                UBCode = 4, IACode = 5, NVCode = 6, OFCode = 7, UFCode = 8;

        // Warning type to name mapping
        private static final Map<Byte, String> typeNameMap = new HashMap<>();
        // Warning type to severity mapping
        private static final Map<Byte, SeverityLevel> typeSeverityMap = new HashMap<>();

        static {
            // Initialize type mappings
            typeNameMap.put(OORCode, "OutOfRange");
            typeNameMap.put(WICode, "WrongIndexing");
            typeNameMap.put(BICode, "BadInput");
            typeNameMap.put(UBCode, "UndefinedBehavior");
            typeNameMap.put(IACode, "InvalidArgument");
            typeNameMap.put(NVCode, "NullValue");
            typeNameMap.put(OFCode, "OverFlow");
            typeNameMap.put(UFCode, "UnderFlow");

            // Initialize severity levels
            typeSeverityMap.put(OORCode, SeverityLevel.MEDIUM);
            typeSeverityMap.put(WICode, SeverityLevel.MEDIUM);
            typeSeverityMap.put(BICode, SeverityLevel.HIGH);
            typeSeverityMap.put(UBCode, SeverityLevel.CRITICAL);
            typeSeverityMap.put(IACode, SeverityLevel.HIGH);
            typeSeverityMap.put(NVCode, SeverityLevel.HIGH);
            typeSeverityMap.put(OFCode, SeverityLevel.CRITICAL);
            typeSeverityMap.put(UFCode, SeverityLevel.CRITICAL);
        }

        /**
         * Records a warning and updates statistics.
         */
        private static void recordWarning(byte code, String message) {
            String typeName = typeNameMap.getOrDefault(code, "Unknown");
            SeverityLevel severity = typeSeverityMap.getOrDefault(code, SeverityLevel.LOW);

            warning_flag.add(code);
            warning_index++;
            warning_count.put(typeName, warning_count.getOrDefault(typeName, 0) + 1);

            WarningRecord record = new WarningRecord(typeName, message, severity);
            warning_history.add(record);

            // Print to stderr
            String output = String.format("[%s] %s%s",
                    severity.name(),
                    typeName,
                    message.isEmpty() ? "" : ": " + message);
            System.err.println("Warning: " + output);
        }

        /**
         * Out of Range Warning
         */
        public static class OutOfRange {
            public OutOfRange() {
                recordWarning(OORCode, "");
            }

            public OutOfRange(String msg) {
                recordWarning(OORCode, msg);
            }
        }

        /**
         * Wrong Indexing Warning
         */
        public static class WrongIndexing {
            public WrongIndexing() {
                recordWarning(WICode, "");
            }

            public WrongIndexing(String msg) {
                recordWarning(WICode, msg);
            }
        }

        /**
         * Bad Input Warning
         */
        public static class BadInput {
            public BadInput() {
                recordWarning(BICode, "");
            }

            public BadInput(String msg) {
                recordWarning(BICode, msg);
            }
        }

        /**
         * Undefined Behavior Warning
         */
        public static class UndefinedBehavior {
            public UndefinedBehavior() {
                recordWarning(UBCode, "");
            }

            public UndefinedBehavior(String msg) {
                recordWarning(UBCode, msg);
            }
        }

        /**
         * Invalid Argument Warning
         */
        public static class InvalidArgument {
            public InvalidArgument() {
                recordWarning(IACode, "");
            }

            public InvalidArgument(String msg) {
                recordWarning(IACode, msg);
            }
        }

        /**
         * Null Value Warning
         */
        public static class NullValue {
            public NullValue() {
                recordWarning(NVCode, "");
            }

            public NullValue(String msg) {
                recordWarning(NVCode, msg);
            }
        }

        /**
         * Over Flow Warning
         */
        public static class OverFlow {
            public OverFlow() {
                recordWarning(OFCode, "");
            }

            public OverFlow(String msg) {
                recordWarning(OFCode, msg);
            }
        }

        /**
         * Under Flow Warning
         */
        public static class UnderFlow {
            public UnderFlow() {
                recordWarning(UFCode, "");
            }

            public UnderFlow(String msg) {
                recordWarning(UFCode, msg);
            }
        }

        /**
         * Gets the type of the most recent warning.
         */
        public static String Warning_type() {
            if (warning_flag.isEmpty()) {
                return "No warnings recorded";
            }
            byte temp = warning_flag.get(warning_flag.size() - 1);
            return typeNameMap.getOrDefault(temp, "Unknown Warning type");
        }

        /**
         * Gets total number of warnings recorded.
         */
        public static int getTotalWarnings() {
            return warning_index;
        }

        /**
         * Gets count of a specific warning type.
         */
        public static int getWarningCount(String warningType) {
            return warning_count.getOrDefault(warningType, 0);
        }

        /**
         * Gets all warnings at or above specified severity level.
         */
        public static List<WarningRecord> getWarningsBySeverity(SeverityLevel minSeverity) {
            List<WarningRecord> result = new ArrayList<>();
            for (WarningRecord record : warning_history) {
                if (record.severity.value >= minSeverity.value) {
                    result.add(record);
                }
            }
            return result;
        }

        /**
         * Gets all warnings of a specific type.
         */
        public static List<WarningRecord> getWarningsByType(String warningType) {
            List<WarningRecord> result = new ArrayList<>();
            for (WarningRecord record : warning_history) {
                if (record.warningType.equals(warningType)) {
                    result.add(record);
                }
            }
            return result;
        }

        /**
         * Gets complete warning history.
         */
        public static List<WarningRecord> getWarningHistory() {
            return new ArrayList<>(warning_history);
        }

        /**
         * Prints a comprehensive warning report.
         */
        public static void printDetailedReport() {
            System.out.println("\n========================================");
            System.out.println("       WARNING SYSTEM REPORT");
            System.out.println("========================================");

            // Summary statistics
            System.out.println("\n[STATISTICS]");
            System.out.println("Total Warnings: " + warning_index);
            System.out.println("Unique Types: " + warning_count.size());

            // Count by severity
            int critical = getWarningsBySeverity(SeverityLevel.CRITICAL).size();
            int high = getWarningsBySeverity(SeverityLevel.HIGH).size();
            int medium = 0, low = 0;

            for (WarningRecord record : warning_history) {
                if (record.severity == SeverityLevel.MEDIUM)
                    medium++;
                else if (record.severity == SeverityLevel.LOW)
                    low++;
            }

            System.out.println("Critical: " + critical + " | High: " + high +
                    " | Medium: " + medium + " | Low: " + low);

            // Count by type
            System.out.println("\n[WARNING BREAKDOWN]");
            for (Map.Entry<String, Integer> entry : warning_count.entrySet()) {
                System.out.println("  " + entry.getKey() + ": " + entry.getValue());
            }

            // Warning details
            if (warning_history.isEmpty()) {
                System.out.println("\n[STATUS] No warnings recorded.");
            } else {
                System.out.println("\n[DETAILS]");
                for (int i = 0; i < warning_history.size(); i++) {
                    WarningRecord record = warning_history.get(i);
                    System.out.printf("[%d] %s\n", i + 1, record);
                }
            }

            System.out.println("\n========================================\n");
        }

        /**
         * Prints a quick summary of warnings.
         */
        public static void printSummary() {
            System.out.println("\n--- Warning Summary ---");
            System.out.println("Total: " + warning_index + " | Types: " + warning_count.size());
            if (warning_index > 0) {
                System.out.println("Last Warning: " + Warning_type());
            }
            System.out.println();
        }

        /**
         * Resets all warning records and statistics.
         */
        public static void reset() {
            warning_flag.clear();
            warning_history.clear();
            warning_count.clear();
            warning_index = 0;
        }

        /**
         * Clears warnings of a specific type.
         */
        public static void clearWarningType(String warningType) {
            warning_history.removeIf(record -> record.warningType.equals(warningType));
            warning_count.remove(warningType);
            warning_index = warning_history.size();
        }

        /**
         * Checks if any critical warnings have been recorded.
         */
        public static boolean hasCriticalWarnings() {
            for (WarningRecord record : warning_history) {
                if (record.severity == SeverityLevel.CRITICAL) {
                    return true;
                }
            }
            return false;
        }
    }

    public class ecosystem {}
}