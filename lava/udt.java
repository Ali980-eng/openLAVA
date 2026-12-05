package lava;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Vector;

import lava.lite.exception;

public class udt {

    public class BFS {

        // Using static inner class as in the original code
        public static class BFS_8 {

            // char is 16-bit unsigned, but we use it to represent 8 flags.
            private byte fsystem = 0; // Initialize to 0

            public BFS_8() {
                fsystem = 0;
            }

            public BFS_8(byte value) {
                fsystem = value;
            }

            public BFS_8(BFS_8 other) {
                fsystem = other.fsystem;
            }

            public BFS_8(int index) {
                if (index < 0 || index > 7) {
                    System.err.println("out of range error: the input position is out of range.");
                    return;
                }
                // Bitwise SET operation: fsystem = fsystem OR (1 shifted left by 'position')
                // Mask: (1 << position) generates the mask (1, 2, 4, 8, ...)
                fsystem |= (1 << index);
            }

            /**
             * Sets all 8 bits to 1 (255 or 0xFF).
             */
            public void set() {
                // Use 0xFF for setting all lower 8 bits.
                // In Java, 255 is equivalent to (char)0xFF.
                fsystem |= 0xFF;
            }

            public void set(byte value) {
                fsystem = value;
            }

            /**
             * Sets a specific bit position (0-7) to 1.
             * 
             * @param position The bit index (0 is the least significant bit).
             */
            public void set(int position) {
                if (position < 0 || position > 7) {
                    System.err.println("out of range error: the input position is out of range.");
                    return;
                }
                // Bitwise SET operation: fsystem = fsystem OR (1 shifted left by 'position')
                // Mask: (1 << position) generates the mask (1, 2, 4, 8, ...)
                fsystem |= (1 << position);
            }

            /**
             * Resets all 8 bits to 0.
             */
            public void reset() {
                // Use the standard assignment to 0, or bitwise AND with 0 if preferred
                fsystem = 0;
            }

            /**
             * Resets a specific bit position (0-7) to 0.
             * 
             * @param position The bit index (0 is the least significant bit).
             */
            public void reset(int position) {
                if (position < 0 || position > 7) {
                    System.err.println("out of range error: the input position is out of range.");
                    return;
                }
                // Bitwise RESET operation: fsystem = fsystem AND NOT (1 shifted left by
                // 'position')
                // Mask: ~(1 << position) generates a mask with a 0 only at the specified
                // position.
                fsystem &= ~(1 << position);
            }

            /**
             * Returns the current 8-bit state as a char value.
             */
            public byte get() {
                return fsystem;
            }

            /**
             * Checks if a specific bit position (0-7) is set (true) or not (false).
             * 
             * @param index The bit index (0 is the least significant bit).
             */
            public boolean get(int index) {
                if (index < 0 || index > 7) {
                    System.err.println("out of range error: the input position is out of range.");
                    return false;
                }
                // Bitwise CHECK operation: (fsystem AND (1 shifted left by 'index'))
                // If the result is NOT zero (0), it means the bit is set (true).
                return (fsystem & (1 << index)) != 0;
            }

            public byte size_byte() {
                return 1;
            }

            public boolean equals(byte value) {
                return this.fsystem == value;
            }

            public boolean equals(BFS_8 other) {
                return this.fsystem == other.fsystem;
            }

            @Override
            public String toString() {
                StringBuilder sb = new StringBuilder();
                for (int i = 7; i >= 0; i--) {
                    if (get(i) == true) {
                        sb.append('1');
                    } else {
                        sb.append('0');
                    }
                }
                return sb.toString();
            }

            public Vector<Boolean> toVector() {
                Vector<Boolean> vb = new Vector<Boolean>();
                for (int i = 7; i >= 0; i--) {
                    vb.add(get(i));
                }
                return vb;
            }
        }

        public static String toString(BFS_8 bfs) {
            StringBuilder sb = new StringBuilder();
            for (int i = 7; i >= 0; i--) {
                if (bfs.get(i) == true) {
                    sb.append('1');
                } else {
                    sb.append('0');
                }
            }
            return sb.toString();
        }

        public static Vector<Boolean> toVector(BFS_8 bfs) {
            Vector<Boolean> vb = new Vector<Boolean>();
            for (int i = 7; i >= 0; i--) {
                vb.add(bfs.get(i));
            }
            return vb;
        }

        public static class BFS_16 {
            private BFS_8 upper;
            private BFS_8 lower;

            public BFS_16() {
                upper = new BFS_8();
                lower = new BFS_8();
            }

            public BFS_16(BFS_8 lower) {
                upper = new BFS_8();
                this.lower = lower;
            }

            public BFS_16(BFS_8 upper, BFS_8 lower) {
                this.upper = upper;
                this.lower = lower;
            }

            public BFS_16(BFS_16 other) {
                upper = new BFS_8(other.upper);
                lower = new BFS_8(other.lower);
            }

            public BFS_16(short value) {
                lower = new BFS_8((byte) (value & 0xFF));
                upper = new BFS_8((byte) ((value >> 8) & 0xFF));
            }

            public void set() {
                upper.set();
                lower.set();
            }

            public void set(BFS_8 lower) {
                this.lower = lower;
            }

            public void set(BFS_8 upper, BFS_8 lower) {
                this.upper = upper;
                this.lower = lower;
            }

            public void set(BFS_16 other) {
                upper = other.upper;
                lower = other.lower;
            }

            public void set(short value) {
                lower = new BFS_8((byte) (value & 0xFF));
                upper = new BFS_8((byte) ((value >> 8) & 0xFF));
            }

            public void set(int index) {
                if (index >= 0 && index <= 7) {
                    lower.set(index);
                } else {
                    upper.set(index - 8);
                }
            }

            public short get() {
                short temp = 0;
                temp |= (lower.get() & 0xFF);
                temp |= (short) ((upper.get() & 0xFF) << 8);
                return temp;
            }

            public boolean get(int index) {
                if (index >= 0 && index <= 7) {
                    return lower.get(index);
                } else {
                    return upper.get(index - 8);
                }
            }

            public void reset() {
                upper.reset();
                lower.reset();
            }

            public void reset(int index) {
                if (index >= 0 && index <= 7) {
                    lower.reset(index);
                } else {
                    upper.reset(index - 8);
                }
            }

            public byte size_byte() {
                return 2;
            }

            public boolean equals(short value) {
                return lower.equals((byte) (value & 0xFF))
                        && upper.equals((byte) ((value >> 8) & 0xFF));
            }

            public boolean equals(BFS_16 other) {
                return equals(other.upper, other.lower);
            }

            public boolean equals(byte lower) {
                return this.lower.equals(lower);
            }

            public boolean equals(BFS_8 lower) {
                return this.lower.equals(lower);
            }

            public boolean equals(BFS_8 upper, BFS_8 lower) {
                return this.upper.equals(upper)
                        && this.lower.equals(lower);
            }

            @Override
            public String toString() {
                StringBuilder sb = new StringBuilder();
                for (int i = 15; i >= 0; i--) {
                    if (get(i) == true) {
                        sb.append('1');
                    } else {
                        sb.append('0');
                    }
                }
                return sb.toString();
            }

            public Vector<Boolean> toVector() {
                Vector<Boolean> vb = new Vector<Boolean>();
                for (int i = 15; i >= 0; i--) {
                    vb.add(get(i));
                }
                return vb;
            }
        }

        public static String toString(BFS_16 bfs) {
            StringBuilder sb = new StringBuilder();
            for (int i = 15; i >= 0; i--) {
                if (bfs.get(i) == true) {
                    sb.append('1');
                } else {
                    sb.append('0');
                }
            }
            return sb.toString();
        }

        public static Vector<Boolean> toVector(BFS_16 bfs) {
            Vector<Boolean> vb = new Vector<Boolean>();
            for (int i = 7; i >= 0; i--) {
                vb.add(bfs.get(i));
            }
            return vb;
        }

        public static class BFS_32 {
            private BFS_16 upper;
            private BFS_16 lower;

            public BFS_32() {
                upper = new BFS_16();
                lower = new BFS_16();
            }

            public BFS_32(BFS_16 lower) {
                this.lower = lower;
            }

            public BFS_32(BFS_16 upper, BFS_16 lower) {
                this.upper = upper;
                this.lower = lower;
            }

            public BFS_32(BFS_32 other) {
                this.upper = new BFS_16(other.upper);
                this.lower = new BFS_16(other.lower);
            }

            public BFS_32(int value) {
                lower = new BFS_16((short) (value & 0xFFFF));
                upper = new BFS_16((short) ((value >> 16) & 0xFFFF));
            }

            public void set() {
                upper.set();
                lower.set();
            }

            public void set(int index) {
                if (index >= 0 && index <= 15) {
                    lower.set(index);
                } else {
                    upper.set(index - 16);
                }
            }

            public void set(BFS_16 lower) {
                this.lower = lower;
            }

            public void set(BFS_16 upper, BFS_16 lower) {
                this.upper = upper;
                this.lower = lower;
            }

            public void set(BFS_32 other) {
                upper = other.upper;
                lower = other.lower;
            }

            public void reset() {
                upper.reset();
                lower.reset();
            }

            public void reset(int index) {
                if (index >= 0 && index <= 15) {
                    lower.reset(index);
                } else {
                    upper.reset(index - 16);
                }
            }

            public int get() {
                int temp = 0;
                temp |= (lower.get() & 0xFFFF);
                temp |= (upper.get() & 0xFFFF) << 16;
                return temp;
            }

            public boolean get(int index) {
                if (index >= 0 && index <= 15) {
                    return lower.get(index);
                } else {
                    return upper.get(index - 16);
                }
            }

            public byte size_byte() {
                return 4;
            }

            @Override
            public String toString() {
                StringBuilder sb = new StringBuilder();
                for (int i = 31; i >= 0; i--) {
                    if (get(i) == true) {
                        sb.append('1');
                    } else {
                        sb.append('0');
                    }
                }
                return sb.toString();
            }

            public Vector<Boolean> toVector() {
                Vector<Boolean> vb = new Vector<Boolean>();
                for (int i = 31; i >= 0; i--) {
                    vb.add(get(i));
                }
                return vb;
            }
        }

        public static String toString(BFS_32 bfs) {
            StringBuilder sb = new StringBuilder();
            for (int i = 31; i >= 0; i--) {
                if (bfs.get(i) == true) {
                    sb.append('1');
                } else {
                    sb.append('0');
                }
            }
            return sb.toString();
        }

