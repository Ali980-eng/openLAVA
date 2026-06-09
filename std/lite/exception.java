/**
 * lava.std.lite.exception: Comprehensive Exception Management System
 * Provides custom exception classes with detailed error tracking,
 * error codes, timestamps, and context information.
 * 
 * Exception Hierarchy:
 * - InvalidInput: Data input format or validation errors
 * - InvalidArgument: Method argument validation errors
 * - OutOfRange: Value exceeds allowed boundaries
 * - NullValue: Null reference encountered where not allowed
 * - RunTime: General runtime execution errors
 * - OverFlow: Numeric overflow detected
 * - UnderFlow: Numeric underflow detected
 * 
 * Features:
 * - Automatic timestamp recording
 * - Error codes for categorization
 * - Stack trace with context
 * - Detailed error messages
 * - Cause chain support
 * 
 * @author Engineering Libraries Collection
 * @version 2.0
 */
package lava.std.lite;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class exception {

    /**
     * Base exception class with enhanced error tracking.
     * Provides common functionality for all custom exceptions.
     */
    public static class BaseJException extends RuntimeException {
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
        public BaseJException(String message, String errorCode, int severity) {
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
        public BaseJException(String message, String errorCode, int severity, Throwable cause) {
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
        public BaseJException withContext(String context) {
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
    public static class InvalidInput extends BaseJException {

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
    public static class InvalidArgument extends BaseJException {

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
    public static class OutOfRange extends BaseJException {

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
    public static class NullValue extends BaseJException {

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
    public static class RunTime extends BaseJException {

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
    public static class OverFlow extends BaseJException {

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
    public static class UnderFlow extends BaseJException {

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
        public static void logException(BaseJException exception) {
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
            } catch (BaseJException e) {
                onError.handle(e);
            }
        }
    }

    /**
     * Functional interface for safe operations.
     */
    @FunctionalInterface
    public interface SafeOperation {
        void execute() throws BaseJException;
    }

    /**
     * Functional interface for error handling.
     */
    @FunctionalInterface
    public interface ErrorHandler {
        void handle(BaseJException exception);
    }
}