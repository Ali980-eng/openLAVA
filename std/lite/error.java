package lava.std.lite;

import java.util.Vector;

public class error {
    private final static byte CAST_ERROR = 1,
            INTERNAL_ERROR = 2,
            STATIC_ERROR = 3;
    private static short error_index = 0;
    private static Vector<Byte> error_type = new Vector<Byte>();
    private static Vector<Short> error_postions = new Vector<Short>();

    public static class cast_error {
        public cast_error() {
            System.out.println("Cast Error");
            error_type.add(CAST_ERROR);
            error_postions.add(error_index++);
        }

        public cast_error(String msg) {
            System.out.println("Cast Error: " + msg);
            error_type.add(CAST_ERROR);
            error_postions.add(error_index++);
        }
    }

    public static class internal_error {
        public internal_error() {
            System.out.println("Internal Error");
            error_type.add(INTERNAL_ERROR);
            error_postions.add(error_index++);
        }

        public internal_error(String msg) {
            System.out.println("Internal Error: " + msg);
            error_type.add(INTERNAL_ERROR);
            error_postions.add(error_index++);
        }
    }

    public static class static_error {
        public static_error() {
            System.out.println("Static Error");
            error_type.add(STATIC_ERROR);
            error_postions.add(error_index++);
        }

        public static_error(String msg) {
            System.out.println("Static Error: " + msg);
            error_type.add(STATIC_ERROR);
            error_postions.add(error_index++);
        }
    }
}
