package lava;

import java.security.InvalidParameterException;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;
import java.util.Vector;

import lava.udt.BFS.BFS_16;
import lava.udt.tuples.*;

public class msl {

    public class emulator {
        public static final byte Siemens = 103;
        public static final byte Mitsubishi = 105;
        public static final byte IEC1131_3 = 61;
        public static final byte OMRON = 79;

        public static class PLCType {
            private byte code;

            public PLCType() {
                this.code = 0;
            }

            public PLCType(byte code) {
                this.code = code;
            }

            public PLCType(PLCType other) {
                this.code = other.code;
            }

            public PLCType(String name) {
                String temp = udt.capitalized_cast(name);
                byte result = 0;
                for (char cloop : temp.toCharArray()) {
                    result += cloop;
                }
                code = (byte) (result / temp.length());
            }

            public void reset() {
                this.code = 0;
            }

            public void set(byte code) {
                this.code = code;
            }

            public void set(PLCType other) {
                this.code = other.code;
            }

            public void set(String name) {
                String temp = udt.capitalized_cast(name);
                byte result = 0;
                for (char cloop : temp.toCharArray()) {
                    result += cloop;
                }
                code = (byte) (result / temp.length());
            }

            public String name() {
                switch (code) {
                    case Siemens:
                        return "Siemens";
                    case Mitsubishi:
                        return "Mitsubishi";
                    case OMRON:
                        return "OMRON";
                    case IEC1131_3:
                        return "IEC1131_3";
                    default:
                        return "unkown";
                }
            }

            public byte get() {
                return code;
            }
        }

        public static class registerCode {
            private byte register;

            public registerCode() {
                register = 0;
            }

            public registerCode(byte register) {
                this.register = register;
            }

            public registerCode(registerCode other) {
                this.register = other.register;
            }

            public void reset() {
                this.register = 0;
            }

            public void set(byte register) {
                this.register = register;
            }

            public void set(registerCode other) {
                this.register = other.register;
            }

            public byte get() {
                return register;
            }

            public boolean eq(byte register) {
                return this.register == register;
            }

            public boolean eq(registerCode other) {
                return eq(other.register);
            }
        }

        public static class ILEumlator {
            private static class timer {
                private static double Preset = 0,
                        Accumulated = 0, timebase = 0;
                private static BFS_16 States = new BFS_16();
            }

            private static class counter {
                private static double Preset = 0,
                        Accumulated = 0;
                private static BFS_16 States = new BFS_16();
            }

            private static class SiemensUnit {
                public static byte VB100 = 0,
                        VB110 = 0, VB120 = 0, VB200 = 0;
                public static short VW100 = 0,
                        VW110 = 0, VW120 = 0, VW200 = 0;
                public static int AC0 = 0, AC1 = 0, AC2 = 0, AC3 = 0;
                public static Vector<Boolean> input = new Vector<>();
                public static Vector<Boolean> ouput = new Vector<>();
            }

        }

        public static class eum8085 {

        }

        public static final registerCode Ax = new registerCode((byte) 0),
                Bx = new registerCode((byte) 1),
                Cx = new registerCode((byte) 2),
                Dx = new registerCode((byte) 3),
                Ah = new registerCode((byte) 4),
                Al = new registerCode((byte) 5),
                Bh = new registerCode((byte) 6),
                Bl = new registerCode((byte) 7),
                Ch = new registerCode((byte) 8),
                Cl = new registerCode((byte) 9),
                Dh = new registerCode((byte) 10),
                Dl = new registerCode((byte) 11),
                Sp = new registerCode((byte) 12),
                Bp = new registerCode((byte) 13),
                Di = new registerCode((byte) 14),
                Si = new registerCode((byte) 15);

        public static class eum8086 {
            private short AX, BX, CX, DX, SP, BP, DI, SI;
            private Map<String, Byte> DS, ES;
            private Stack<Byte> SS;
            private Map<String, Short> CS;
            private BFS_16 Flag_Register;

            public eum8086() {
                AX = 0;
                BX = 0;
                CX = 0;
                DX = 0;
                SP = 0;
                BP = 0;
                DI = 0;
                SI = 0;
                CS = new HashMap<String, Short>();
                DS = new HashMap<String, Byte>();
                SS = new Stack<Byte>();
                ES = new HashMap<String, Byte>();
                Flag_Register = new BFS_16();
            }