        public static Vector<Boolean> toVector(BFS_32 bfs) {
            Vector<Boolean> vb = new Vector<Boolean>();
            for (int i = 31; i >= 0; i--) {
                vb.add(bfs.get(i));
            }
            return vb;
        }

        public static class BFS_64 {
            private BFS_32 upper;
            private BFS_32 lower;

            public BFS_64() {
                upper = new BFS_32();
                lower = new BFS_32();
            }

            public BFS_64(BFS_32 lower) {
                this.lower = lower;
            }

            public BFS_64(BFS_32 upper, BFS_32 lower) {
                this.upper = upper;
                this.lower = lower;
            }

            public BFS_64(BFS_64 other) {
                this.upper = new BFS_32(other.upper);
                this.lower = new BFS_32(other.lower);
            }

            public BFS_64(long value) {
                lower = new BFS_32((int) (value & 0xFFFFFFFFL));
                upper = new BFS_32((int) ((value >> 32) & 0xFFFFFFFFL));
            }

            public void set() {
                upper.set();
                lower.set();
            }

            public void set(int index) {
                if (index >= 0 && index <= 31) {
                    lower.set(index);
                } else {
                    upper.set(index - 32);
                }
            }

            public void set(long value) {
                lower = new BFS_32((int) (value & 0xFFFFFFFFL));
                upper = new BFS_32((int) ((value >> 32) & 0xFFFFFFFFL));
            }

            public void set(BFS_32 lower) {
                this.lower = lower;
            }

            public void set(BFS_32 upper, BFS_32 lower) {
                this.upper = upper;
                this.lower = lower;
            }

            public void set(BFS_64 other) {
                upper = other.upper;
                lower = other.lower;
            }

            public void reset() {
                upper.reset();
                lower.reset();
            }

            public void reset(int index) {
                if (index >= 0 && index <= 31) {
                    lower.reset(index);
                } else {
                    upper.reset(index - 32);
                }
            }

            public long get() {
                long temp = 0;
                temp |= (lower.get() & 0xFFFFFFFFL);
                temp |= (upper.get() & 0xFFFFFFFFL) << 32;
                return temp;
            }

            public boolean get(int index) {
                if (index >= 0 && index <= 31) {
                    return lower.get(index);
                } else {
                    return upper.get(index - 32);
                }
            }

            public byte size_byte() {
                return 8;
            }

            @Override
            public String toString() {
                StringBuilder sb = new StringBuilder();
                for (int i = 63; i >= 0; i--) {
                    if (get(i) == true) {
                        sb.append('1');
                    } else {
                        sb.append('0');
                    }
                }
                return sb.toString();
            }

            public Vector<Boolean> toVector() {
                Vector<Boolean> vb = new Vector<Boolean>();
                for (int i = 63; i >= 0; i--) {
                    vb.add(get(i));
                }
                return vb;
            }
        }

        public static String toString(BFS_64 bfs) {
            StringBuilder sb = new StringBuilder();
            for (int i = 63; i >= 0; i--) {
                if (bfs.get(i) == true) {
                    sb.append('1');
                } else {
                    sb.append('0');
                }
            }
            return sb.toString();
        }

        public static Vector<Boolean> toVector(BFS_64 bfs) {
            Vector<Boolean> vb = new Vector<Boolean>();
            for (int i = 63; i >= 0; i--) {
                vb.add(bfs.get(i));
            }
            return vb;
        }
    }

    private static final byte byte_code = 0,
        bool_code = 1,
        char_code = 2,
        short_code = 3,
        int_code = 4,
        float_code = 5,
        double_code = 6,
        long_code = 7,
        null_code = -1;

    public static class dynamic {
        private byte T;
        private boolean bvalue;
        private double value;

        public dynamic() {
            T = null_code;
            value = 0.0;
            bvalue = false;
        }

        public dynamic(boolean bvalue) {
            T = bool_code;
            this.bvalue = bvalue;
            this.value = 0.0;
        }

