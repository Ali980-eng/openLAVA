package lava.std.udt;

import JLite.JException;

/**
 * nibble: 4-bit Unsigned Integer Implementation
 * Provides operations on nibbles (half-bytes/4-bit values, range 0-15).
 * 
 * A nibble is:
 * - 4 bits (half a byte)
 * - Values range from 0x0 to 0xF (0-15 decimal)
 * - Can be represented in hexadecimal (0-F) or binary (0000-1111)
 * 
 * Features:
 * - Arithmetic operations (add, subtract, multiply)
 * - Bit manipulation (get high nibble, get low nibble)
 * - Increment/Decrement with wrap-around
 * - Comparison operations
 * - Binary and hexadecimal representations
 * - Bitwise operations
 * 
 * Usage Example:
 * 
 * <pre>
 * nibble nibble = new nibble((byte) 5);
 * nibble.add((byte) 3);
 * System.out.println(nibble.getByte()); // 8
 * System.out.println(nibble.toBitForm()); // "1000"
 * System.out.println(nibble.toHexString()); // "8"
 * </pre>
 * 
 * @author Engineering Libraries Collection
 * @version 2.0
 */

public class nibble {

    /**
     * Nibble constants for common values.
     */
    public static final byte NIBBLE_MIN = 0x00;
    public static final byte NIBBLE_MAX = 0x0F;
    public static final int NIBBLE_SIZE = 4;
    public static final int NIBBLE_MASK = 0x0F;

    /**
     * Internal storage for nibble value (0-15).
     */
    private byte value;

    /**
     * Default constructor. Initializes to 0.
     */
    public nibble() {
        this.value = NIBBLE_MIN;
    }

    /**
     * Constructor with byte value.
     * 
     * @param value byte value (only lower 4 bits used)
     */
    public nibble(byte value) {
        this.value = (byte) (value & NIBBLE_MASK);
    }

    /**
     * Copy constructor.
     * 
     * @param other nibble to copy
     */
    public nibble(nibble other) {
        if (other == null) {
            throw new JException.NullValue("Cannot copy null nibble");
        }
        this.value = other.value;
    }

    /**
     * Sets the entire nibble value.
     * 
     * @param value byte to set (only lower 4 bits used)
     */
    public void setByte(byte value) {
        this.value = (byte) (value & NIBBLE_MASK);
    }

    /**
     * Sets the high nibble of a byte value.
     * Used when manipulating paired nibbles.
     * 
     * @param hn high nibble value (0-15)
     */
    public void setHighNibble(byte hn) {
        this.value = (byte) ((hn & NIBBLE_MASK) << 4);
    }

    /**
     * Sets the low nibble of a byte value.
     * Used when manipulating paired nibbles.
     * 
     * @param ln low nibble value (0-15)
     */
    public void setLowNibble(byte ln) {
        this.value = (byte) (ln & NIBBLE_MASK);
    }

    /**
     * Gets the high nibble from a full byte.
     * 
     * @param fullByte byte to extract from
     * @return high 4 bits as nibble
     */
    public static byte getHighNibbleFrom(byte fullByte) {
        return (byte) ((fullByte >> 4) & NIBBLE_MASK);
    }

    /**
     * Gets the low nibble from a full byte.
     * 
     * @param fullByte byte to extract from
     * @return low 4 bits as nibble
     */
    public static byte getLowNibbleFrom(byte fullByte) {
        return (byte) (fullByte & NIBBLE_MASK);
    }

    /**
     * Gets high nibble of stored value.
     * 
     * @return high 4 bits
     */
    public byte getHighNibble() {
        return (byte) ((value >> 4) & NIBBLE_MASK);
    }

    /**
     * Gets low nibble of stored value.
     * 
     * @return low 4 bits
     */
    public byte getLowNibble() {
        return (byte) (value & NIBBLE_MASK);
    }

    /**
     * Gets the byte value.
     * 
     * @return current value (0-15)
     */
    public byte getByte() {
        return value;
    }

    /**
     * Adds a value in-place with wrap-around.
     * 
     * @param addend value to add (0-15)
     */
    public void addInPlace(byte addend) {
        byte operand = (byte) (addend & NIBBLE_MASK);
        int result = (value + operand);
        value = (byte) (result & NIBBLE_MASK);
    }

    /**
     * Adds a value and returns result without modifying.
     * 
     * @param addend value to add (0-15)
     * @return result of addition with wrap-around
     */
    public byte add(byte addend) {
        byte operand = (byte) (addend & NIBBLE_MASK);
        int result = (this.value + operand);
        return (byte) (result & NIBBLE_MASK);
    }