            public eum8086(eum8086 other) {
                this.AX = other.AX;
                this.BX = other.BX;
                this.CX = other.CX;
                this.DX = other.DX;
                this.SP = other.SP;
                this.BP = other.BP;
                this.DI = other.DI;
                this.SI = other.SI;
                this.CS = new HashMap<String, Short>(other.CS);
                this.DS = new HashMap<String, Byte>(other.DS);
                this.SS = new Stack<Byte>();
                this.SS.addAll(other.SS);
                this.ES = new HashMap<String, Byte>(other.ES);
                this.Flag_Register = new BFS_16(other.Flag_Register);
            }

            public short get(registerCode reg) {
                if (reg.eq(Ax)) return AX;
                if (reg.eq(Bx)) return BX;
                if (reg.eq(Cx)) return CX;
                if (reg.eq(Dx)) return DX;
                if (reg.eq(Sp)) return SP;
                if (reg.eq(Bp)) return BP;
                if (reg.eq(Di)) return DI;
                if (reg.eq(Si)) return SI;
                throw new InvalidParameterException("Unsupported 16-bit register.");
            }

            public byte getByte(registerCode reg) {
                if (reg.eq(Ah)) return (byte) ((AX >>> 8) & 0xFF);
                if (reg.eq(Al)) return (byte) (AX & 0xFF);
                if (reg.eq(Bh)) return (byte) ((BX >>> 8) & 0xFF);
                if (reg.eq(Bl)) return (byte) (BX & 0xFF);
                if (reg.eq(Ch)) return (byte) ((CX >>> 8) & 0xFF);
                if (reg.eq(Cl)) return (byte) (CX & 0xFF);
                if (reg.eq(Dh)) return (byte) ((DX >>> 8) & 0xFF);
                if (reg.eq(Dl)) return (byte) (DX & 0xFF);
                throw new InvalidParameterException("Unsupported 8-bit register.");
            }

            public void mov(registerCode reg, byte value) {
                if (reg.eq(Al)) {
                    this.AX = (short) ((this.AX & 0xFF00) | (value & 0xFF));
                } else if (reg.eq(Ah)) {
                    this.AX = (short) ((this.AX & 0x00FF) | ((value & 0xFF) << 8));
                } else if (reg.eq(Bl)) {
                    this.BX = (short) ((this.BX & 0xFF00) | (value & 0xFF));
                } else if (reg.eq(Bh)) {
                    this.BX = (short) ((this.BX & 0x00FF) | ((value & 0xFF) << 8));
                } else if (reg.eq(Cl)) {
                    this.CX = (short) ((this.CX & 0xFF00) | (value & 0xFF));
                } else if (reg.eq(Ch)) {
                    this.CX = (short) ((this.CX & 0x00FF) | ((value & 0xFF) << 8));
                } else if (reg.eq(Dl)) {
                    this.DX = (short) ((this.DX & 0xFF00) | (value & 0xFF));
                } else if (reg.eq(Dh)) {
                    this.DX = (short) ((this.DX & 0x00FF) | ((value & 0xFF) << 8));
                } else {
                    throw new InvalidParameterException(
                            "the register have to be 16-bit wide.");
                }
            }

            public void mov(registerCode reg, short value) {
                if (reg.eq(Ax)) {
                    this.AX = value;
                } else if (reg.eq(Bx)) {
                    this.BX = value;
                } else if (reg.eq(Cx)) {
                    this.CX = value;
                } else if (reg.eq(Dx)) {
                    this.DX = value;
                } else if (reg.eq(Sp)) {
                    this.SP = value;
                } else if (reg.eq(Bp)) {
                    this.BP = value;
                } else if (reg.eq(Di)) {
                    this.DI = value;
                } else if (reg.eq(Si)) {
                    this.SI = value;
                } else {
                    throw new InvalidParameterException(
                            "the register have to be 16-bit wide.");
                }
            }

