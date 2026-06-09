package lava.std.msl;

import java.security.InvalidParameterException;
import java.util.Vector;
import java.util.Timer;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

import JUDT.JString;
import JUDT.JBFS.BFS_16;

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
            String temp = JString.capitalized_cast(name);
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
            String temp = JString.capitalized_cast(name);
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
            this.SS = (Stack<Byte>) other.SS.clone();
            this.ES = new HashMap<String, Byte>(other.ES);
            this.Flag_Register = new BFS_16(other.Flag_Register);
        }

        public void mov(registerCode reg, byte value) {
            if (reg.eq(Al)) {
                this.AX = value;
            } else if (reg.eq(Ah)) {
                this.AX = value;
                this.AX <<= 8;
            } else if (reg.eq(Bl)) {
                this.BX = value;
            } else if (reg.eq(Bh)) {
                this.BX = value;
                this.BX <<= 8;
            } else if (reg.eq(Cl)) {
                this.CX = value;
            } else if (reg.eq(Ch)) {
                this.CX = value;
                this.CX <<= 8;
            } else if (reg.eq(Dl)) {
                this.CX = value;
            } else if (reg.eq(Dh)) {
                this.CX = value;
                this.CX <<= 8;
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

        }

        public void org(short value) {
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
                this.BX *= value;
            } else if (reg.eq(Cl)) {
                this.CX *= value;
            } else if (reg.eq(Dl)) {
                this.DX *= value;
            } else if (reg.eq(Bh)) {
                this.BX *= value;
            } else if (reg.eq(Ch)) {
                this.CX *= value;
            } else if (reg.eq(Dh)) {
                this.DX *= value;
            }
        }

        public void mul(registerCode reg1, registerCode reg2) {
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