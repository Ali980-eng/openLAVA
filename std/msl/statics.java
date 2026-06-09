package lava.std.msl;

import java.util.HashMap;
import java.util.Map;

import JUDT.JTuples.*;

public class statics {
    private static final byte IType = 1, JType = 2, KType = 3,
            NumType = 4, SignType = 5, OpreationType = 6;

    private static class CartesianTokens {
        private String Token = "";
        private byte Type = 0;

        public CartesianTokens() {
            Token = new String();
            analysis();
        }

        public CartesianTokens(String token) {
            Token = token;
            Type = 0;
        }

        public CartesianTokens(String token, byte type) {
            Token = token;
            Type = type;
        }

        public void analysis() {
            if (Token.equals("i")) {
                Type = IType;
            } else if (Token.equals("j")) {
                Type = JType;
            } else if (Token.equals("k")) {
                Type = KType;
            } else if (Token.equals("+") || Token.equals("-")
                    || Token.equals("*") || Token.equals("/")
                    || Token.equals("^")) {
                Type = OpreationType;
            } else {
                boolean isnum = true;
                for (char symbol : Token.toCharArray()) {
                    if ((symbol < '0' || symbol > '9') && symbol != '.') {
                        isnum = false;
                        break;
                    }
                }
                if (isnum) {
                    Type = NumType;
                } else if (Token.equals("+") || Token.equals("-")) {
                    Type = SignType;
                } else {
                    // new JWarning.BadInput();
                }
            }
        }

        public String getToken() {
            return Token;
        }
    }

    /**
     * Tokenizes a Cartesian vector equation string.
     * Parses strings like "2i + 3j - 4k" into coefficient maps.
     * Handles spaces and various operator formats.
     */
    private static Map<Character, String> CartesianLexer(String equation) {
        StringBuilder subvalue = new StringBuilder();
        Map<Character, String> result = new HashMap<>();
        String cleanEquation = equation.replaceAll("\\s+", ""); // Remove spaces

        for (int idx = 0; idx < cleanEquation.length(); idx++) {
            char symbol = cleanEquation.charAt(idx);

            if (symbol == 'i') {
                result.put('i', subvalue.toString().isEmpty() ? "1" : subvalue.toString());
                subvalue = new StringBuilder();
            } else if (symbol == 'j') {
                result.put('j', subvalue.toString().isEmpty() ? "1" : subvalue.toString());
                subvalue = new StringBuilder();
            } else if (symbol == 'k') {
                result.put('k', subvalue.toString().isEmpty() ? "1" : subvalue.toString());
                subvalue = new StringBuilder();
            } else if ((symbol >= '0' && symbol <= '9') || symbol == '.' || symbol == '+' || symbol == '-') {
                if (symbol == '-' && subvalue.length() == 0) {
                    subvalue.append('-');
                } else if (symbol == '+' && subvalue.length() > 0) {
                    continue;
                } else if (symbol == '+' && subvalue.length() == 0) {
                    continue;
                } else {
                    subvalue.append(symbol);
                }
            } else {
                throw new IllegalArgumentException("Invalid character in equation: " + symbol);
            }
        }
        return result;
    }