            public void mov(registerCode reg1, registerCode reg2) {
                if (reg1.eq(Ax) && reg2.eq(Bx)) {
                    this.AX = this.BX;
                } else if (reg1.eq(Ax) && reg2.eq(Cx)) {
                    this.AX = this.CX;
                } else if (reg1.eq(Ax) && reg2.eq(Dx)) {
                    this.AX = this.DX;
                } else if (reg1.eq(Bx) && reg2.eq(Ax)) {
                    this.BX = this.AX;
                } else if (reg1.eq(Bx) && reg2.eq(Cx)) {
                    this.BX = this.CX;
                } else if (reg1.eq(Bx) && reg2.eq(Dx)) {
                    this.BX = this.DX;
                } else if (reg1.eq(Cx) && reg2.eq(Ax)) {
                    this.CX = this.AX;
                } else if (reg1.eq(Cx) && reg2.eq(Bx)) {
                    this.CX = this.BX;
                } else if (reg1.eq(Cx) && reg2.eq(Dx)) {
                    this.CX = this.DX;
                } else if (reg1.eq(Dx) && reg2.eq(Ax)) {
                    this.DX = this.AX;
                } else if (reg1.eq(Dx) && reg2.eq(Bx)) {
                    this.DX = this.BX;
                } else if (reg1.eq(Dx) && reg2.eq(Cx)) {
                    this.DX = this.CX;
                }
            }

            public void org(byte value) {
                CS.put("$origin", (short) (value & 0xFF));
            }

            public void org(short value) {
                CS.put("$origin", value);
            }

            public void add(registerCode reg, byte value) {
                if (reg.eq(Ax)) {
                    this.AX += value;
                } else if (reg.eq(Bx)) {
                    this.BX += value;
                } else if (reg.eq(Cx)) {
                    this.CX += value;
                } else if (reg.eq(Dx)) {
                    this.DX += value;
                }
            }

            public void add(registerCode reg, short value) {
                if (reg.eq(Ax)) {
                    this.AX += value;
                } else if (reg.eq(Bx)) {
                    this.BX += value;
                } else if (reg.eq(Cx)) {
                    this.CX += value;
                } else if (reg.eq(Dx)) {
                    this.DX += value;
                }
            }

            public void add(registerCode reg1, registerCode reg2) {
                if (reg1.eq(Ax) && reg2.eq(Bx)) {
                    this.AX += this.BX;
                } else if (reg1.eq(Ax) && reg2.eq(Cx)) {
                    this.AX += this.CX;
                } else if (reg1.eq(Ax) && reg2.eq(Dx)) {
                    this.AX += this.DX;
                } else if (reg1.eq(Bx) && reg2.eq(Ax)) {
                    this.BX += this.AX;
                } else if (reg1.eq(Bx) && reg2.eq(Cx)) {
                    this.BX += this.CX;
                } else if (reg1.eq(Bx) && reg2.eq(Dx)) {
                    this.BX += this.DX;
                } else if (reg1.eq(Cx) && reg2.eq(Ax)) {
                    this.CX += this.AX;
                } else if (reg1.eq(Cx) && reg2.eq(Bx)) {
                    this.CX += this.BX;
                } else if (reg1.eq(Cx) && reg2.eq(Dx)) {
                    this.CX += this.DX;
                } else if (reg1.eq(Dx) && reg2.eq(Ax)) {
                    this.DX += this.AX;
                } else if (reg1.eq(Dx) && reg2.eq(Bx)) {
                    this.DX += this.BX;
                } else if (reg1.eq(Dx) && reg2.eq(Cx)) {
                    this.DX += this.CX;
                }
            }

            public void sub(registerCode reg, byte value) {
                if (reg.eq(Ax)) {
                    this.AX -= value;
                } else if (reg.eq(Bx)) {
                    this.BX -= value;
                } else if (reg.eq(Cx)) {
                    this.CX -= value;
                } else if (reg.eq(Dx)) {
                    this.DX -= value;
                }
            }

            public void sub(registerCode reg, short value) {
                if (reg.eq(Ax)) {
                    this.AX -= value;
                } else if (reg.eq(Bx)) {
                    this.BX -= value;
                } else if (reg.eq(Cx)) {
                    this.CX -= value;
                } else if (reg.eq(Dx)) {
                    this.DX -= value;
                }
            }

