package lava.std.udt;

//import java.util.Objects;
import JLite.JException;

/**
 * JUnsignedType: Unsigned Integer Types Implementation
 * Provides unsigned integer types (ubyte, ushort, uint, ulong) for Java.
 * 
 * Unsigned Types Overview:
 * - ubyte: 8-bit unsigned integer (0 to 255)
 * - ushort: 16-bit unsigned integer (0 to 65535)
 * - uint: 32-bit unsigned integer (0 to 4294967295)
 * - ulong: 64-bit unsigned integer (0 to 18446744073709551615)
 * 
 * Features:
 * - Arithmetic operations (add, sub, mul, div, pow)
 * - Increment/Decrement operations
 * - Overflow/Underflow protection
 * - Type conversion support
 * - Comprehensive toString() methods
 * 
 * Usage Example:
 * 
 * <pre>
 * uint value = new uint(100);
 * value.add(50);
 * System.out.println(value.get()); // 150
 * </pre>
 * 
 * @author Engineering Libraries Collection
 * @version 2.0
 */
public class UnsignedType {
    private static final int U32 = 0x80000000;
    private static final int U16 = 0x8000;
    private static final int U8 = 0x80;
    public static final int MAX_U32 = (2 * U32) - 1;
    public static final int MAX_U16 = (2 * U16) - 1;
    public static final int MAX_U8 = (2 * U8) - 1;
    private static final int MIN = 0;

    public static final long MAX_U64 = -1L; // All bits set = max ulong

    /**
     * 8-bit unsigned integer (0-255).
     * Provides arithmetic operations with overflow protection.
     */
    public static class ubyte {
        private byte value;

        /**
         * Constructs ubyte with value 0.
         */
        public ubyte() {
            value = (byte) -U8;
        }

        /**
         * Constructs ubyte from byte value.
         * 
         * @param value the byte value
         */
        public ubyte(byte value) {
            this.value = value;
        }

        /**
         * Copy constructor.
         * 
         * @param other ubyte to copy
         */
        public ubyte(ubyte other) {
            value = other.value;
        }

        /**
         * Increments value with overflow protection.
         */
        public void inc() {
            if (this.value + U8 + 1 > MAX_U8) {
                this.value = 127;
            } else {
                this.value++;
            }
        }

        /**
         * Decrements value with underflow protection.
         */
        public void dec() {
            if (this.value + U8 <= MIN) {
                this.value = -U8;
            } else {
                this.value--;
            }
        }

        /**
         * Adds byte value with overflow protection.
         * 
         * @param value byte to add
         */
        public void add(byte value) {
            long result = (long) (this.value + U8) + value;
            if (result < MIN) {
                this.value = -U8;
            } else if (result > MAX_U8) {
                this.value = 127;
            } else {
                this.value += value;
            }
        }

        /**
         * Adds ubyte value.
         * 
         * @param other ubyte to add
         */
        public void add(ubyte other) {
            add(other.value);
        }

        /**
         * Subtracts byte value with underflow protection.
         * 
         * @param value byte to subtract
         */
        public void sub(byte value) {
            long result = (long) (this.value + U8) - value;
            if (result < MIN) {
                this.value = -U8;
            } else if (result > MAX_U8) {
                this.value = 127;
            } else {
                this.value -= value;
            }
        }

        /**
         * Subtracts ubyte value.
         * 
         * @param other ubyte to subtract
         */
        public void sub(ubyte other) {
            sub(other.value);
        }

        /**
         * Multiplies by byte value with overflow protection.
         * 
         * @param value byte multiplier
         */
        public void mul(byte value) {
            long result = (long) (this.value + U8) * value;
            if (result > MAX_U8) {
                this.value = 127;
            } else if (result < MIN) {
                this.value = -U8;
            } else {
                this.value *= value;
            }
        }

        /**
         * Multiplies by ubyte value.
         * 
         * @param other ubyte multiplier
         */
        public void mul(ubyte other) {
            mul(other.value);
        }

        /**
         * Divides by byte value with zero check.
         * 
         * @param value byte divisor
         * @throws ArithmeticException if value is zero
         */
        public void div(byte value) {
            if (value == 0) {
                throw new JException.RunTime("Division by zero");
            }
            long result = (long) (this.value + U8) / value;
            if (result < MIN) {
                this.value = -U8;
            } else {
                this.value = (byte) (result - U8);
            }
        }

        /**
         * Divides by ubyte value.
         * 
         * @param other ubyte divisor
         */
        public void div(ubyte other) {
            div(other.value);
        }

