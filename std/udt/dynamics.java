package lava.std.udt;

public class dynamics {
    private static final byte byte_code = 0, bool_code = 1,
            char_code = 2, short_code = 3, int_code = 4,
            float_code = 5, double_code = 6,
            long_code = 7, null_code = -1;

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
}