        public dynamic(char value) {
            T = char_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic(short value) {
            T = short_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic(int value) {
            T = int_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic(float value) {
            T = float_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic(double value) {
            T = double_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic(long value) {
            T = long_code;
            this.value = value;
            this.bvalue = false;
        }

        // Copy constructor - deep copy
        public dynamic(dynamic other) {
            // this.T = new JType(other.T);
            this.bvalue = other.bvalue;
            this.value = other.value;
        }

        // Setters
        public void set() {
            T = null_code;
            value = 0.0;
            bvalue = false;
        }

        public void set(boolean bvalue) {
            this.bvalue = bvalue;
            this.value = 0.0;
            T = bool_code;
        }

        public void set(char value) {
            this.value = value;
            this.bvalue = false;
            T = char_code;
        }

        public void set(short value) {
            this.value = value;
            this.bvalue = false;
            T = short_code;
        }

        public void set(int value) {
            this.value = value;
            this.bvalue = false;
            T = int_code;
        }

        public void set(float value) {
            this.value = value;
            this.bvalue = false;
            T = float_code;
        }

        public void set(double value) {
            this.value = value;
            this.bvalue = false;
            T = double_code;
        }

        public void set(long value) {
            this.value = value;
            this.bvalue = false;
            T = long_code;
        }

        public void set(dynamic other) {
            this.T = other.T;
            this.bvalue = other.bvalue;
            this.value = other.value;
        }

        // Getters
        public double get() {
            return value;
        }

        public boolean getb() {
            return bvalue;
        }

        public String type() {
            switch (T) {
                case byte_code:
                    return "byte";
                case bool_code:
                    return "boolean";
                case char_code:
                    return "char";
                case short_code:
                    return "short";
                case int_code:
                    return "int";
                case float_code:
                    return "float";
                case long_code:
                    return "long";
                case double_code:
                    return "double";
                case null_code:
                    return "null";
                default:
                    return "unknown";
            }
        }

        // Type checks
        public boolean is_null() {
            return T == null_code;
        }

        public boolean is_bool() {
            return T == bool_code;
        }

        public boolean is_char() {
            return T == char_code;
        }

        public boolean is_short() {
            return T == short_code;
        }

        public boolean is_int() {
            return T == int_code;
        }

        public boolean is_float() {
            return T == float_code;
        }

        public boolean is_double() {
            return T == double_code;
        }

        public boolean is_long() {
            return T == long_code;
        }

        public boolean is_numeric() {
            return !is_null() && !is_bool();
        }

        // Arithmetic operations
        public void add(double val) {
            if (is_numeric()) {
                this.value += val;
            } else {
                System.err.println("Cannot perform addition on " + type());
            }
        }

        public void add(dynamic other) {
            add(other.value);
        }

        public void subtract(double val) {
            if (is_numeric()) {
                this.value -= val;
            } else {
                System.err.println("Cannot perform subtraction on " + type());
            }
        }

        public void subtract(dynamic other) {
            subtract(other.value);
        }

        public void multiply(double val) {
            if (is_numeric()) {
                this.value *= val;
            } else {
                System.err.println("Cannot perform multiplication on " + type());
            }
        }

        public void multiply(dynamic other) {
            multiply(other.value);
        }

        public void divide(double val) {
            if (val == 0) {
                System.err.println("Division by zero is undefined");
                return;
            }
            if (is_numeric()) {
                this.value /= val;
            } else {
                System.err.println("Cannot perform division on " + type());
            }
        }

        public void divide(dynamic other) {
            divide(other.value);
        }

        // Logical operations
        public void and(boolean val) {
            if (is_bool()) {
                this.bvalue &= val;
            } else {
                System.err.println("Cannot perform AND on " + type());
            }
        }

        public void or(boolean val) {
            if (is_bool()) {
                this.bvalue |= val;
            } else {
                System.err.println("Cannot perform OR on " + type());
            }
        }

        public void xor(boolean val) {
            if (is_bool()) {
                this.bvalue ^= val;
            } else {
                System.err.println("Cannot perform XOR on " + type());
            }
        }

        public void not() {
            if (is_bool()) {
                this.bvalue = !this.bvalue;
            } else {
                System.err.println("Cannot perform NOT on " + type());
            }
        }

        // Comparison
        public boolean eq(double val) {
            if (!is_numeric())
                return false;
            return Math.abs(this.value - val) < 1e-9;
        }

        public boolean eq(dynamic other) {
            if (T != other.T)
                return false;
            if (is_bool())
                return this.bvalue == other.bvalue;
            return eq(other.value);
        }

        @Override
        public String toString() {
            if (is_bool())
                return "dynamic[" + type() + "]: " + bvalue;
            if (is_null())
                return "dynamic[" + type() + "]: null";
            return "dynamic[" + type() + "]: " + value;
        }
    }

    public static class dynamic_f {
        private byte T;
        private boolean bvalue;
        private float value;

        public dynamic_f() {
            T = null_code;
            value = 0.0f;
            bvalue = false;
        }

        public dynamic_f(boolean bvalue) {
            T = bool_code;
            this.bvalue = bvalue;
            this.value = 0.0f;
        }

        public dynamic_f(char value) {
            T = char_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic_f(short value) {
            T = short_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic_f(int value) {
            T = int_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic_f(float value) {
            T = float_code;
            this.value = value;
            this.bvalue = false;
        }

        public dynamic_f(double value) {
            T = double_code;
            this.value = (float) value;
            this.bvalue = false;
        }

        public dynamic_f(long value) {
            T = long_code;
            this.value = value;
            this.bvalue = false;
        }

        // Copy constructor - deep copy
        public dynamic_f(dynamic_f other) {
            this.T = other.T;
            this.bvalue = other.bvalue;
            this.value = other.value;
        }

        // Setters
        public void set() {
            T = null_code;
            value = 0.0f;
            bvalue = false;
        }

        public void set(boolean bvalue) {
            this.bvalue = bvalue;
            this.value = 0.0f;
            T = bool_code;
        }

        public void set(char value) {
            this.value = value;
            this.bvalue = false;
            T = char_code;
        }

        public void set(short value) {
            this.value = value;
            this.bvalue = false;
            T = short_code;
        }

        public void set(int value) {
            this.value = value;
            this.bvalue = false;
            T = int_code;
        }

        public void set(float value) {
            this.value = value;
            this.bvalue = false;
            T = float_code;
        }

        public void set(double value) {
            this.value = (float) value;
            this.bvalue = false;
            T = double_code;
        }

        public void set(long value) {
            this.value = value;
            this.bvalue = false;
            T = long_code;
        }

        public void set(dynamic_f other) {
            this.T = other.T;
            this.bvalue = other.bvalue;
            this.value = other.value;
        }

        // Getters
        public float get() {
            return value;
        }

        public boolean getb() {
            return bvalue;
        }

        public String type() {
            switch (T) {
                case byte_code:
                    return "byte";
                case bool_code:
                    return "boolean";
                case char_code:
                    return "char";
                case short_code:
                    return "short";
                case int_code:
                    return "int";
                case float_code:
                    return "float";
                case long_code:
                    return "long";
                case double_code:
                    return "double";
                case null_code:
                    return "null";
                default:
                    return "unknown";
            }
        }

        // Type checks
        public boolean is_null() {
            return T == null_code;
        }

        public boolean is_bool() {
            return T == bool_code;
        }

        public boolean is_char() {
            return T == char_code;
        }

        public boolean is_short() {
            return T == short_code;
        }

        public boolean is_int() {
            return T == int_code;
        }

        public boolean is_float() {
            return T == float_code;
        }

        public boolean is_double() {
            return T == double_code;
        }

        public boolean is_long() {
            return T == long_code;
        }

        public boolean is_numeric() {
            return !is_null() && !is_bool();
        }

        // Arithmetic operations
        public void add(float val) {
            if (is_numeric()) {
                this.value += val;
            } else {
                System.err.println("Cannot perform addition on " + type());
            }
        }

        public void add(dynamic_f other) {
            add(other.value);
        }

        public void subtract(float val) {
            if (is_numeric()) {
                this.value -= val;
            } else {
                System.err.println("Cannot perform subtraction on " + type());
            }
        }

        public void subtract(dynamic_f other) {
            subtract(other.value);
        }

        public void multiply(float val) {
            if (is_numeric()) {
                this.value *= val;
            } else {
                System.err.println("Cannot perform multiplication on " + type());
            }
        }

        public void multiply(dynamic_f other) {
            multiply(other.value);
        }

        public void divide(float val) {
            if (val == 0) {
                System.err.println("Division by zero is undefined");
                return;
            }
            if (is_numeric()) {
                this.value /= val;
            } else {
                System.err.println("Cannot perform division on " + type());
            }
        }

        public void divide(dynamic_f other) {
            divide(other.value);
        }

        // Logical operations
        public void and(boolean val) {
            if (is_bool()) {
                this.bvalue &= val;
            } else {
                System.err.println("Cannot perform AND on " + type());
            }
        }

        public void or(boolean val) {
            if (is_bool()) {
                this.bvalue |= val;
            } else {
                System.err.println("Cannot perform OR on " + type());
            }
        }

        public void xor(boolean val) {
            if (is_bool()) {
                this.bvalue ^= val;
            } else {
                System.err.println("Cannot perform XOR on " + type());
            }
        }

        public void not() {
            if (is_bool()) {
                this.bvalue = !this.bvalue;
            } else {
                System.err.println("Cannot perform NOT on " + type());
            }
        }

        // Comparison
        public boolean eq(float val) {
            if (!is_numeric())
                return false;
            return Math.abs(this.value - val) < 1e-6f;
        }

        public boolean eq(dynamic_f other) {
            if (T != other.T)
                return false;
            if (is_bool())
                return this.bvalue == other.bvalue;
            return eq(other.value);
        }

        @Override
        public String toString() {
            if (is_bool())
                return "dynamic_f[" + type() + "]: " + bvalue;
            if (is_null())
                return "dynamic_f[" + type() + "]: null";
            return "dynamic_f[" + type() + "]: " + value;
        }
    }

    public static final byte true_t = 1;
    public static final byte unknown = 0;
    public static final byte false_t = -1;

    public static ternary and(ternary a, ternary b) {
        if (a.value == false_t ||
                b.value == false_t) {
            return new ternary(false_t);
        } else if (a.value >= unknown ||
                b.value >= unknown) {
            return new ternary(unknown);
        } else {
            return new ternary(true_t);
        }
    }

    public static ternary or(ternary a, ternary b) {
        if (a.value == true_t ||
                b.value == true_t) {
            return new ternary(true_t);
        } else if (a.value <= unknown ||
                b.value <= unknown) {
            return new ternary(unknown);
        } else {
            return new ternary(false_t);
        }
    }

    public static ternary not(ternary x) {
        if (x.value >= true_t) {
            return new ternary(false_t);
        } else if (x.value <= false_t) {
            return new ternary(true_t);
        } else {
            return new ternary(unknown);
        }
    }

    public static ternary nand(ternary a, ternary b) {
        return not(and(a, b));
    }

    public static ternary nor(ternary a, ternary b) {
        return not(or(a, b));
    }

    public static ternary xor(ternary a, ternary b) {
        return or(and(a, not(b)), and(not(a), b));
    }

    public static ternary xnor(ternary a, ternary b) {
        return not(xor(a, b));
    }

    public static ternary and(ternary t, boolean b) {
        ternary temp = new ternary(b);
        return and(t, temp);
    }

    public static boolean and(boolean b, ternary t) {
        return b && t.get_b();
    }

    public static ternary or(ternary t, boolean b) {
        ternary temp = new ternary(b);
        return or(t, temp);
    }

    public static boolean or(boolean b, ternary t) {
        return b || t.get_b();
    }

    public static ternary nand(ternary t, boolean b) {
        ternary temp = new ternary(b);
        return nand(t, temp);
    }

    public static boolean nand(boolean b, ternary t) {
        return !(b && t.get_b());
    }

    public static ternary nor(ternary t, boolean b) {
        ternary temp = new ternary(b);
        return nor(t, temp);
    }

    public static boolean nor(boolean b, ternary t) {
        return !(b || t.get_b());
    }

    public static ternary xor(ternary t, boolean b) {
        ternary temp = new ternary(b);
        return xor(t, temp);
    }

    public static boolean xor(boolean b, ternary t) {
        return b ^ t.get_b();
    }

    public static ternary xnor(ternary t, boolean b) {
        ternary temp = new ternary(b);
        return xnor(t, temp);
    }

    public static boolean xnor(boolean b, ternary t) {
        return !(b ^ t.get_b());
    }

    public static class ternary {
        private byte value;

        public ternary() {
            value = unknown;
        }

        public ternary(boolean value) {
            if (value == true) {
                this.value = true_t;
            } else {
                this.value = false_t;
            }
        }

        public ternary(ternary other) {
            this.value = other.value;
        }

        public ternary(byte value) {
            this.value = value;
        }

        public void set(boolean value) {
            if (value == true) {
                this.value = true_t;
            } else {
                this.value = false_t;
            }
        }

        public void set(ternary other) {
            this.value = other.value;
        }

        public void set(byte value) {
            this.value = value;
        }

        public byte get() {
            if (value > 0) {
                return true_t;
            } else if (value < 0) {
                return false_t;
            } else {
                return unknown;
            }
        }

        public ternary get_t() {
            return this;
        }

        public boolean get_b() {
            if (value > 0) {
                return true;
            } else {
                return false;
            }
        }

        public byte get_value() {
            return value;
        }
    }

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
                throw new exception.NullValue("Cannot copy null nibble");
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
                throw new exception.RunTime("Division by zero in nibble operation");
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
                throw new exception.RunTime("Division by zero in nibble operation");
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
                throw new exception.NullValue("Cannot compare with null nibble");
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
                throw new exception.NullValue("Cannot compare with null nibble");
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

    public class random {

        private Random baseRandom;
        private String core;
        private long randState;
        private static final int CHAR_MIN = 32; // Printable ASCII min
        private static final int CHAR_MAX = 126; // Printable ASCII max
        private static final int SPLIT_FACTOR = 100; // For string conversion
        private static final long MULTIPLIER = 1103515245L; // LCG multiplier
        private static final long INCREMENT = 12345L; // LCG increment

        public random() {
            this.baseRandom = new Random();
            this.core = "";
            this.randState = baseRandom.nextLong();
        }

        public random(long seed) {
            this.baseRandom = new Random(seed);
            this.core = String.valueOf(seed);
            this.randState = seed;
        }

        public random(String coreSeed) {
            this.baseRandom = new Random(hashStringSeed(coreSeed));
            this.core = coreSeed;
            this.randState = hashStringSeed(coreSeed);
        }

        public random(random other) {
            this.baseRandom = new Random(other.randState);
            this.core = other.core;
            this.randState = other.randState;
        }

        private static long hashStringSeed(String s) {
            long hash = 0;
            for (char c : s.toCharArray()) {
                if (c != '\0') {
                    hash = hash * 31 + c;
                }
            }
            return hash == 0 ? 1 : hash;
        }

        private void updateState() {
            randState = (randState * MULTIPLIER + INCREMENT) & 0x7FFFFFFFL;
            randState ^= baseRandom.nextLong();
            core = stateToString(randState);
        }

        private String stateToString(long state) {
            List<Character> chars = new ArrayList<>();
            long value = Math.abs(state);

            if (value == 0) {
                chars.add((char) (CHAR_MIN + 1));
            }

            while (value > 0) {
                int remainder = (int) (value % SPLIT_FACTOR);

                if (remainder < CHAR_MIN) {
                    chars.add((char) (CHAR_MAX - remainder));
                } else {
                    chars.add((char) (remainder + 27));
                }
                value /= SPLIT_FACTOR;
            }

            StringBuilder sb = new StringBuilder();
            for (char c : chars) {
                sb.append(c);
            }
            return sb.toString();
        }

        public int nextInt() {
            updateState();
            return (int) (randState & 0x7FFFFFFFL);
        }

        public int nextInt(int bound) {
            if (bound <= 0) {
                throw new IllegalArgumentException("Bound must be positive");
            }
            return Math.abs(nextInt()) % bound;
        }

        public long nextLong() {
            updateState();
            return randState;
        }

        public char nextChar() {
            updateState();
            int range = CHAR_MAX - CHAR_MIN + 1;
            return (char) (CHAR_MIN + (Math.abs((int) randState) % range));
        }

        public String nextString(int length) {
            if (length < 0) {
                throw new IllegalArgumentException("Length must be non-negative");
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < length; i++) {
                sb.append(nextChar());
            }
            return sb.toString();
        }

        public double nextDouble() {
            updateState();
            return (Math.abs(randState) % 100000) / 100000.0;
        }

        public void setSeed(long seed) {
            baseRandom.setSeed(seed);
            randState = seed;
            core = String.valueOf(seed);
        }

        public void setSeed(String coreSeed) {
            long seed = hashStringSeed(coreSeed);
            setSeed(seed);
            core = coreSeed;
        }

        public String getState() {
            return core;
        }

        public long getStateValue() {
            return randState;
        }

        public void reset(long seed) {
            setSeed(seed);
        }
    }

    
    /**
     * Generates a string consisting of 'n' newline characters.
     *
     * @param n the number of newline characters to generate
     * @return a string with 'n' newline characters
     */
    public static String newlines(int n) {
        if (n == 0) {
            return new String();
        }
        if (n < 0) {
            n = Math.abs(n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Generates a string consisting of 'n' tab characters.
     * 
     * @param n the number of tab characters to generate
     * @return a string with 'n' tab characters
     */
    public static String tabs(int n) {
        if (n == 0) {
            return new String();
        }
        if (n < 0) {
            n = Math.abs(n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("\t");
        }
        return sb.toString();
    }

    /**
     * Generates a string consisting of 'n' space characters.
     * 
     * @param n the number of space characters to generate
     * @return a string with 'n' space characters
     */
    public static String spaces(int n) {
        if (n == 0) {
            return new String();
        }
        if (n < 0) {
            n = Math.abs(n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(" ");
        }
        return sb.toString();
    }

    /**
     * Generates a separator string of specified length using the given character.
     * 
     * @param length the length of the separator string to generate
     * @param ch     the character to use for the separator
     * @return a string of 'length' characters of type 'ch'
     */
    public static String seperator(int length, char ch) {
        if (ch == '~' || ch == '-' || ch == '#' || ch == '*' || ch == '=') {
            StringBuilder s = new StringBuilder();
            for (int i = length; i >= 0; i--) {
                s.append(ch);
            }
            return s.toString();
        } else {
            throw new exception.InvalidInput("The seperator is invalid.");
        }
    }

    /**
     * Converts a character to its string representation.
     * 
     * @param c the character to convert
     * @return a string representation of the character
     */
    public static String toString(char c) {
        StringBuilder result = new StringBuilder();
        result.append(c);
        return result.toString();
    }

    /**
     * Checks if a character is a letter (A-Z or a-z).
     * 
     * @param c the character to check
     * @return true if the character is a letter, false otherwise
     */
    public static boolean is_letter(char c) {
        if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks if a character is an uppercase letter (A-Z).
     * 
     * @param c the character to check
     * @return true if the character is an uppercase letter, false otherwise
     */
    public static boolean is_upper(char c) {
        if (c >= 'A' && c <= 'Z') {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks if a character is a lowercase letter (a-z).
     * 
     * @param c the character to check
     * @return true if the character is a lowercase letter, false otherwise
     */
    public static boolean is_lower(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Converts the character at the specified index of the original string to
     * uppercase.
     * 
     * @param Original the original string
     * @param index    the index of the character to convert
     * @return a new string with the character at index converted to uppercase
     */
    public static String upper_cast(String Original, int index) {
        if (index >= Original.length()) {
            return new String();
        }
        StringBuilder result = new StringBuilder(Original);
        char temp = result.charAt(index);
        if (is_letter(temp) && is_lower(temp)) {
            temp += ' ';
            result.replace(index, index, toString(temp));
        } else {
            result.replace(index, index, toString(temp));
        }
        return result.toString();
    }

    /**
     * Converts the character at the specified index of the original string to
     * lowercase.
     * 
     * @param Original the original string
     * @param index    the index of the character to convert
     * @return a new string with the character at index converted to lowercase
     */
    public static String lower_cast(String Original, int index) {
        if (index >= Original.length()) {
            return new String();
        }
        StringBuilder result = new StringBuilder(Original);
        char temp = result.charAt(index);
        if (is_letter(temp) && is_upper(temp)) {
            temp -= ' ';
            result.replace(index, index, toString(temp));
        } else {
            result.replace(index, index, toString(temp));
        }
        return result.toString();
    }

    /**
     * Converts the first character of the original string to uppercase and the rest
     * to lowercase.
     * 
     * @param Original the original string
     * @return a new string with the first character uppercase and the rest
     *         lowercase
     */
    public static String upper_cast(String Original) {
        StringBuilder result = new StringBuilder();
        for (char cloop : Original.toCharArray()) {
            if (is_letter(cloop) && is_lower(cloop)) {
                result.append(cloop + ' ');
            } else {
                result.append(cloop);
            }
        }
        return result.toString();
    }

    /**
     * Converts all characters of the original string to lowercase.
     * 
     * @param Original the original string
     * @return a new string with all characters converted to lowercase
     */
    public static String lower_cast(String Original) {
        StringBuilder result = new StringBuilder();
        for (char cloop : Original.toCharArray()) {
            if (is_letter(cloop) && is_upper(cloop)) {
                result.append(cloop - ' ');
            } else {
                result.append(cloop);
            }
        }
        return result.toString();
    }

    /**
     * Converts the original string to capitalized form:
     * the first letter is uppercase and the rest are lowercase.
     * 
     * @param Original the original string
     * @return a new string in capitalized form
     */
    public static String capitalized_cast(String Original) {
        if (Original.isEmpty()) {
            return new String();
        }
        boolean start = true;
        StringBuilder result = new StringBuilder();
        for (char cloop : Original.toCharArray()) {
            if (start && is_letter(cloop) && is_lower(cloop)) {
                result.append(cloop + ' ');
                start = false;
            } else {
                start = false;
            }
            if (is_letter(cloop) && is_upper(cloop)) {
                result.append(cloop - ' ');
            } else {
                result.append(cloop);
            }
        }
        return result.toString();
    }

    public static class string {
        private int fixedLength = -1;
        private String str;

        /**
         * Default constructor
         */
        public string() {
            this.str = "";
        }

        /**
         * Constructor with character array
         * 
         * @param chars the character array to initialize the string
         */
        public string(char[] chars) {
            this.str = new String(chars);
        }

        /**
         * Constructor with fixed length
         * 
         * @param length the fixed length of the string
         */
        public string(int length) {
            this.fixedLength = length;
            this.str = "";
        }

        /**
         * Constructor with string
         * 
         * @param s the string to initialize the object
         */
        public string(String s) {
            if (fixedLength != -1 && s.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = s;
        }

        public string(string other) {
            if (fixedLength != -1 && other.str.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = other.str;
        }

        public void set(String s) {
            if (fixedLength != -1 && s.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = s;
        }

        public void set(string other) {
            if (fixedLength != -1 && other.str.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = other.str;
        }

        public void fix(int length) {
            this.fixedLength = length;
        }

        public void unfix() {
            this.fixedLength = -1;
        }

        public String get() {
            return this.str;
        }

        public int length() {
            if (this.str == null) {
                return 0;
            }
            if (fixedLength != -1) {
                return fixedLength;
            }
            return this.str.length();
        }

        public char charAt(int index) {
            if (index < 0 || index >= this.str.length()) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Length: " + this.str.length());
            }
            return this.str.charAt(index);
        }

        public boolean equals(string other) {
            return this.str.equals(other.str);
        }

        public boolean equals(String s) {
            return this.str.equals(s);
        }

        public String toString() {
            return this.str;
        }

        public boolean isFixed() {
            return this.fixedLength != -1;
        }

        public void empty() {
            this.str = "";
        }

        public boolean is_empty() {
            return this.str == null;
        }

        public boolean exist(char c) {
            return this.str.indexOf(c) != -1;
        }

        public int indexOf(char c) {
            return this.str.indexOf(c);
        }

        public int indexOf(string substr) {
            return this.str.indexOf(substr.str);
        }

        public int indexOf(String substr) {
            return this.str.indexOf(substr);
        }

        public string substring(int beginIndex, int endIndex) {
            return new string(this.str.substring(beginIndex, endIndex));
        }

        public void add(char c) {
            this.str += c;
        }

        public void add(String s) {
            this.str += s;
        }

        public void add(string other) {
            this.str += other.str;
        }

        public void insert(int index, char c) {
            this.str = this.str.substring(0, index) + c + this.str.substring(index);
        }

        public void remove(int beginIndex, int endIndex) {
            this.str = this.str.substring(0, beginIndex) + this.str.substring(endIndex);
        }

        public void remove(char c) {
            this.str = this.str.replace(String.valueOf(c), "");
        }

        public void remove(int index) {
            this.str = this.str.substring(0, index) + this.str.substring(index + 1);
        }

        public void remove(String substr) {
            this.str = this.str.replace(substr, "");
        }

        public void remove(string substr) {
            this.str = this.str.replace(substr.str, "");
        }
    };

    public static class paragraph {
        private int FLS = -1, FLV = -1;
        private Vector<String> lines;

        public paragraph() {
            this.lines = new Vector<String>();
            FLS = -1;
            FLV = -1;
        }

        public paragraph(int fixedSize) {
            this.lines = new Vector<String>();
            FLS = fixedSize;
            FLV = fixedSize;
        }

        public paragraph(int fixedLineSize, int fixedLineVector) {
            this.lines = new Vector<String>();
            FLS = fixedLineSize;
            FLV = fixedLineVector;
        }

        public paragraph(Vector<String> lines) {
            this.lines = new Vector<String>(lines);
            FLS = -1;
            FLV = -1;
        }

        public paragraph(paragraph other) {
            this.lines = new Vector<String>(other.lines);
            FLS = other.FLS;
            FLV = other.FLV;
        }

        void fix(int size) {
            FLS = size;
            FLV = size;
        }

        void fix(int lineSize, int lineVector) {
            FLS = lineSize;
            FLV = lineVector;
        }

        void fixLineSize(int size) {
            FLS = size;
        }

        void fixLineVector(int size) {
            FLV = size;
        }

        void unfix() {
            FLS = -1;
            FLV = -1;
        }

        Vector<String> get() {
            return lines;
        }

        String get(int index) {
            return lines.get(index);
        }

        void set(Vector<String> lines) {
            if (FLV != -1 && lines.size() != FLV) {
                throw new IllegalArgumentException("Line vector size must be " + FLV);
            }
            for (String line : lines) {
                if (FLS != -1 && line.length() != FLS) {
                    throw new IllegalArgumentException("Line length must be " + FLS);
                }
            }
            this.lines = new Vector<String>(lines);
        }

        void set(int index, String line) {
            if (FLS != -1 && line.length() != FLS) {
                throw new IllegalArgumentException("Line length must be " + FLS);
            }
            lines.set(index, line);
        }

        int size() {
            return lines.size();
        }

        int size(int index) {
            return lines.get(index).length();
        }

        int length(int index) {
            return size(index);
        }

        public void add(String line) {
            if (FLS != -1 && line.length() != FLS) {
                throw new IllegalArgumentException("Line length must be " + FLS);
            }
            if (FLV != -1 && lines.size() >= FLV) {
                throw new IllegalArgumentException("Line vector size must be " + FLV);
            }
            lines.add(line);
        }

        public void remove(int index) {
            lines.remove(index);
        }

        public void empty() {
            lines.clear();
        }

        public boolean is_empty() {
            return lines.isEmpty();
        }

        public boolean is_empty(int index) {
            return lines.get(index).isEmpty();
        }

        public boolean isFixed() {
            return FLS != -1 && FLV != -1;
        }

        public Map<Character, Double> FrequencyAnalysis() {
            Map<Character, Double> freqMap = new HashMap<Character, Double>();
            int totalChars = 0;
            for (String line : lines) {
                for (char c : line.toCharArray()) {
                    if (freqMap.containsKey(c)) {
                        freqMap.put(c, freqMap.get(c) + 1);
                    } else {
                        freqMap.put(c, 1.0);
                    }
                    totalChars++;
                }
            }
            for (Character key : freqMap.keySet()) {
                freqMap.put(key, freqMap.get(key) / totalChars);
            }
            return freqMap;
        }
    }

    public class tuples {
        
        public static class pair<T1, T2> {

            private T1 first;
            private T2 second;

            public pair() {
                first = null;
                second = null;
            }

            public pair(T1 element) {
                first = element;
            }

            public pair(T1 first, T2 second) {
                this.first = first;
                this.second = second;
            }

            public pair(pair<T1, T2> other) {
                first = other.first;
                second = other.second;
            }

            public <T3> pair(triple<T1, T2, T3> other) {
                first = other.get_first();
                second = other.get_second();
            }

            public void set(T1 element) {
                first = element;
            }

            public void set(T1 first, T2 second) {
                this.first = first;
                this.second = second;
            }

            public void set(pair<T1, T2> other) {
                first = other.first;
                second = other.second;
            }

            public <T3> void set(triple<T1, T2, T3> other) {
                first = other.get_first();
                second = other.get_second();
            }

            public pair<T1, T2> get() {
                return this;
            }

            public T1 get_first() {
                return first;
            }

            public T2 get_second() {
                return second;
            }

            public <T> boolean present(T element) {
                if (element == first || element == second) {
                    return true;
                }
                return false;
            }

            public void reset() {
                this.set(new pair<T1, T2>());
            }

            @Override
            public String toString() {
                return "pair: { " + first.toString()
                        + ", " + second.toString() + " }";
            }
        }

        public static class pair_t<T> {
            private T first;
            private T second;

            public pair_t() {
                first = null;
                second = null;
            }

            public pair_t(T element) {
                first = element;
                second = element;
            }

            public pair_t(T first, T second) {
                this.first = first;
                this.second = second;
            }

            public pair_t(pair_t<T> other) {
                first = other.first;
                second = other.second;
            }

            public pair_t(triple_t<T> other) {
                first = other.get(1);
                second = other.get(2);
            }

            public void set(T element) {
                first = element;
                second = element;
            }

            public void set(T first, T second) {
                this.first = first;
                this.second = second;
            }

            public void set(pair_t<T> other) {
                first = other.first;
                second = other.second;
            }

            public void set(triple_t<T> other) {
                first = other.get(1);
                second = other.get(2);
            }

            public pair_t<T> get() {
                return this;
            }

            public T get(boolean first_element) {
                if (first_element) {
                    return first;
                }
                return second;
            }

            public T get_t(T element) {
                if (element == first) {
                    return second;
                } else if (element == second) {
                    return first;
                } else {
                    System.err.println("Warning: wronge input value.");
                    return first;
                }
            }

            public boolean present(T element) {
                if (element == first || element == second) {
                    return true;
                }
                return false;
            }

            public void reset() {
                this.set(new pair_t<T>());
            }

            @Override
            public String toString() {
                return "pair_t: { " + first.toString()
                        + ", " + second.toString() + " }";
            }
        }

        public static class triple<T1, T2, T3> {
            private T1 first;
            private T2 second;
            private T3 third;

            public triple() {
                first = null;
                second = null;
                third = null;
            }

            public triple(T1 first) {
                this.first = first;
            }

            public triple(T1 first, T2 second) {
                this.first = first;
                this.second = second;
            }

            public triple(T1 first, T2 second, T3 third) {
                this.first = first;
                this.second = second;
                this.third = third;
            }

            public triple(pair<T1, T2> other) {
                first = other.get_first();
                second = other.get_second();
            }

            public triple(triple<T1, T2, T3> other) {
                first = other.first;
                second = other.second;
                third = other.third;
            }

            public void set(T1 first) {
                this.first = first;
            }

            public void set(T1 first, T2 second) {
                this.first = first;
                this.second = second;
            }

            public void set(T1 first, T2 second, T3 third) {
                this.first = first;
                this.second = second;
                this.third = third;
            }

            public void set(pair<T1, T2> other) {
                first = other.get_first();
                second = other.get_second();
            }

            public void set(triple<T1, T2, T3> other) {
                first = other.first;
                second = other.second;
                third = other.third;
            }

            public triple<T1, T2, T3> get() {
                return this;
            }

            public T1 get_first() {
                return first;
            }

            public T2 get_second() {
                return second;
            }

            public T3 get_third() {
                return third;
            }

            public <T> boolean present(T element) {
                if (element == first || element == second || element == third) {
                    return true;
                }
                return false;
            }

            public void reset() {
                this.set(new triple<T1, T2, T3>());
            }

            @Override
            public String toString() {
                return "triple: { " + first.toString()
                        + ", " + second.toString() + ", "
                        + third.toString() + " }";
            }
        }

        public static class triple_t<T> {
            private T first;
            private T second;
            private T third;

            public triple_t() {
                first = null;
                second = null;
                third = null;
            }

            public triple_t(T first) {
                this.first = first;
            }

            public triple_t(T first, T second) {
                this.first = first;
                this.second = second;
            }

            public triple_t(T first, T second, T third) {
                this.first = first;
                this.second = second;
                this.third = third;
            }

            public triple_t(pair_t<T> other) {
                first = other.get(true);
                second = other.get(false);
            }

            public triple_t(triple_t<T> other) {
                first = other.first;
                second = other.second;
                third = other.third;
            }

            public void set(T first) {
                this.first = first;
            }

            public void set(T first, T second) {
                this.first = first;
                this.second = second;
            }

            public void set(T first, T second, T third) {
                this.first = first;
                this.second = second;
                this.third = third;
            }

            public void set(pair_t<T> other) {
                first = other.get(true);
                second = other.get(false);
            }

            public void set(triple_t<T> other) {
                first = other.first;
                second = other.second;
                third = other.third;
            }

            public triple_t<T> get() {
                return this;
            }

            public T get(int index) {
                if (index == 1) {
                    return first;
                } else if (index == 2) {
                    return second;
                } else if (index == 3) {
                    return third;
                } else if (index < 1) {
                    System.err.println("ًWarning Out Of Range");
                    return first;
                } else {
                    System.err.println("ًWarning Out Of Range");
                    return third;
                }
            }

            public boolean present(T element) {
                if (element == first || element == second || element == third) {
                    return true;
                }
                return false;
            }

            public void reset() {
                this.set(new triple_t<T>());
            }

            @Override
            public String toString() {
                return "triple_t: { " + first.toString()
                        + ", " + second.toString() + ", "
                        + third.toString() + " }";
            }
        }
    }

    public class type {

        /**
         * Type codes for identification.
         */
        private static final byte BYTE_TYPE = 0;
        private static final byte BOOLEAN_TYPE = 1;
        private static final byte CHAR_TYPE = 2;
        private static final byte SHORT_TYPE = 3;
        private static final byte INT_TYPE = 4;
        private static final byte FLOAT_TYPE = 5;
        private static final byte LONG_TYPE = 6;
        private static final byte DOUBLE_TYPE = 7;
        private static final byte STRING_TYPE = 8;
        private static final byte NULL_TYPE = -1;

        /**
         * Enum for type classification.
         */
        public enum TypeCategory {
            /**
             * 8-bit signed integer type.
             */
            BYTE("byte", 1, true, true),
            /**
             * Boolean type.
             */
            BOOLEAN("boolean", 1, true, true),
            /**
             * Character type.
             */
            CHARACTER("char", 2, true, true),
            /**
             * 16-bit signed integer type.
             */
            SHORT("short", 2, true, true),
            /**
             * 32-bit signed integer type.
             */
            INTEGER("int", 4, true, true),
            /**
             * 32-bit floating point type.
             */
            FLOATING("float", 4, true, false),
            /**
             * 64-bit signed integer type.
             */
            LONG_VAL("long", 8, true, true),
            /**
             * 64-bit floating point type.
             */
            DOUBLE_VAL("double", 8, true, false),
            /**
             * String reference type.
             */
            STRING("String", -1, false, false),
            /**
             * Null type.
             */
            NULL("null", 0, false, false);

            private final String name;
            private final int size;
            private final boolean primitive;
            private final boolean integral;

            /**
             * Constructor for TypeCategory enum.
             * 
             * @param name      type name
             * @param size      type size in bytes (-1 for variable)
             * @param primitive true if primitive type
             * @param integral  true if integral type
             */
            TypeCategory(String name, int size, boolean primitive, boolean integral) {
                this.name = name;
                this.size = size;
                this.primitive = primitive;
                this.integral = integral;
            }

            /**
             * Gets type name.
             * 
             * @return type name string
             */
            public String getName() {
                return name;
            }

            /**
             * Gets type size in bytes.
             * 
             * @return size (-1 if variable)
             */
            public int getSize() {
                return size;
            }

            /**
             * Checks if type is primitive.
             * 
             * @return true if primitive
             */
            public boolean isPrimitive() {
                return primitive;
            }

            /**
             * Checks if type is integral.
             * 
             * @return true if integral (byte, boolean, char, short, int, long)
             */
            public boolean isIntegral() {
                return integral;
            }
        }

        /**
         * TypeDetector: Runtime type detection and information retrieval.
         * Automatically detects and stores type information from values.
         */
        public static class TypeDetector {
            private byte typeId;
            private LocalDateTime detectionTime;
            private String lastValueString;

            /**
             * Default constructor. Initializes to null type.
             */
            public TypeDetector() {
                typeId = NULL_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = "null";
            }

            /**
             * Constructor from byte value.
             * 
             * @param val byte value
             */
            public TypeDetector(byte val) {
                typeId = BYTE_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from boolean value.
             * 
             * @param val boolean value
             */
            public TypeDetector(boolean val) {
                typeId = BOOLEAN_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from char value.
             * 
             * @param val character value
             */
            public TypeDetector(char val) {
                typeId = CHAR_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from short value.
             * 
             * @param val short value
             */
            public TypeDetector(short val) {
                typeId = SHORT_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from int value.
             * 
             * @param val integer value
             */
            public TypeDetector(int val) {
                typeId = INT_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from float value.
             * 
             * @param val float value
             */
            public TypeDetector(float val) {
                typeId = FLOAT_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from long value.
             * 
             * @param val long value
             */
            public TypeDetector(long val) {
                typeId = LONG_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from double value.
             * 
             * @param val double value
             */
            public TypeDetector(double val) {
                typeId = DOUBLE_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Constructor from String value.
             * 
             * @param val string value
             */
            public TypeDetector(String val) {
                typeId = STRING_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = val != null ? val : "null";
            }

            /**
             * Copy constructor.
             * 
             * @param other TypeDetector to copy
             */
            public TypeDetector(TypeDetector other) {
                if (other == null) {
                    throw new exception.NullValue("Cannot copy null TypeDetector");
                }
                this.typeId = other.typeId;
                this.detectionTime = other.detectionTime;
                this.lastValueString = other.lastValueString;
            }

            /**
             * Sets type from byte value.
             * 
             * @param val byte value
             */
            public void setType(byte val) {
                typeId = BYTE_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from boolean value.
             * 
             * @param val boolean value
             */
            public void setType(boolean val) {
                typeId = BOOLEAN_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from char value.
             * 
             * @param val character value
             */
            public void setType(char val) {
                typeId = CHAR_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from short value.
             * 
             * @param val short value
             */
            public void setType(short val) {
                typeId = SHORT_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from int value.
             * 
             * @param val integer value
             */
            public void setType(int val) {
                typeId = INT_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from float value.
             * 
             * @param val float value
             */
            public void setType(float val) {
                typeId = FLOAT_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from long value.
             * 
             * @param val long value
             */
            public void setType(long val) {
                typeId = LONG_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from double value.
             * 
             * @param val double value
             */
            public void setType(double val) {
                typeId = DOUBLE_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = String.valueOf(val);
            }

            /**
             * Sets type from String value.
             * 
             * @param val string value
             */
            public void setType(String val) {
                typeId = STRING_TYPE;
                detectionTime = LocalDateTime.now();
                lastValueString = val != null ? val : "null";
            }

            /**
             * Sets type from another TypeDetector.
             * 
             * @param other TypeDetector to copy
             */
            public void setType(TypeDetector other) {
                if (other == null) {
                    throw new exception.NullValue("Cannot set type from null TypeDetector");
                }
                this.typeId = other.typeId;
                this.detectionTime = LocalDateTime.now();
                this.lastValueString = other.lastValueString;
            }

            /**
             * Gets the type name.
             * 
             * @return type name as string
             */
            public String getTypeName() {
                return getTypeCategory().getName();
            }

            /**
             * Gets the type category enum.
             * 
             * @return TypeCategory enum value
             */
            public TypeCategory getTypeCategory() {
                switch (typeId) {
                    case BYTE_TYPE:
                        return TypeCategory.BYTE;
                    case BOOLEAN_TYPE:
                        return TypeCategory.BOOLEAN;
                    case CHAR_TYPE:
                        return TypeCategory.CHARACTER;
                    case SHORT_TYPE:
                        return TypeCategory.SHORT;
                    case INT_TYPE:
                        return TypeCategory.INTEGER;
                    case FLOAT_TYPE:
                        return TypeCategory.FLOATING;
                    case LONG_TYPE:
                        return TypeCategory.LONG_VAL;
                    case DOUBLE_TYPE:
                        return TypeCategory.DOUBLE_VAL;
                    case STRING_TYPE:
                        return TypeCategory.STRING;
                    case NULL_TYPE:
                        return TypeCategory.NULL;
                    default:
                        return TypeCategory.NULL;
                }
            }

            /**
             * Gets the type size in bytes.
             * 
             * @return size in bytes, or -1 for variable size (String), or 0 for null
             */
            public int getTypeSize() {
                return getTypeCategory().getSize();
            }

            /**
             * Gets the type ID code.
             * 
             * @return internal type code
             */
            public byte getTypeId() {
                return typeId;
            }

            /**
             * Checks if type is null.
             * 
             * @return true if null type
             */
            public boolean isNull() {
                return typeId == NULL_TYPE;
            }

            /**
             * Checks if type is primitive.
             * 
             * @return true if primitive type (byte, boolean, char, short, int, float, long,
             *         double)
             */
            public boolean isPrimitive() {
                return typeId >= BYTE_TYPE && typeId <= DOUBLE_TYPE;
            }

            /**
             * Checks if type is integral.
             * 
             * @return true if integral type (byte, boolean, char, short, int, long)
             */
            public boolean isIntegral() {
                return typeId == BYTE_TYPE || typeId == BOOLEAN_TYPE || typeId == CHAR_TYPE ||
                        typeId == SHORT_TYPE || typeId == INT_TYPE || typeId == LONG_TYPE;
            }

            /**
             * Checks if type is floating point.
             * 
             * @return true if float or double
             */
            public boolean isFloatingPoint() {
                return typeId == FLOAT_TYPE || typeId == DOUBLE_TYPE;
            }

            /**
             * Checks if type is numeric.
             * 
             * @return true if numeric type (integral or floating point)
             */
            public boolean isNumeric() {
                return isPrimitive() && typeId != BOOLEAN_TYPE && typeId != CHAR_TYPE;
            }

            /**
             * Checks if type is reference type.
             * 
             * @return true if String
             */
            public boolean isReference() {
                return typeId == STRING_TYPE;
            }

            /**
             * Checks if types are compatible for assignment.
             * 
             * @param other other TypeDetector
             * @return true if compatible
             */
            public boolean isCompatibleWith(TypeDetector other) {
                if (other == null) {
                    throw new exception.NullValue("Cannot compare with null TypeDetector");
                }
                // Same type is always compatible
                if (this.typeId == other.typeId) {
                    return true;
                }
                // Null can be assigned to any reference type
                if (other.typeId == NULL_TYPE && this.typeId == STRING_TYPE) {
                    return true;
                }
                // Numeric types can be promoted
                if (this.isNumeric() && other.isNumeric()) {
                    return true;
                }
                return false;
            }

            /**
             * Gets detection timestamp.
             * 
             * @return LocalDateTime when type was detected
             */
            public LocalDateTime getDetectionTime() {
                return detectionTime;
            }

            /**
             * Gets last value string representation.
             * 
             * @return string representation of last value
             */
            public String getLastValueString() {
                return lastValueString;
            }

            /**
             * Gets detailed type information report.
             * 
             * @return formatted information string
             */
            public String getDetailedInfo() {
                StringBuilder sb = new StringBuilder();
                sb.append(String.format("╔════════════════════════════════════════╗%n"));
                sb.append(String.format("║  Type Information Report                ║%n"));
                sb.append(String.format("╠════════════════════════════════════════╣%n"));
                sb.append(String.format("║ Type Name:        %-20s  ║%n", getTypeName()));
                sb.append(String.format("║ Type ID:          %-20d  ║%n", typeId));
                sb.append(String.format("║ Type Size:        %-20s  ║%n",
                        getTypeSize() == -1 ? "Variable" : getTypeSize() + " bytes"));
                sb.append(String.format("║ Is Primitive:     %-20s  ║%n", isPrimitive()));
                sb.append(String.format("║ Is Integral:      %-20s  ║%n", isIntegral()));
                sb.append(String.format("║ Is Floating Pt:   %-20s  ║%n", isFloatingPoint()));
                sb.append(String.format("║ Is Numeric:       %-20s  ║%n", isNumeric()));
                sb.append(String.format("║ Is Reference:     %-20s  ║%n", isReference()));
                sb.append(String.format("║ Detection Time:   %-20s  ║%n",
                        detectionTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"))));
                sb.append(String.format("║ Last Value:       %-20s  ║%n",
                        lastValueString.length() > 18 ? lastValueString.substring(0, 18) + ".." : lastValueString));
                sb.append(String.format("╚════════════════════════════════════════╝%n"));
                return sb.toString();
            }

            /**
             * Compares two TypeDetectors for equality.
             * 
             * @param other TypeDetector to compare
             * @return true if same type
             */
            public boolean equals(TypeDetector other) {
                return other != null && this.typeId == other.typeId;
            }

            /**
             * Gets string representation.
             * 
             * @return formatted type information
             */
            @Override
            public String toString() {
                return String.format("JType[%s]", getTypeName());
            }
        }

        /**
         * Type utilities and helper methods.
         */
        public static class TypeUtils {
            /**
             * Detects type from Object.
             * 
             * @param obj object to analyze
             * @return TypeDetector with detected type
             */
            public static TypeDetector detectFromObject(Object obj) {
                if (obj == null) {
                    return new TypeDetector();
                }
                if (obj instanceof Byte) {
                    return new TypeDetector((Byte) obj);
                } else if (obj instanceof Boolean) {
                    return new TypeDetector((Boolean) obj);
                } else if (obj instanceof Character) {
                    return new TypeDetector((Character) obj);
                } else if (obj instanceof Short) {
                    return new TypeDetector((Short) obj);
                } else if (obj instanceof Integer) {
                    return new TypeDetector((Integer) obj);
                } else if (obj instanceof Float) {
                    return new TypeDetector((Float) obj);
                } else if (obj instanceof Long) {
                    return new TypeDetector((Long) obj);
                } else if (obj instanceof Double) {
                    return new TypeDetector((Double) obj);
                } else if (obj instanceof String) {
                    return new TypeDetector((String) obj);
                }
                return new TypeDetector(); // null
            }

            /**
             * Gets default value for type category.
             * 
             * @param category TypeCategory
             * @return default value as string
             */
            public static String getDefaultValue(TypeCategory category) {
                switch (category) {
                    case BYTE:
                        return "0";
                    case BOOLEAN:
                        return "false";
                    case CHARACTER:
                        return "\\u0000";
                    case SHORT:
                        return "0";
                    case INTEGER:
                        return "0";
                    case FLOATING:
                        return "0.0f";
                    case LONG_VAL:
                        return "0L";
                    case DOUBLE_VAL:
                        return "0.0";
                    case STRING:
                        return "null";
                    case NULL:
                        return "null";
                    default:
                        return "null";
                }
            }

            /**
             * Converts between compatible types.
             * 
             * @param from source type
             * @param to   target type
             * @return true if conversion is possible
             */
            public static boolean canConvert(TypeCategory from, TypeCategory to) {
                // Primitive to primitive conversion
                if (from.isPrimitive() && to.isPrimitive()) {
                    // Numeric to numeric
                    if (from != TypeCategory.BOOLEAN && from != TypeCategory.CHARACTER &&
                            to != TypeCategory.BOOLEAN && to != TypeCategory.CHARACTER) {
                        return true;
                    }
                }
                // Any type to String
                if (to == TypeCategory.STRING) {
                    return true;
                }
                // Same type
                if (from == to) {
                    return true;
                }
                return false;
            }
        }
    }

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
                    throw new exception.RunTime("Division by zero");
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
                    throw new exception.RunTime("Division by zero");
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
                    throw new exception.RunTime("Division by zero");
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
                    throw new exception.RunTime("Division by zero");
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

    public class vectors {

        public static class vector<T> {
            private int fixsize = -1;
            private Vector<T> value;

            public vector() {
                value = new Vector<>();
            }

            public vector(int fixsize) {
                this.fixsize = fixsize;
            }

            public vector(vector<T> other) {
                fixsize = other.fixsize;
                value = other.value;
            }

            public vector(Vector<T> other) {
                fixsize = -1;
                value = other;
            }

            public void fix(int fixsize) {
                this.fixsize = fixsize;
            }

            public void unfix() {
                fixsize = -1;
            }

            public void set(vector<T> other) {
                fixsize = other.fixsize;
                value = other.value;
            }

            public void set(Vector<T> other) {
                fixsize = -1;
                value = other;
            }

            public Vector<T> get() {
                return value;
            }

            public vector<T> get_object() {
                return this;
            }

            public void empty() {
                value.clear();
            }

            public void reset() {
                fixsize = -1;
                value = new Vector<>();
            }

            public void add(T element) {
                if (fixsize == value.size()) {
                    // new JWarning.OutOfRange("The element added exceeds the fixed size range.");
                    unfix();
                }
                value.add(value.size() - 1, element);
            }

            public void add(int index, T element) {
                if (index >= value.size()) {
                    // new JWarning.WrongIndexing("The index value exceeds the size of the
                    // vector.");
                    index = value.size() - 1;
                }
                if (fixsize == value.size()) {
                    // new JWarning.OutOfRange("The element added exceeds the fixed size range.");
                    unfix();
                }
                value.add(index, element);
            }

            public T remove() {
                return value.removeLast();
            }

            public T remove(int index) {
                if (fixsize != -1 && index >= fixsize) {
                    // throw new JException.InvalidInput("The index value exceeds the size of the
                    // vector.");
                }
                if (index >= value.size()) {
                    // throw new JException.InvalidInput("The index value exceeds the size of the
                    // vector.");
                }
                return value.remove(index);
            }

            public T at() {
                return value.elementAt(value.size() - 1);
            }

            public T at(int index) {
                if (fixsize != -1 && index >= fixsize) {
                    // throw new JException.InvalidInput("The index value exceeds the size of the
                    // vector.");
                }
                if (index >= value.size()) {
                    // throw new JException.InvalidInput("The index value exceeds the size of the
                    // vector.");
                }
                return value.elementAt(index);
            }

            public int size() {
                if (fixsize != -1) {
                    return fixsize;
                }
                return value.size();
            }

            public boolean is_fixed() {
                return fixsize != -1;
            }

            public int capacity() {
                return value.capacity();
            }

            public boolean is_empty() {
                return value.isEmpty();
            }

            public boolean is_full() {
                if (fixsize != -1) {
                    return value.size() == fixsize;
                }
                return false;
            }

            public boolean exist(T element) {
                for (int i = 0; i < value.size(); i++) {
                    if (value.elementAt(i).equals(element)) {
                        return true;
                    }
                }
                return false;
            }

            public int where(T element) {
                for (int i = 0; i < value.size(); i++) {
                    if (value.elementAt(i).equals(element)) {
                        return i;
                    }
                }
                // new JWarning.UndefinedBehavior("The element is not found in the vector.");
                return -1;
            }

            public boolean compare(vector<T> other) {
                if (this.size() != other.size()) {
                    return false;
                }
                for (int i = 0; i < this.size(); i++) {
                    if (!this.at(i).equals(other.at(i))) {
                        return false;
                    }
                }
                return true;
            }

            public boolean compare(Vector<T> other) {
                if (this.size() != other.size()) {
                    return false;
                }
                for (int i = 0; i < this.size(); i++) {
                    if (!this.at(i).equals(other.elementAt(i))) {
                        return false;
                    }
                }
                return true;
            }

            public boolean compare(T element, int index) {
                if (this.size() <= index) {
                    return false;
                }
                return this.at(index).equals(element);
            }

            public void swap(Vector<T> value) {
                Vector<T> temp = new Vector<T>(value);
                value = this.value;
                this.value = temp;
            }

            public void swap(vector<T> other) {
                swap(other.value);
            }
        }

        public static class vector_2d<T> {
            int n = -1, m = -1;
            private Vector<Vector<T>> matrix;

            public vector_2d() {
                matrix = new Vector<Vector<T>>();
            }

            public vector_2d(int size) {
                n = size;
                m = size;
            }

            public vector_2d(int n, int m) {
                this.n = n;
                this.m = m;
            }

            public vector_2d(Vector<Vector<T>> matrix) {
                this.matrix = matrix;
            }

            public vector_2d(vector_2d<T> other) {
                matrix = other.matrix;
            }

            public void set(int size) {
                this.n = size;
                this.m = size;
            }

            public void set(int n, int m) {
                this.n = n;
                this.m = m;
            }

            public void set(int i1, int i2, T element) {
                if (is_fixed()) {
                    if (i2 >= n) {
                        System.err.println("Warning: out of range indexing.");
                        i2 = n - 1;
                    } else if (i1 >= m) {
                        System.err.println("Warning: out of range indexing.");
                        i1 = m - 1;
                    } else if (i2 < 0) {
                        System.err.println("Warning: out of range indexing.");
                        i2 = 0;
                    } else if (i1 < 0) {
                        System.err.println("Warning: out of range indexing.");
                        i2 = 0;
                    } else {
                        if (m == matrix.elementAt(i2).size()) {
                            System.err.println("Warning: the subelement is full on set.");
                            return;
                        }
                    }
                }
                Vector<T> temp = matrix.elementAt(i1);
                temp.add(i2, element);
                matrix.add(i1, temp);
            }

            public void set(int index, Vector<T> element) {
                if (is_fixed()) {
                    if (index >= n) {
                        System.err.println("Warning: out of range indexing.");
                        index = n - 1;
                    } else if (index < 0) {
                        System.err.println("Warning: out of range indexing.");
                        index = 0;
                    } else {
                        if (matrix.size() == n) {
                            System.err.println("Warning: the subelement is full on set.");
                            return;
                        }
                    }
                }
                matrix.set(index, element);
            }

            public void set(Vector<Vector<T>> matrix) {
                if (is_fixed()) {
                    if (matrix.size() > n) {
                        throw new IllegalStateException(
                                "The fixed size of the" +
                                        " objects is incompatible.");
                    }
                    for (int i = 0; i < matrix.size(); i++) {
                        if (matrix.elementAt(i).size() > m) {
                            throw new IllegalStateException(
                                    "The fixed size of the" +
                                            " objects is incompatible.");
                        }
                    }
                }
                this.matrix = matrix;
            }

            public void set(vector_2d<T> other) {
                if (is_fixed()) {
                    if (other.size() > n) {
                        throw new IllegalStateException(
                                "The fixed size of the" +
                                        " objects is incompatible.");
                    }
                    for (int i = 0; i < other.size(); i++) {
                        if (other.size(i) > m) {
                            throw new IllegalStateException(
                                    "The fixed size of the" +
                                            " objects is incompatible.");
                        }
                    }
                }
                matrix = other.matrix;
            }

            public Vector<Vector<T>> get() {
                return matrix;
            }

            public Vector<T> get(int index) {
                if (is_fixed()) {
                    if (index >= n) {
                        System.err.println("Warning: out of range indexing.");
                        index = n - 1;
                    } else if (index < 0) {
                        System.err.println("Warning: out of range indexing.");
                        index = 0;
                    }
                } else {
                    if (index >= matrix.size()) {
                        System.err.println("Warning: out of range indexing.");
                        index = matrix.size() - 1;
                    } else if (index < 0) {
                        System.err.println("Warning: out of range indexing.");
                        index = 0;
                    }
                }
                return matrix.elementAt(index);
            }

            public T get(int i1, int i2) {
                if (is_fixed()) {
                    if (i1 >= n) {
                        System.err.println("Warning: out of range indexing.");
                        i1 = n - 1;
                    }
                }
                return matrix.elementAt(i1).elementAt(i2);
            }

            public void clear() {
                matrix.clear();
            }

            public void add(Vector<T> element) {
                if (is_fixed()) {
                    if (matrix.size() == n) {
                        System.err.println("Warning: the subelement is full on add.");
                        unfix();
                    }
                }
                matrix.add(element);
            }

            public void add(int index, Vector<T> element) {
                if (is_fixed()) {
                    if (matrix.size() == n) {
                        System.err.println("Warning: the subelement is full on add.");
                        unfix();
                    }
                }
                if (index >= matrix.size()) {
                    System.err.println("Warning: out of range indexing.");
                    index = matrix.size() - 1;
                } else if (index < 0) {
                    System.err.println("Warning: out of range indexing.");
                    index = 0;
                }
                matrix.add(index, element);
            }

            public Vector<T> at() {
                return matrix.remove(matrix.size() - 1);
            }

            public Vector<T> at(int index) {
                if (index >= matrix.size()) {
                    System.err.println("Warning: out of range indexing.");
                    index = matrix.size() - 1;
                } else if (index < 0) {
                    System.err.println("Warning: out of range indexing.");
                    index = 0;
                }
                return matrix.remove(index);
            }

            public Vector<T> remove(int index) {
                if (index >= matrix.size()) {
                    System.err.println("Warning: out of range indexing.");
                    index = matrix.size() - 1;
                } else if (index < 0) {
                    System.err.println("Warning: out of range indexing.");
                    index = 0;
                }
                return matrix.remove(index);
            }

            public void empty() {
                matrix.clear();
            }

            public boolean is_empty() {
                return matrix.isEmpty();
            }

            public int size() {
                if (n != -1) {
                    return n;
                }
                return matrix.size();
            }

            public int size(int i) {
                if (m != -1) {
                    return m;
                }
                return matrix.elementAt(i).size();
            }

            public int capacity() {
                return matrix.capacity();
            }

            public boolean is_fixed() {
                return n != -1 && m != -1;
            }

            public boolean is_full() {
                if (is_fixed()) {
                    return matrix.size() == n;
                }
                return false;
            }

            public void unfix() {
                n = -1;
                m = -1;
            }

            public void reset() {
                n = -1;
                m = -1;
                matrix = new Vector<Vector<T>>();
            }

            public boolean exist(Vector<T> element) {
                for (int i = 0; i < matrix.size(); i++) {
                    if (matrix.elementAt(i).equals(element)) {
                        return true;
                    }
                }
                return false;
            }

            public boolean exist(T element) {
                for (int i = 0; i < matrix.size(); i++) {
                    Vector<T> row = matrix.elementAt(i);
                    for (int j = 0; j < row.size(); j++) {
                        if (row.elementAt(j).equals(element)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            public int where(Vector<T> element) {
                for (int i = 0; i < matrix.size(); i++) {
                    if (matrix.elementAt(i).equals(element)) {
                        return i;
                    }
                }
                // new JWarning.UndefinedBehavior("The element is not found in the vector_2d.");
                return -1;
            }

            public boolean compare(vector_2d<T> other) {
                if (this.size() != other.size()) {
                    return false;
                }
                for (int i = 0; i < this.size(); i++) {
                    Vector<T> row1 = this.get(i);
                    Vector<T> row2 = other.get(i);
                    if (row1.size() != row2.size()) {
                        return false;
                    }
                    for (int j = 0; j < row1.size(); j++) {
                        if (!row1.elementAt(j).equals(row2.elementAt(j))) {
                            return false;
                        }
                    }
                }
                return true;
            }

            public boolean compare(Vector<Vector<T>> other) {
                if (this.size() != other.size()) {
                    return false;
                }
                for (int i = 0; i < this.size(); i++) {
                    Vector<T> row1 = this.get(i);
                    Vector<T> row2 = other.elementAt(i);
                    if (row1.size() != row2.size()) {
                        return false;
                    }
                    for (int j = 0; j < row1.size(); j++) {
                        if (!row1.elementAt(j).equals(row2.elementAt(j))) {
                            return false;
                        }
                    }
                }
                return true;
            }

            public boolean compare(Vector<T> element, int index) {
                if (this.size() <= index) {
                    return false;
                }
                Vector<T> row = this.get(index);
                if (row.size() != element.size()) {
                    return false;
                }
                for (int i = 0; i < row.size(); i++) {
                    if (!row.elementAt(i).equals(element.elementAt(i))) {
                        return false;
                    }
                }
                return true;
            }

            public boolean compare(T element, int i1, int i2) {
                if (this.size() <= i1) {
                    return false;
                }
                Vector<T> row = this.get(i1);
                if (row.size() <= i2) {
                    return false;
                }
                return row.elementAt(i2).equals(element);
            }
        }

        public static class vector_3d<T> {
            private int n, m, w;
            private Vector<Vector<Vector<T>>> matrix;

            public vector_3d() {
                n = -1;
                m = -1;
                w = -1;
                matrix = new Vector<Vector<Vector<T>>>();
            }

            public vector_3d(short size) {
                this.n = size;
                this.m = size;
                this.w = size;
            }

            public vector_3d(int n) {
                this.n = n;
            }

            public vector_3d(int n, int m) {
                this.n = n;
                this.m = m;
            }

            public vector_3d(int n, int m, int w) {
                this.n = n;
                this.m = m;
                this.w = w;
            }

            public vector_3d(Vector<Vector<Vector<T>>> matrix) {
                n = -1;
                m = -1;
                w = -1;
                this.matrix = matrix;
            }

            public vector_3d(vector_3d<T> other) {
                this.m = other.m;
                this.n = other.n;
                this.w = other.w;
                this.matrix = other.matrix;
            }

            public void reset() {
                n = -1;
                m = -1;
                w = -1;
                this.matrix = new Vector<Vector<Vector<T>>>();
            }

            public boolean is_fixed() {
                return n != -1 && m != -1 && w != -1;
            }

            public void fix(short size) {
                n = size;
                m = size;
                w = size;
            }

            public void fix(int n) {
                this.n = n;
            }

            public void fix(int n, int m) {
                this.n = n;
                this.m = m;
            }

            public void fix(int n, int m, int w) {
                this.n = n;
                this.m = m;
                this.w = w;
            }

            public void unfix() {
                n = -1;
                m = -1;
                w = -1;
            }

            public void set(Vector<Vector<Vector<T>>> matrix) {
            }

            public void set(vector_3d<T> other) {
                this.n = other.n;
                this.m = other.m;
                this.w = other.w;
                this.matrix = other.matrix;
            }
        }
    }

    public class virtual {
        private static final int U32_OFFSET = 0x80000000;
        private static final int U16_OFFSET = 0x8000;
        private static final int U8_OFFSET = 0x80;

        public static class ptr_8 {
            private byte value;

            public ptr_8() {
                value = -U8_OFFSET;
            }

            public ptr_8(byte value) {
                this.value = value;
            }

            public ptr_8(ptr_8 other) {
                this.value = other.value;
            }

            public void inc() {
                value++;
            }

            public void dec() {
                value--;
            }

            public void add(byte value) {
                this.value += value;
            }

            public void sub(byte value) {
                this.value -= value;
            }

            public void set(byte value) {
                this.value = value;
            }

            public void set(ptr_8 other) {
                this.value = other.value;
            }

            public int get() {
                return (int) (value + U8_OFFSET);
            }

            @Override
            public String toString() {
                return "ptr_8[ " + get() + " ]";
            }
        }

        public static class ptr_16 {
            private short value;

            public ptr_16() {
                value = -U16_OFFSET;
            }

            public ptr_16(short value) {
                this.value = value;
            }

            public ptr_16(byte value) {
                this.value = (short) value;
            }

            public ptr_16(ptr_8 other) {
                this.value = (short) other.get();
            }

            public ptr_16(ptr_16 other) {
                this.value = other.value;
            }

            public void inc() {
                value++;
            }

            public void dec() {
                value--;
            }

            public void add(short value) {
                this.value += value;
            }

            public void sub(short value) {
                this.value -= value;
            }

            public void set(short value) {
                this.value = value;
            }

            public void set(byte value) {
                this.value = (short) value;
            }

            public void set(ptr_8 other) {
                this.value = (short) other.get();
            }

            public void set(ptr_16 other) {
                this.value = other.value;
            }

            public int get() {
                return (int) (value + U16_OFFSET);
            }

            @Override
            public String toString() {
                return "ptr_16[ " + get() + " ]";
            }
        }

        public static class ptr_32 {
            private int value;

            public ptr_32() {
                value = -U32_OFFSET;
            }

            public ptr_32(byte value) {
                this.value = value;
            }

            public ptr_32(short value) {
                this.value = value;
            }

            public ptr_32(int value) {
                this.value = value;
            }

            public ptr_32(ptr_8 other) {
                this.value = other.get();
            }

            public ptr_32(ptr_16 other) {
                this.value = other.get();
            }

            public ptr_32(ptr_32 other) {
                this.value = other.value;
            }

            public void inc() {
                value++;
            }

            public void dec() {
                value--;
            }

            public void add(int value) {
                this.value += value;
            }

            public void sub(int value) {
                this.value -= value;
            }

            public void set(byte value) {
                this.value = value;
            }

            public void set(short value) {
                this.value = value;
            }

            public void set(int value) {
                this.value = value;
            }

            public void set(ptr_8 other) {
                this.value = other.get();
            }

            public void set(ptr_16 other) {
                this.value = other.get();
            }

            public void set(ptr_32 other) {
                this.value = other.value;
            }

            public long get() {
                return (long) (this.value + U32_OFFSET);
            }

            @Override
            public String toString() {
                return "ptr_32[ " + get() + " ]";
            }
        }

        public static class ptr_64 {
            private long value;

            public ptr_64() {
                value = -((long) U32_OFFSET * 2);
            }

            public ptr_64(byte value) {
                this.value = value;
            }

            public ptr_64(short value) {
                this.value = value;
            }

            public ptr_64(int value) {
                this.value = value;
            }

            public ptr_64(long value) {
                this.value = value;
            }

            public ptr_64(ptr_8 other) {
                this.value = other.get();
            }

            public ptr_64(ptr_16 other) {
                this.value = other.get();
            }

            public ptr_64(ptr_32 other) {
                this.value = other.get();
            }

            public ptr_64(ptr_64 other) {
                this.value = other.value;
            }

            public void inc() {
                value++;
            }

            public void dec() {
                value--;
            }

            public void add(long value) {
                this.value += value;
            }

            public void sub(long value) {
                this.value -= value;
            }

            public void set(byte value) {
                this.value = value;
            }

            public void set(short value) {
                this.value = value;
            }

            public void set(int value) {
                this.value = value;
            }

            public void set(long value) {
                this.value = value;
            }

            public void set(ptr_8 other) {
                this.value = other.get();
            }

            public void set(ptr_16 other) {
                this.value = other.get();
            }

            public void set(ptr_32 other) {
                this.value = other.get();
            }

            public void set(ptr_64 other) {
                this.value = other.value;
            }

            public long get() {
                return (long) (this.value + ((long) U32_OFFSET * 2));
            }

            @Override
            public String toString() {
                return "ptr_64[ " + get() + " ]";
            }
        }
    }
}