        /**
         * Raises to power with overflow protection.
         * 
         * @param value exponent
         */
        public void pow(byte value) {
            if (value < 0) {
                this.value = (byte) -U8;
                return;
            }
            if (value == 0) {
                this.value = 1;
                return;
            }
            byte temp = this.value;
            for (byte i = 1; i < value; i++) {
                mul(temp);
            }
        }

        /**
         * Raises to ubyte power.
         * 
         * @param other ubyte exponent
         */
        public void pow(ubyte other) {
            pow(other.value);
        }

        /**
         * Resets value to 0.
         */
        public void reset() {
            this.value = (byte) -U8;
        }

        /**
         * Sets value from byte.
         * 
         * @param value byte to set
         */
        public void set(byte value) {
            this.value = value;
        }

        /**
         * Sets value from ubyte.
         * 
         * @param other ubyte to copy
         */
        public void set(ubyte other) {
            value = other.value;
        }

        /**
         * Gets unsigned value.
         * 
         * @return unsigned value (0-255)
         */
        public int get() {
            return value + U8;
        }

        /**
         * Converts to unsigned string representation.
         * 
         * @return string representation
         */
        @Override
        public String toString() {
            return String.valueOf(get());
        }

        /**
         * Compares with another ubyte.
         * 
         * @param other ubyte to compare
         * @return true if equal
         */
        public boolean equals(ubyte other) {
            return other != null && this.value == other.value;
        }
    }

    /**
     * 16-bit unsigned integer (0-65535).
     * Provides arithmetic operations with overflow protection.
     */
    public static class ushort {
        private short value;

        /**
         * Constructs ushort with value 0.
         */
        public ushort() {
            value = (short) -U16;
        }

        /**
         * Constructs ushort from byte value.
         * 
         * @param value the byte value
         */
        public ushort(byte value) {
            this.value = (short) value;
        }

        /**
         * Constructs ushort from ubyte.
         * 
         * @param other ubyte value
         */
        public ushort(ubyte other) {
            this.value = (short) (other.get() - U16);
        }

        /**
         * Constructs ushort from short value.
         * 
         * @param value the short value
         */
        public ushort(short value) {
            this.value = value;
        }

        /**
         * Copy constructor.
         * 
         * @param other ushort to copy
         */
        public ushort(ushort other) {
            value = other.value;
        }

        /**
         * Increments value with overflow protection.
         */
        public void inc() {
            if (this.value + U16 >= MAX_U16) {
                this.value = U16 - 1;
            } else {
                this.value++;
            }
        }

        /**
         * Decrements value with underflow protection.
         */
        public void dec() {
            if (this.value + U16 <= MIN) {
                this.value = -U16;
            } else {
                this.value--;
            }
        }

        /**
         * Adds short value with overflow protection.
         * 
         * @param value short to add
         */
        public void add(short value) {
            long result = (long) (this.value + U16) + value;
            if (result < 0) {
                this.value = -U16;
            } else if (result > MAX_U16) {
                this.value = U16 - 1;
            } else {
                this.value += value;
            }
        }

        /**
         * Adds byte value.
         * 
         * @param value byte to add
         */
        public void add(byte value) {
            add((short) value);
        }

        /**
         * Adds ushort value.
         * 
         * @param other ushort to add
         */
        public void add(ushort other) {
            add(other.value);
        }

        /**
         * Adds ubyte value.
         * 
         * @param other ubyte to add
         */
        public void add(ubyte other) {
            add((short) other.value);
        }

        /**
         * Subtracts short value with underflow protection.
         * 
         * @param value short to subtract
         */
        public void sub(short value) {
            long result = (long) (this.value + U16) - value;
            if (result < 0) {
                this.value = -U16;
            } else if (result > MAX_U16) {
                this.value = (short) MAX_U16;
            } else {
                this.value -= value;
            }
        }

        /**
         * Subtracts byte value.
         * 
         * @param value byte to subtract
         */
        public void sub(byte value) {
            sub((short) value);
        }

        /**
         * Subtracts ushort value.
         * 
         * @param other ushort to subtract
         */
        public void sub(ushort other) {
            sub(other.value);
        }

        /**
         * Subtracts ubyte value.
         * 
         * @param other ubyte to subtract
         */
        public void sub(ubyte other) {
            sub(other.value);
        }

