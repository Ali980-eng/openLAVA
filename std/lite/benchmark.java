/**
 * laval.std.lite.benchmark: Comprehensive Performance Benchmarking Framework
 * Provides precise timing and performance measurement tools for Java
 * applications.
 * 
 * Features:
 * - Nanosecond precision timing for accurate measurements
 * - Multiple timing modes (Compilation, Execution, Custom)
 * - Memory usage tracking
 * - Statistical analysis (min, max, average, median)
 * - Batch execution support for repeated measurements
 * - Detailed performance reports
 * - Thread-aware measurements
 * 
 * Usage Example:
 * 
 * <pre>
 * CompilationTimer timer = new CompilationTimer();
 * timer.start();
 * // code to measure
 * timer.stop();
 * System.out.println(timer.getFormattedTime());
 * </pre>
 * 
 * @author Ali Lafi
 * @version 2.0
 */

package lava.std.lite;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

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
                throw new JException.RunTime("Timer " + timerName + " is already running");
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
                throw new JException.RunTime("Timer " + timerName + " is not running");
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
                throw new JException.NullValue("operation cannot be null");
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
