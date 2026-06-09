package lava.std.lite;

import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * JWarning: Advanced Warning Management System
 * Tracks, manages, and reports various types of warnings with detailed logging.
 */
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