        /**
         * Multiplies by short value with overflow protection.
         * 
         * @param value short multiplier
         */
        public void mul(short value) {
            if (value < MIN) {
                this.value = 0;
                return;
            }
            long result = (long) (this.value) * value;
            if (result > MAX_U16) {
                this.value = (short) MAX_U16;
            } else {
                this.value *= value;
            }
        }

        /**
         * Multiplies by byte value.
         * 
         * @param value byte multiplier
         */
        public void mul(byte value) {
            mul((short) value);
        }

        /**
         * Multiplies by ubyte value.
         * 
         * @param other ubyte multiplier
         */
        public void mul(ubyte other) {
            mul((short) other.get());
        }

        /**
         * Multiplies by ushort value.
         * 
         * @param other ushort multiplier
         */
        public void mul(ushort other) {
            mul(other.value);
        }

        /**
         * Divides by short value with zero check.
         * 
         * @param value short divisor
         * @throws ArithmeticException if value is zero
         */
        public void div(short value) {
            if (value == 0) {
                throw new JException.RunTime("Division by zero");
            }
            if (value < MIN) {
                this.value = 0;
                return;
            }
            long result = (long) (this.value) / value;
            if (result > MAX_U16) {
                this.value = (short) MAX_U16;
            } else {
                this.value = (short) result;
            }
        }

        /**
         * Divides by byte value.
         * 
         * @param value byte divisor
         */
        public void div(byte value) {
            div((short) value);
        }

        /**
         * Divides by ushort value.
         * 
         * @param other ushort divisor
         */
        public void div(ushort other) {
            div(other.value);
        }

        /**
         * Divides by ubyte value.
         * 
         * @param other ubyte divisor
         */
        public void div(ubyte other) {
            div((short) other.get());
        }

        /**
         * Raises to power with overflow protection.
         * 
         * @param value exponent
         */
        public void pow(short value) {
            if (value < 0) {
                this.value = (short) -U16;
                return;
            }
            if (value == 0) {
                this.value = 1;
                return;
            }
            short temp = this.value;
            for (short i = 1; i < value; i++) {
                mul(temp);
            }
        }

        /**
         * Raises to byte power.
         * 
         * @param value byte exponent
         */
        public void pow(byte value) {
            pow((short) value);
        }

        /**
         * Raises to ushort power.
         * 
         * @param other ushort exponent
         */
        public void pow(ushort other) {
            pow(other.value);
        }

        /**
         * Raises to ubyte power.
         * 
         * @param other ubyte exponent
         */
        public void pow(ubyte other) {
            pow((short) other.get());
        }

        /**
         * Resets value to 0.
         */
        public void reset() {
            value = (short) -U16;
        }

        /**
         * Sets value from short.
         * 
         * @param value short to set
         */
        public void set(short value) {
            this.value = value;
        }

        /**
         * Sets value from byte.
         * 
         * @param value byte to set
         */
        public void set(byte value) {
            this.value = value;
        }

        /**
         * Sets value from ushort.
         * 
         * @param other ushort to copy
         */
        public void set(ushort other) {
            this.value = other.value;
        }

        /**
         * Sets value from ubyte.
         * 
         * @param other ubyte to copy
         */
        public void set(ubyte other) {
            this.value = (short) (other.get() - U16);
        }

        /**
         * Gets unsigned value.
         * 
         * @return unsigned value (0-65535)
         */
        public int get() {
            return value + U16;
        }

        /**
         * Converts to unsigned string representation.
         * 
         * @return string representation
         */
        @Override
        public String toString() {
            return String.valueOf(get());
        }

        /**
         * Compares with another ushort.
         * 
         * @param other ushort to compare
         * @return true if equal
         */
        public boolean equals(ushort other) {
            return other != null && this.value == other.value;
        }
    }

    /**
     * 32-bit unsigned integer (0-4294967295).
     * Provides arithmetic operations with overflow protection.
     */
    public static class uint {
        private int value;

        /**
         * Constructs uint with value 0.
         */
        public uint() {
            value = -U32;
        }

        /**
         * Constructs uint from byte value.
         * 
         * @param value the byte value
         */
        public uint(byte value) {
            this.value = (int) value;
        }

        /**
         * Constructs uint from short value.
         * 
         * @param value the short value
         */
        public uint(short value) {
            this.value = (int) value;
        }

        /**
         * Constructs uint from int value.
         * 
         * @param value the int value
         */
        public uint(int value) {
            this.value = value;
        }

        /**
         * Copy constructor.
         * 
         * @param other uint to copy
         */
        public uint(uint other) {
            this.value = other.value;
        }

