package lava.std.udt;

import java.lang.String;
import java.lang.StringBuilder;
import java.util.Vector;

public class BFS {

    // Using static inner class as in the original code
    public static class BFS_8 {

        // char is 16-bit unsigned, but we use it to represent 8 flags.
        private byte fsystem = 0; // Initialize to 0

        public BFS_8() {
            fsystem |= 0xFF;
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
        }

        public BFS_16(BFS_8 lower) {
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