    /**
     * Subtracts a value in-place with wrap-around.
     * 
     * @param subtrahend value to subtract (0-15)
     */
    public void subtractInPlace(byte subtrahend) {
        byte operand = (byte) (subtrahend & NIBBLE_MASK);
        int result = (value - operand);
        value = (byte) ((result + 16) & NIBBLE_MASK);
    }

    /**
     * Subtracts a value and returns result without modifying.
     * 
     * @param subtrahend value to subtract (0-15)
     * @return result of subtraction with wrap-around
     */
    public byte subtract(byte subtrahend) {
        byte operand = (byte) (subtrahend & NIBBLE_MASK);
        int result = (this.value - operand);
        return (byte) ((result + 16) & NIBBLE_MASK);
    }

    /**
     * Multiplies in-place with modulo.
     * 
     * @param factor multiplier (0-15)
     */
    public void multiplyInPlace(byte factor) {
        byte operand = (byte) (factor & NIBBLE_MASK);
        value = (byte) ((value * operand) & NIBBLE_MASK);
    }

    /**
     * Multiplies and returns result without modifying.
     * 
     * @param factor multiplier (0-15)
     * @return result of multiplication with modulo
     */
    public byte multiply(byte factor) {
        byte operand = (byte) (factor & NIBBLE_MASK);
        return (byte) ((value * operand) & NIBBLE_MASK);
    }

    /**
     * Divides by a value with zero check.
     * 
     * @param divisor divisor (1-15)
     * @throws ArithmeticException if divisor is zero
     */
    public void divideInPlace(byte divisor) {
        byte operand = (byte) (divisor & NIBBLE_MASK);
        if (operand == 0) {
            throw new JException.RunTime("Division by zero in nibble operation");
        }
        value = (byte) (value / operand);
    }

    /**
     * Divides and returns result without modifying.
     * 
     * @param divisor divisor (1-15)
     * @return result of division
     * @throws ArithmeticException if divisor is zero
     */
    public byte divide(byte divisor) {
        byte operand = (byte) (divisor & NIBBLE_MASK);
        if (operand == 0) {
            throw new JException.RunTime("Division by zero in nibble operation");
        }
        return (byte) (this.value / operand);
    }

    /**
     * Increments value in-place with wrap-around (15 → 0).
     */
    public void incrementInPlace() {
        if (value == NIBBLE_MAX) {
            value = NIBBLE_MIN;
        } else {
            value++;
        }
    }

    /**
     * Increments and returns result without modifying.
     * 
     * @return result of increment
     */
    public byte increment() {
        if (value == NIBBLE_MAX) {
            return NIBBLE_MIN;
        }
        return (byte) (value + 1);
    }

    /**
     * Decrements value in-place with wrap-around (0 → 15).
     */
    public void decrementInPlace() {
        if (value == NIBBLE_MIN) {
            value = NIBBLE_MAX;
        } else {
            value--;
        }
    }

    /**
     * Decrements and returns result without modifying.
     * 
     * @return result of decrement
     */
    public byte decrement() {
        if (value == NIBBLE_MIN) {
            return NIBBLE_MAX;
        }
        return (byte) (value - 1);
    }

    /**
     * Bitwise AND operation.
     * 
     * @param other value to AND with
     * @return result
     */
    public byte bitwiseAnd(byte other) {
        return (byte) (this.value & (other & NIBBLE_MASK));
    }

    /**
     * Bitwise OR operation.
     * 
     * @param other value to OR with
     * @return result
     */
    public byte bitwiseOr(byte other) {
        return (byte) (this.value | (other & NIBBLE_MASK));
    }

    /**
     * Bitwise XOR operation.
     * 
     * @param other value to XOR with
     * @return result
     */
    public byte bitwiseXor(byte other) {
        return (byte) (this.value ^ (other & NIBBLE_MASK));
    }

    /**
     * Bitwise NOT operation.
     * 
     * @return bitwise complement within 4-bit range
     */
    public byte bitwiseNot() {
        return (byte) (~this.value & NIBBLE_MASK);
    }

    /**
     * Left shift within 4-bit range.
     * 
     * @param shiftAmount amount to shift
     * @return shifted value
     */
    public byte leftShift(int shiftAmount) {
        return (byte) ((this.value << shiftAmount) & NIBBLE_MASK);
    }

    /**
     * Right shift within 4-bit range.
     * 
     * @param shiftAmount amount to shift
     * @return shifted value
     */
    public byte rightShift(int shiftAmount) {
        return (byte) ((this.value >> shiftAmount) & NIBBLE_MASK);
    }

    /**
     * Checks if value is greater than another nibble.
     * 
     * @param other nibble to compare
     * @return true if this > other
     */
    public boolean greaterThan(nibble other) {
        if (other == null) {
            throw new JException.NullValue("Cannot compare with null nibble");
        }
        return this.value > other.value;
    }