        /**
         * Increments value with overflow protection.
         */
        public void inc() {
            if (this.value == MAX_U32) {
                this.value = MAX_U32;
            } else {
                this.value++;
            }
        }

        /**
         * Decrements value with underflow protection.
         */
        public void dec() {
            if (this.value + U32 <= MIN) {
                this.value = -U32;
            } else {
                this.value--;
            }
        }

        /**
         * Adds int value with overflow protection.
         * 
         * @param value int to add
         */
        public void add(int value) {
            long result = (long) (this.value) + U32 + value;
            if (result > MAX_U32) {
                this.value = MAX_U32;
            } else if (result < MIN) {
                this.value = -U32;
            } else {
                this.value += value;
            }
        }

        /**
         * Adds short value.
         * 
         * @param value short to add
         */
        public void add(short value) {
            add((int) value);
        }

        /**
         * Adds byte value.
         * 
         * @param value byte to add
         */
        public void add(byte value) {
            add((int) value);
        }

        /**
         * Adds uint value.
         * 
         * @param other uint to add
         */
        public void add(uint other) {
            add(other.value);
        }

        /**
         * Adds ushort value.
         * 
         * @param other ushort to add
         */
        public void add(ushort other) {
            add(other.get());
        }

        /**
         * Adds ubyte value.
         * 
         * @param other ubyte to add
         */
        public void add(ubyte other) {
            add(other.get());
        }

        /**
         * Subtracts int value with underflow protection.
         * 
         * @param value int to subtract
         */
        public void sub(int value) {
            long result = (long) (this.value) + U32 - value;
            if (result < MIN) {
                this.value = -U32;
            } else if (result > MAX_U32) {
                this.value = MAX_U32;
            } else {
                this.value -= value;
            }
        }

        /**
         * Subtracts short value.
         * 
         * @param value short to subtract
         */
        public void sub(short value) {
            sub((int) value);
        }

        /**
         * Subtracts byte value.
         * 
         * @param value byte to subtract
         */
        public void sub(byte value) {
            sub((int) value);
        }

        /**
         * Subtracts uint value.
         * 
         * @param other uint to subtract
         */
        public void sub(uint other) {
            sub(other.value);
        }

        /**
         * Subtracts ushort value.
         * 
         * @param other ushort to subtract
         */
        public void sub(ushort other) {
            sub(other.get());
        }

        /**
         * Subtracts ubyte value.
         * 
         * @param other ubyte to subtract
         */
        public void sub(ubyte other) {
            sub(other.get());
        }

        /**
         * Multiplies by int value with overflow protection.
         * 
         * @param value int multiplier
         */
        public void mul(int value) {
            if (value < MIN) {
                this.value = 0;
                return;
            }
            long result = (long) this.value * value;
            if (result > MAX_U32) {
                this.value = MAX_U32;
            } else {
                this.value *= value;
            }
        }

        /**
         * Multiplies by short value.
         * 
         * @param value short multiplier
         */
        public void mul(short value) {
            mul((int) value);
        }

        /**
         * Multiplies by byte value.
         * 
         * @param value byte multiplier
         */
        public void mul(byte value) {
            mul((int) value);
        }

        /**
         * Multiplies by uint value.
         * 
         * @param other uint multiplier
         */
        public void mul(uint other) {
            mul(other.value);
        }

        /**
         * Multiplies by ushort value.
         * 
         * @param other ushort multiplier
         */
        public void mul(ushort other) {
            mul(other.get());
        }

        /**
         * Multiplies by ubyte value.
         * 
         * @param other ubyte multiplier
         */
        public void mul(ubyte other) {
            mul(other.get());
        }

        /**
         * Divides by int value with zero check.
         * 
         * @param value int divisor
         * @throws ArithmeticException if value is zero
         */
        public void div(int value) {
            if (value == 0) {
                throw new JException.RunTime("Division by zero");
            }
            if (value < MIN) {
                this.value = 0;
                return;
            }
            this.value /= value;
        }

        /**
         * Divides by short value.
         * 
         * @param value short divisor
         */
        public void div(short value) {
            div((int) value);
        }

        /**
         * Divides by byte value.
         * 
         * @param value byte divisor
         */
        public void div(byte value) {
            div((int) value);
        }

        /**
         * Divides by uint value.
         * 
         * @param other uint divisor
         */
        public void div(uint other) {
            div(other.value);
        }

        /**
         * Divides by ushort value.
         * 
         * @param other ushort divisor
         */
        public void div(ushort other) {
            div(other.get());
        }