            public void sub(registerCode reg1, registerCode reg2) {
                if (reg1.eq(Ax) && reg2.eq(Bx)) {
                    this.AX -= this.BX;
                } else if (reg1.eq(Ax) && reg2.eq(Cx)) {
                    this.AX -= this.CX;
                } else if (reg1.eq(Ax) && reg2.eq(Dx)) {
                    this.AX -= this.DX;
                } else if (reg1.eq(Bx) && reg2.eq(Ax)) {
                    this.BX -= this.AX;
                } else if (reg1.eq(Bx) && reg2.eq(Cx)) {
                    this.BX -= this.CX;
                } else if (reg1.eq(Bx) && reg2.eq(Dx)) {
                    this.BX -= this.DX;
                } else if (reg1.eq(Cx) && reg2.eq(Ax)) {
                    this.CX -= this.AX;
                } else if (reg1.eq(Cx) && reg2.eq(Bx)) {
                    this.CX -= this.BX;
                } else if (reg1.eq(Cx) && reg2.eq(Dx)) {
                    this.CX -= this.DX;
                } else if (reg1.eq(Dx) && reg2.eq(Ax)) {
                    this.DX -= this.AX;
                } else if (reg1.eq(Dx) && reg2.eq(Bx)) {
                    this.DX -= this.BX;
                } else if (reg1.eq(Dx) && reg2.eq(Cx)) {
                    this.DX -= this.CX;
                }
            }

            public void mul(registerCode reg, byte value) {
                if (reg.eq(Bl)) {
                    this.BX = (short) (BX * (value & 0xFF));
                } else if (reg.eq(Cl)) {
                    this.CX = (short) (CX * (value & 0xFF));
                } else if (reg.eq(Dl)) {
                    this.DX = (short) (DX * (value & 0xFF));
                } else if (reg.eq(Bh)) {
                    this.BX = (short) (BX * (value & 0xFF));
                } else if (reg.eq(Ch)) {
                    this.CX = (short) (CX * (value & 0xFF));
                } else if (reg.eq(Dh)) {
                    this.DX = (short) (DX * (value & 0xFF));
                } else if (reg.eq(Ax)) {
                    this.AX = (short) (AX * (value & 0xFF));
                } else if (reg.eq(Bx)) {
                    this.BX = (short) (BX * (value & 0xFF));
                } else if (reg.eq(Cx)) {
                    this.CX = (short) (CX * (value & 0xFF));
                } else if (reg.eq(Dx)) {
                    this.DX = (short) (DX * (value & 0xFF));
                }
            }

            public void mul(registerCode reg1, registerCode reg2) {
                if (!is16BitRegister(reg2)) {
                    throw new InvalidParameterException("the source register has to be 16-bit wide.");
                }
                short right = get(reg2);
                if (reg1.eq(Ax)) AX = (short) (AX * right);
                else if (reg1.eq(Bx)) BX = (short) (BX * right);
                else if (reg1.eq(Cx)) CX = (short) (CX * right);
                else if (reg1.eq(Dx)) DX = (short) (DX * right);
                else throw new InvalidParameterException("the destination register has to be 16-bit wide.");
            }

            private boolean is16BitRegister(registerCode reg) {
                return reg.eq(Ax) || reg.eq(Bx) || reg.eq(Cx) || reg.eq(Dx)
                        || reg.eq(Sp) || reg.eq(Bp) || reg.eq(Di) || reg.eq(Si);
            }

            public void inc(registerCode reg) {
                if (reg.eq(Ax)) {
                    this.AX++;
                } else if (reg.eq(Bx)) {
                    this.BX++;
                } else if (reg.eq(Cx)) {
                    this.CX++;
                } else if (reg.eq(Dx)) {
                    this.DX++;
                }
            }

            public void dec(registerCode reg) {
                if (reg.eq(Ax)) {
                    this.AX--;
                } else if (reg.eq(Bx)) {
                    this.BX--;
                } else if (reg.eq(Cx)) {
                    this.CX--;
                } else if (reg.eq(Dx)) {
                    this.DX--;
                }
            }
        }
    }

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
                variable_symbol.put(symbol, value);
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
            private final String expression;
            private int position;

            public equation_parser() {
                expression = "";
                position = 0;
            }

            public equation_parser(String expression) {
                if (expression == null || expression.trim().isEmpty()) {
                    throw new InvalidParameterException("the equation is empty and cannot be parsed.");
                }
                this.expression = expression;
                position = 0;
            }

