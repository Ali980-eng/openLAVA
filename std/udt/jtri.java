package lava.std.udt;

public class jtri {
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
}