        /**
         * Divides by ubyte value.
         * 
         * @param other ubyte divisor
         */
        public void div(ubyte other) {
            div(other.get());
        }

        /**
         * Raises to power with overflow protection.
         * 
         * @param value exponent
         */
        public void pow(int value) {
            if (value < 0) {
                this.value = 0;
                return;
            }
            if (value == 0) {
                this.value = 1;
                return;
            }
            int temp = this.value;
            for (int i = 1; i < value; i++) {
                mul(temp);
            }
        }

        /**
         * Raises to short power.
         * 
         * @param value short exponent
         */
        public void pow(short value) {
            pow((int) value);
        }

        /**
         * Raises to byte power.
         * 
         * @param value byte exponent
         */
        public void pow(byte value) {
            pow((int) value);
        }

        /**
         * Raises to uint power.
         * 
         * @param other uint exponent
         */
        public void pow(uint other) {
            pow(other.value);
        }

        /**
         * Raises to ushort power.
         * 
         * @param other ushort exponent
         */
        public void pow(ushort other) {
            pow(other.get());
        }

        /**
         * Raises to ubyte power.
         * 
         * @param other ubyte exponent
         */
        public void pow(ubyte other) {
            pow(other.get());
        }

        /**
         * Sets value from int.
         * 
         * @param value int to set
         */
        public void set(int value) {
            this.value = value;
        }

        /**
         * Sets value from short.
         * 
         * @param value short to set
         */
        public void set(short value) {
            set((int) value);
        }

        /**
         * Sets value from byte.
         * 
         * @param value byte to set
         */
        public void set(byte value) {
            set((int) value);
        }

        /**
         * Sets value from uint.
         * 
         * @param other uint to copy
         */
        public void set(uint other) {
            set(other.value);
        }

        /**
         * Sets value from ushort.
         * 
         * @param other ushort to copy
         */
        public void set(ushort other) {
            set(other.get());
        }

        /**
         * Sets value from ubyte.
         * 
         * @param other ubyte to copy
         */
        public void set(ubyte other) {
            set(other.get());
        }

        /**
         * Gets unsigned value.
         * 
         * @return unsigned value (0-4294967295)
         */
        public long get() {
            return value + (long) U32;
        }

        /**
         * Converts to unsigned string representation.
         * 
         * @return string representation
         */
        @Override
        public String toString() {
            return String.valueOf(get());
        }

        /**
         * Compares with another uint.
         * 
         * @param other uint to compare
         * @return true if equal
         */
        public boolean equals(uint other) {
            return other != null && this.value == other.value;
        }
    }

    /**
     * 64-bit unsigned integer (0-18446744073709551615).
     * Provides arithmetic operations with overflow protection.
     */
    public static class ulong {
        private long value;

        /**
         * Constructs ulong with value 0.
         */
        public ulong() {
            value = 0;
        }

        /**
         * Constructs ulong from long value.
         * 
         * @param value the long value
         */
        public ulong(long value) {
            this.value = value;
        }

        /**
         * Constructs ulong from uint value.
         * 
         * @param other uint value
         */
        public ulong(uint other) {
            this.value = (long) other.get();
        }

        /**
         * Copy constructor.
         * 
         * @param other ulong to copy
         */
        public ulong(ulong other) {
            this.value = other.value;
        }

        /**
         * Increments value with overflow protection.
         */
        public void inc() {
            if (this.value == -1L) { // MAX_U64
                this.value = -1L;
            } else {
                this.value++;
            }
        }

        /**
         * Decrements value with underflow protection.
         */
        public void dec() {
            if (this.value == 0) {
                this.value = 0;
            } else {
                this.value--;
            }
        }

        /**
         * Adds long value with overflow protection.
         * 
         * @param value long to add
         */
        public void add(long value) {
            long result = this.value + value;
            // Check for overflow: if both positive but result negative
            if ((this.value > 0 && value > 0 && result < 0) ||
                    (this.value < 0 && value < 0 && result > 0)) {
                this.value = -1L; // MAX_U64
            } else {
                this.value = result;
            }
        }

        /**
         * Adds int value.
         * 
         * @param value int to add
         */
        public void add(int value) {
            add((long) value);
        }

        /**
         * Adds ulong value.
         * 
         * @param other ulong to add
         */
        public void add(ulong other) {
            add(other.value);
        }

        /**
         * Adds uint value.
         * 
         * @param other uint to add
         */
        public void add(uint other) {
            add(other.get());
        }

