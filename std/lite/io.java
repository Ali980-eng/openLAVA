/**
 * lava.std.lite.io: Input/Output Formatting Utility
 * Provides convenient methods for formatted console output, including
 * separators, tabs, spaces, and structured printing capabilities.
 * 
 * Usage Examples:
 * - Print formatting: NewLines(), Tabs(), Spaces()
 * - Separators: Separator(), print_category()
 * - Content formatting: print_box(), print_header(), center_text()
 * - Test output: print_test()
 * 
 * @author Engineering Libraries Collection
 * @version 2.0
 */

package lava.std.lite;

import java.util.List;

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
            throw new JException.InvalidInput(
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