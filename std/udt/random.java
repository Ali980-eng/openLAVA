package lava.std.udt;

import java.util.Random;
import java.util.ArrayList;
import java.util.List;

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