    /**
     * Parses token map into a triple of Double coefficients.
     * Converts string representations of coefficients to doubles.
     * Handles missing components (defaults to 0.0).
     */
    private static triple_t<Double> CartesianParser(Map<Character, String> tokens) {
        triple_t<Double> result = new triple_t<>();

        // Parse i component
        try {
            String iValue = tokens.getOrDefault('i', "0");
            double iParsed = iValue.isEmpty() || iValue.equals("+") ? 1.0
                    : iValue.equals("-") ? -1.0 : Double.parseDouble(iValue);
            result.set((double) 1, iParsed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid i component: " + tokens.get('i'), e);
        }

        // Parse j component
        try {
            String jValue = tokens.getOrDefault('j', "0");
            double jParsed = jValue.isEmpty() || jValue.equals("+") ? 1.0
                    : jValue.equals("-") ? -1.0 : Double.parseDouble(jValue);
            result.set((double) 2, jParsed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid j component: " + tokens.get('j'), e);
        }

        // Parse k component
        try {
            String kValue = tokens.getOrDefault('k', "0");
            double kParsed = kValue.isEmpty() || kValue.equals("+") ? 1.0
                    : kValue.equals("-") ? -1.0 : Double.parseDouble(kValue);
            result.set((double) 3, kParsed);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid k component: " + tokens.get('k'), e);
        }

        return result;
    }

    public static class CartesianVector {
        private double i, j, k;

        public CartesianVector() {
            i = 0;
            j = 0;
            k = 0;
        }

        public CartesianVector(float value) {
            i = value;
            j = value;
            k = value;
        }

        public CartesianVector(double i) {
            this.i = i;
        }

        public CartesianVector(double i, double j) {
            this.i = i;
            this.j = j;
        }

        public CartesianVector(double i, double j, double k) {
            this.i = i;
            this.j = j;
            this.k = k;
        }

        public CartesianVector(CartesianVector other) {
            this.i = other.i;
            this.j = other.j;
            this.k = other.k;
        }

        /**
         * Creates a CartesianVector from string representation.
         * Supports formats like "2i + 3j + 4k", "2i-3j+4k", or "i+j+k".
         * Missing components default to 0.
         * 
         * @param vector String in Cartesian form
         * @throws IllegalArgumentException if format is invalid
         */
        public CartesianVector(String vector) {
            if (vector == null || vector.trim().isEmpty()) {
                this.i = 0;
                this.j = 0;
                this.k = 0;
                return;
            }

            try {
                Map<Character, String> tokens = CartesianLexer(vector);
                triple_t<Double> parsed = CartesianParser(tokens);

                this.i = parsed.get(1);
                this.j = parsed.get(2);
                this.k = parsed.get(3);
            } catch (IllegalArgumentException e) {
                throw new IllegalArgumentException("Invalid vector format: " + vector, e);
            }
        }

        public void set(double i, double j) {
            this.i = i;
            this.j = j;
        }

        public void set(double i, double j, double k) {
            this.i = i;
            this.j = j;
            this.k = k;
        }

        /**
         * Returns string representation in Cartesian form.
         * Example: "2i + 3j - 4k"
         * Omits zero components.
         */
        @Override
        public String toString() {
            StringBuilder result = new StringBuilder();
            boolean hasComponent = false;

            if (i != 0) {
                result.append(formatComponent(i, 'i', false));
                hasComponent = true;
            }
            if (j != 0) {
                result.append(formatComponent(j, 'j', hasComponent));
                hasComponent = true;
            }
            if (k != 0) {
                result.append(formatComponent(k, 'k', hasComponent));
            }

            return result.length() == 0 ? "0" : result.toString();
        }

        /**
         * Helper method to format a single component with proper signs.
         */
        private String formatComponent(double value, char component, boolean needsSign) {
            StringBuilder sb = new StringBuilder();
            if (needsSign) {
                if (value > 0) {
                    sb.append(" + ");
                } else {
                    sb.append(" - ");
                    value = Math.abs(value);
                }
            } else if (value < 0) {
                sb.append("-");
                value = Math.abs(value);
            }

            if (value != 1.0) {
                if (value == (long) value) {
                    sb.append((long) value);
                } else {
                    sb.append(value);
                }
            }
            sb.append(component);
            return sb.toString();
        }

        /**
         * Gets a specific component value.
         * 
         * @param cret component character ('i', 'j', or 'k')
         * @return component value, or 0 if component not recognized
         */
        public double get(char cret) {
            switch (cret) {
                case 'i':
                    return i;
                case 'j':
                    return j;
                case 'k':
                    return k;
                default:
                    return 0;
            }
        }

        public CartesianVector get_copy() {
            return (new CartesianVector(this));
        }

        public void add(CartesianVector other) {
            this.i += other.i;
            this.j += other.j;
            this.k += other.k;
        }

        /**
         * Adds the given components to this vector.
         * 
         * @param i coefficient to add to i component
         * @param j coefficient to add to j component
         * @param k coefficient to add to k component
         */
        public void add(double i, double j, double k) {
            this.i += i;
            this.j += j;
            this.k += k;
        }

        public void add(double value, char ctype) {
            if (ctype == 'i') {
                i += value;
            } else if (ctype == 'j') {
                j += value;
            } else if (ctype == 'k') {
                k += value;
            }
        }

        public void add(double value) {
            i += value;
            j += value;
            k += value;
        }

        public void sub(CartesianVector other) {
            this.i -= other.i;
            this.j -= other.j;
            this.k -= other.k;
        }

        public void sub(double i, double j, double k) {
            this.i -= i;
            this.j -= j;
            this.k -= k;
        }

        public void sub(double value, char ctype) {
            if (ctype == 'i') {
                i -= value;
            } else if (ctype == 'j') {
                j -= value;
            } else if (ctype == 'k') {
                k -= value;
            }
        }

        public void sub(double value) {
            i -= value;
            j -= value;
            k -= value;
        }

        public void mul(CartesianVector other) {
            this.i *= other.i;
            this.j *= other.j;
            this.k *= other.k;
        }

        public void mul(double i, double j, double k) {
            this.i *= i;
            this.j *= j;
            this.k *= k;
        }

        public void mul(double value, char ctype) {
            if (ctype == 'i') {
                i *= value;
            } else if (ctype == 'j') {
                j *= value;
            } else if (ctype == 'k') {
                k *= value;
            }
        }

        public void mul(double value) {
            i *= value;
            j *= value;
            k *= value;
        }

        /**
         * Divides this vector component-wise by another vector.
         * 
         * @param other vector to divide by
         * @throws ArithmeticException if any component of other is zero
         */
        public void div(CartesianVector other) {
            if (other.i == 0 || other.j == 0 || other.k == 0) {
                throw new ArithmeticException("Cannot divide by zero component");
            }
            this.i /= other.i;
            this.j /= other.j;
            this.k /= other.k;
        }

        /**
         * Divides this vector component-wise by the given values.
         * 
         * @param i divisor for i component
         * @param j divisor for j component
         * @param k divisor for k component
         * @throws ArithmeticException if any divisor is zero
         */
        public void div(double i, double j, double k) {
            if (i == 0 || j == 0 || k == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }
            this.i /= i;
            this.j /= j;
            this.k /= k;
        }

        /**
         * Divides a specific component by a scalar value.
         * 
         * @param value divisor
         * @param ctype component ('i', 'j', or 'k')
         * @throws ArithmeticException if value is zero
         */
        public void div(double value, char ctype) {
            if (value == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }
            if (ctype == 'i') {
                i /= value;
            } else if (ctype == 'j') {
                j /= value;
            } else if (ctype == 'k') {
                k /= value;
            }
        }

        public void pow(double value, char ctype) {
            if (ctype == 'i') {
                i = Math.pow(i, value);
            } else if (ctype == 'j') {
                j = Math.pow(j, value);
            } else if (ctype == 'k') {
                k = Math.pow(k, value);
            }
        }

        public void pow(double value) {
            i = Math.pow(i, value);
            j = Math.pow(j, value);
            k = Math.pow(k, value);
        }

        public void inc() {
            i++;
            j++;
            k++;
        }

        public void inc(char ctype) {
            if (ctype == 'i') {
                i++;
            } else if (ctype == 'j') {
                j++;
            } else if (ctype == 'k') {
                k++;
            }
        }

        public void dec() {
            i--;
            j--;
            k--;
        }

        public void dec(char ctype) {
            if (ctype == 'i') {
                i--;
            } else if (ctype == 'j') {
                j--;
            } else if (ctype == 'k') {
                k--;
            }
        }

        public double Magnitude() {
            return Math.sqrt(
                    Math.pow(i, 2)
                            + Math.pow(j, 2)
                            + Math.pow(k, 2));
        }

        public String Component() {
            byte temp = 0;
            if (i != 0) {
                temp++;
            }
            if (j != 0) {
                temp++;
            }
            if (k != 0) {
                temp++;
            }
            if (temp == 1) {
                return "1D";
            } else if (temp == 2) {
                return "2D";
            } else if (temp == 3) {
                return "3D";
            } else {
                return "empty vector";
            }
        }
    }

    public void Definition() {
        System.out.println(
                "A vector represented by its components along" +
                        " the axes of a Cartesian coordinate system.");
    }
}