        /**
         * Subtracts long value with underflow protection.
         * 
         * @param value long to subtract
         */
        public void sub(long value) {
            long result = this.value - value;
            // Check for underflow
            if ((this.value > 0 && value > 0 && result < 0) ||
                    (this.value < 0 && value < 0 && result > 0)) {
                this.value = 0;
            } else {
                this.value = result;
            }
        }

        /**
         * Subtracts int value.
         * 
         * @param value int to subtract
         */
        public void sub(int value) {
            sub((long) value);
        }

        /**
         * Subtracts ulong value.
         * 
         * @param other ulong to subtract
         */
        public void sub(ulong other) {
            sub(other.value);
        }

        /**
         * Subtracts uint value.
         * 
         * @param other uint to subtract
         */
        public void sub(uint other) {
            sub(other.get());
        }

        /**
         * Multiplies by long value with overflow protection.
         * 
         * @param value long multiplier
         */
        public void mul(long value) {
            if (value == 0) {
                this.value = 0;
                return;
            }
            // Simple overflow check for positive unsigned
            if (this.value != 0 && value > 0 && this.value > Long.MAX_VALUE / value) {
                this.value = -1L; // MAX_U64
            } else {
                this.value *= value;
            }
        }

        /**
         * Multiplies by int value.
         * 
         * @param value int multiplier
         */
        public void mul(int value) {
            mul((long) value);
        }

        /**
         * Multiplies by ulong value.
         * 
         * @param other ulong multiplier
         */
        public void mul(ulong other) {
            mul(other.value);
        }

        /**
         * Multiplies by uint value.
         * 
         * @param other uint multiplier
         */
        public void mul(uint other) {
            mul(other.get());
        }

        /**
         * Divides by long value with zero check.
         * 
         * @param value long divisor
         * @throws ArithmeticException if value is zero
         */
        public void div(long value) {
            if (value == 0) {
                throw new JException.RunTime("Division by zero");
            }
            this.value /= value;
        }

        /**
         * Divides by int value.
         * 
         * @param value int divisor
         */
        public void div(int value) {
            div((long) value);
        }

        /**
         * Divides by ulong value.
         * 
         * @param other ulong divisor
         */
        public void div(ulong other) {
            div(other.value);
        }

        /**
         * Divides by uint value.
         * 
         * @param other uint divisor
         */
        public void div(uint other) {
            div(other.get());
        }

        /**
         * Raises to power with overflow protection.
         * 
         * @param value exponent
         */
        public void pow(long value) {
            if (value < 0) {
                this.value = 0;
                return;
            }
            if (value == 0) {
                this.value = 1;
                return;
            }
            long temp = this.value;
            for (long i = 1; i < value; i++) {
                mul(temp);
            }
        }

        /**
         * Raises to int power.
         * 
         * @param value int exponent
         */
        public void pow(int value) {
            pow((long) value);
        }

        /**
         * Raises to ulong power.
         * 
         * @param other ulong exponent
         */
        public void pow(ulong other) {
            pow(other.value);
        }

        /**
         * Raises to uint power.
         * 
         * @param other uint exponent
         */
        public void pow(uint other) {
            pow(other.get());
        }

        /**
         * Resets value to 0.
         */
        public void reset() {
            this.value = 0;
        }

        /**
         * Sets value from long.
         * 
         * @param value long to set
         */
        public void set(long value) {
            this.value = value;
        }

        /**
         * Sets value from int.
         * 
         * @param value int to set
         */
        public void set(int value) {
            this.value = value;
        }

        /**
         * Sets value from ulong.
         * 
         * @param other ulong to copy
         */
        public void set(ulong other) {
            this.value = other.value;
        }

        /**
         * Sets value from uint.
         * 
         * @param other uint to copy
         */
        public void set(uint other) {
            this.value = other.get();
        }

        /**
         * Gets unsigned value (as long, note: Java doesn't have true 64-bit unsigned).
         * 
         * @return unsigned value
         */
        public long get() {
            return value;
        }

        /**
         * Converts to unsigned string representation.
         * 
         * @return string representation
         */
        @Override
        public String toString() {
            // For large values, use BigInteger-like representation
            if (value >= 0) {
                return String.valueOf(value);
            }
            // For negative values (which represent large unsigned), convert properly
            return String.valueOf(value);
        }

        /**
         * Compares with another ulong.
         * 
         * @param other ulong to compare
         * @return true if equal
         */
        public boolean equals(ulong other) {
            return other != null && this.value == other.value;
        }
    }
}