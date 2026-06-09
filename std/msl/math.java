package lava.std.msl;

import java.security.InvalidParameterException;
import java.util.Vector;
import java.util.HashMap;
import java.util.Map;

public class math {
    private static final byte nullOp = -1,
            null_token = 0, variable = 1, operator = 2,
            number = 3, addOp = 4, subOp = 5, mulOp = 6,
            divOp = 7, powOp = 8, eqOp = 9, modOp = 10;
    private static Map<Character, Double> variable_symbol = new HashMap<>();

    private static class token {
        private byte type;
        private byte operator_type;
        private char symbol;

        public token() {
            type = null_token;
            operator_type = nullOp;
            symbol = '\0';
        }

        public token(char symbol) {
            this.symbol = symbol;
            if (symbol >= '0' && symbol <= '9') {
                type = number;
            } else if (symbol == '-' || symbol == '+' ||
                    symbol == '*' || symbol == '^' || symbol == '='
                    || symbol == '%') {
                type = operator;
            } else if (variable_symbol.containsKey(symbol)) {
                type = variable;
            } else {
                throw new InvalidParameterException("Unknown symbol.");
            }
            if (type == operator) {
                switch (symbol) {
                    case '+':
                        operator_type = addOp;
                        break;
                    case '-':
                        operator_type = subOp;
                        break;
                    case '*':
                        operator_type = mulOp;
                        break;
                    case '/':
                        operator_type = divOp;
                        break;
                    case '%':
                        operator_type = modOp;
                        break;
                    case '^':
                        operator_type = powOp;
                        break;
                    case '=':
                        operator_type = eqOp;
                        break;
                    default:
                        operator_type = nullOp;
                        break;
                }
            } else {
                operator_type = nullOp;
            }
        }

        public void set(char symbol) {
            this.symbol = symbol;
            if (symbol >= '0' && symbol <= '9') {
                type = number;
            } else if (symbol == '-' || symbol == '+' ||
                    symbol == '*' || symbol == '^' || symbol == '='
                    || symbol == '%') {
                type = operator;
            } else if (variable_symbol.containsKey(symbol)) {
                type = variable;
            } else {
                throw new InvalidParameterException("Unknown symbol.");
            }
            if (type == operator) {
                switch (symbol) {
                    case '+':
                        operator_type = addOp;
                        break;
                    case '-':
                        operator_type = subOp;
                        break;
                    case '*':
                        operator_type = mulOp;
                        break;
                    case '/':
                        operator_type = divOp;
                        break;
                    case '%':
                        operator_type = modOp;
                        break;
                    case '^':
                        operator_type = powOp;
                        break;
                    case '=':
                        operator_type = eqOp;
                        break;
                    default:
                        operator_type = nullOp;
                        break;
                }
            }
        }

        public char get() {
            return symbol;
        }

        public byte type_byte() {
            return type;
        }

        public String type_name() {
            switch (type) {
                case variable:
                    return "variable";
                case operator:
                    return "operator";
                case number:
                    return "number";
                default:
                    return "null";
            }
        }

        public byte operator_byte() {
            return operator_type;
        }

        public String operator_name() {
            switch (symbol) {
                case '+':
                    return "add operator";
                case '-':
                    return "sub operator";
                case '*':
                    return "mul operator";
                case '/':
                    return "div operator";
                case '%':
                    return "mod operator";
                case '^':
                    return "power operator";
                case '=':
                    return "equal operator";
                default:
                    return "null operator";
            }
        }
    }

    public static void newVar(char symbol) {
        variable_symbol.put(symbol, null);
    }

    public static void newVar(char symbol, double value) {
        variable_symbol.put(symbol, value);
    }

    public static void setVarVal(char symbol, double value) {
        if (variable_symbol.containsKey(symbol)) {
            variable_symbol.replace(symbol, null, value);
        } else {
            throw new IllegalAccessError(
                    "the symbol doesn't exist in the variable " +
                            "symbol map.");
        }
    }

    private static class equation_lexer {
        private Vector<token> result;

        public equation_lexer() {
            result = new Vector<token>();
        }

        public equation_lexer(String equation) {
            if (equation.isEmpty()) {
                throw new InvalidParameterException(
                        "the equation is empty and can not by lexed.");
            }
            for (char c : equation.toCharArray()) {
                if (c == ' ') {
                    continue;
                } else {
                    result.add(new token(c));
                }
            }
        }

        public void set(String equation) {
            if (equation.isEmpty()) {
                throw new InvalidParameterException(
                        "the equation is empty and can not by lexed.");
            }
            for (char c : equation.toCharArray()) {
                if (c == ' ') {
                    continue;
                } else {
                    result.add(new token(c));
                }
            }
        }

        public Vector<token> get() {
            return result;
        }
    }

    private static class equation_parser {
        // private TreeMap<String, Double> result = new TreeMap<>();

        public equation_parser() {

        }
    }
}