            public double evaluate() {
                if (expression.isEmpty()) {
                    throw new InvalidParameterException("the equation is empty and cannot be parsed.");
                }
                double result = parseExpression();
                skipWhitespace();
                if (position != expression.length()) {
                    throw new InvalidParameterException("Unexpected character at position " + position + ".");
                }
                return result;
            }

            private double parseExpression() {
                double result = parseTerm();
                while (true) {
                    skipWhitespace();
                    if (match('+')) result += parseTerm();
                    else if (match('-')) result -= parseTerm();
                    else return result;
                }
            }

            private double parseTerm() {
                double result = parseUnary();
                while (true) {
                    skipWhitespace();
                    if (match('*')) result *= parseUnary();
                    else if (match('/')) {
                        double divisor = parseUnary();
                        if (divisor == 0.0) throw new ArithmeticException("Division by zero.");
                        result /= divisor;
                    } else if (match('%')) {
                        double divisor = parseUnary();
                        if (divisor == 0.0) throw new ArithmeticException("Modulo by zero.");
                        result %= divisor;
                    } else return result;
                }
            }

            private double parseUnary() {
                skipWhitespace();
                if (match('+')) return parseUnary();
                if (match('-')) return -parseUnary();
                return parsePower();
            }

            private double parsePower() {
                double result = parsePrimary();
                skipWhitespace();
                if (match('^')) result = Math.pow(result, parseUnary());
                return result;
            }

            private double parsePrimary() {
                skipWhitespace();
                if (match('(')) {
                    double result = parseExpression();
                    if (!match(')')) throw new InvalidParameterException("Missing closing parenthesis.");
                    return result;
                }
                if (position < expression.length() && Character.isDigit(expression.charAt(position))) {
                    int start = position;
                    while (position < expression.length()
                            && (Character.isDigit(expression.charAt(position))
                                || expression.charAt(position) == '.')) {
                        position++;
                    }
                    try {
                        return Double.parseDouble(expression.substring(start, position));
                    } catch (NumberFormatException e) {
                        throw new InvalidParameterException("Invalid number.");
                    }
                }
                if (position < expression.length() && Character.isLetter(expression.charAt(position))) {
                    char symbol = expression.charAt(position++);
                    if (!variable_symbol.containsKey(symbol)) {
                        throw new InvalidParameterException("Unknown variable: " + symbol);
                    }
                    Double value = variable_symbol.get(symbol);
                    if (value == null) throw new InvalidParameterException("Variable " + symbol + " has no value.");
                    return value;
                }
                throw new InvalidParameterException("Unexpected character at position " + position + ".");
            }

            private boolean match(char symbol) {
                skipWhitespace();
                if (position < expression.length() && expression.charAt(position) == symbol) {
                    position++;
                    return true;
                }
                return false;
            }

            private void skipWhitespace() {
                while (position < expression.length() && Character.isWhitespace(expression.charAt(position))) {
                    position++;
                }
            }
        }

        public static double evaluate(String expression) {
            return new equation_parser(expression).evaluate();
        }
    }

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
            triple_t<Double> result = new triple_t<>(0.0, 0.0, 0.0);

            try {
                String iValue = tokens.getOrDefault('i', "0");
                double iParsed = iValue.isEmpty() || iValue.equals("+") ? 1.0
                        : iValue.equals("-") ? -1.0 : Double.parseDouble(iValue);
                result.set(iParsed, result.get(2), result.get(3));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid i component: " + tokens.get('i'), e);
            }

            try {
                String jValue = tokens.getOrDefault('j', "0");
                double jParsed = jValue.isEmpty() || jValue.equals("+") ? 1.0
                        : jValue.equals("-") ? -1.0 : Double.parseDouble(jValue);
                result.set(result.get(1), jParsed, result.get(3));
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Invalid j component: " + tokens.get('j'), e);
            }

            try {
                String kValue = tokens.getOrDefault('k', "0");
                double kParsed = kValue.isEmpty() || kValue.equals("+") ? 1.0
                        : kValue.equals("-") ? -1.0 : Double.parseDouble(kValue);
                result.set(result.get(1), result.get(2), kParsed);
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
}