package lava.std.udt;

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