    /**
     * Checks if value is less than another nibble.
     * 
     * @param other nibble to compare
     * @return true if this < other
     */
    public boolean lessThan(nibble other) {
        if (other == null) {
            throw new JException.NullValue("Cannot compare with null nibble");
        }
        return this.value < other.value;
    }

    /**
     * Checks if value equals another nibble.
     * 
     * @param other nibble to compare
     * @return true if equal
     */
    public boolean equals(nibble other) {
        if (other == null) {
            return false;
        }
        return this.value == other.value;
    }

    /**
     * Checks if value equals a byte.
     * 
     * @param other byte to compare (only lower 4 bits used)
     * @return true if equal
     */
    public boolean equals(byte other) {
        return this.value == (other & NIBBLE_MASK);
    }

    /**
     * Checks if value is zero.
     * 
     * @return true if value == 0
     */
    public boolean isZero() {
        return this.value == NIBBLE_MIN;
    }

    /**
     * Checks if value is maximum (15).
     * 
     * @return true if value == 15
     */
    public boolean isMax() {
        return this.value == NIBBLE_MAX;
    }

    /**
     * Counts the number of set bits (population count).
     * 
     * @return number of 1 bits
     */
    public int popcount() {
        return Integer.bitCount(this.value);
    }

    /**
     * Gets binary string representation (4 characters).
     * 
     * @return binary string (e.g., "1010")
     */
    public String toBinaryString() {
        return String.format("%4s", Integer.toBinaryString(value)).replace(' ', '0');
    }

    /**
     * Gets hexadecimal string representation (1 character).
     * 
     * @return hex string (e.g., "A")
     */
    public String toHexString() {
        return String.format("%X", value);
    }

    /**
     * Gets detailed information about the nibble.
     * 
     * @return formatted information string
     */
    public String getDetailedInfo() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("╔════════════════════════════════════╗%n"));
        sb.append(String.format("║  Nibble Information                 ║%n"));
        sb.append(String.format("╠════════════════════════════════════╣%n"));
        sb.append(String.format("║ Decimal Value:    %-15d  ║%n", value));
        sb.append(String.format("║ Hexadecimal:      %-15s  ║%n", toHexString()));
        sb.append(String.format("║ Binary:           %-15s  ║%n", toBinaryString()));
        sb.append(String.format("║ High Nibble:      0x%X              ║%n", getHighNibble()));
        sb.append(String.format("║ Low Nibble:       0x%X              ║%n", getLowNibble()));
        sb.append(String.format("║ Bit Count:        %-15d  ║%n", popcount()));
        sb.append(String.format("║ Is Zero:          %-15s  ║%n", isZero()));
        sb.append(String.format("║ Is Max:           %-15s  ║%n", isMax()));
        sb.append(String.format("╚════════════════════════════════════╝%n"));
        return sb.toString();
    }

    /**
     * Gets string representation.
     * 
     * @return formatted nibble information
     */
    @Override
    public String toString() {
        return String.format("Nibble[0x%X (0%s)]", value, toBinaryString());
    }

    /**
     * Converts to legacy string format (binary).
     * 
     * @return binary form (4-character string)
     * @deprecated Use {@link #toBinaryString()} instead
     */
    @Deprecated
    public String toBitForm() {
        return toBinaryString();
    }

    /**
     * Legacy method - kept for backward compatibility.
     * 
     * @param addend value to add
     * @deprecated Use {@link #addInPlace(byte)} instead
     */
    @Deprecated
    public void addition(byte addend) {
        addInPlace(addend);
    }

    /**
     * Utility class for nibble operations.
     */
    public static class NibbleUtils {
        /**
         * Combines two nibbles into a byte.
         * 
         * @param high high nibble (upper 4 bits)
         * @param low  low nibble (lower 4 bits)
         * @return combined byte
         */
        public static byte combinNibbles(byte high, byte low) {
            return (byte) (((high & NIBBLE_MASK) << 4) | (low & NIBBLE_MASK));
        }

        /**
         * Checks if a value fits in a nibble.
         * 
         * @param value value to check
         * @return true if 0-15
         */
        public static boolean fitsInNibble(int value) {
            return value >= NIBBLE_MIN && value <= NIBBLE_MAX;
        }

        /**
         * Checks if two nibbles are equal.
         * 
         * @param a first nibble
         * @param b second nibble
         * @return true if equal
         */
        public static boolean areEqual(byte a, byte b) {
            return (a & NIBBLE_MASK) == (b & NIBBLE_MASK);
        }

        /**
         * Gets maximum value for 4 bits.
         * 
         * @return 15
         */
        public static byte getMaxValue() {
            return NIBBLE_MAX;
        }

        /**
         * Gets minimum value for 4 bits.
         * 
         * @return 0
         */
        public static byte getMinValue() {
            return NIBBLE_MIN;
        }
    }
}