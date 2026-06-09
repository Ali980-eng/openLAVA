package lava.std.udt;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import JLite.JException;

/**
 * JType: Runtime Type Detection and Inspection System
 * Provides comprehensive type information and classification for Java primitive
 * types and strings.
 * 
 * Supported Types:
 * - Primitive: byte, boolean, char, short, int, float, long, double
 * - Reference: String
 * - Special: null
 * 
 * Features:
 * - Automatic type detection from values
 * - Type name and size information
 * - Type classification (primitive, reference, null)
 * - Type conversion utilities
 * - Comparison and equality checking
 * - Detailed type information retrieval
 * 
 * Usage Example:
 * 
 * <pre>
 * TypeDetector detector = new TypeDetector(42);
 * System.out.println(detector.getTypeName()); // "int"
 * System.out.println(detector.getTypeSize()); // 4
 * System.out.println(detector.isPrimitive()); // true
 * </pre>
 * 
 * @author Engineering Libraries Collection
 * @version 2.0
 */
public class type {

    /**
     * Type codes for identification.
     */
    private static final byte BYTE_TYPE = 0;
    private static final byte BOOLEAN_TYPE = 1;
    private static final byte CHAR_TYPE = 2;
    private static final byte SHORT_TYPE = 3;
    private static final byte INT_TYPE = 4;
    private static final byte FLOAT_TYPE = 5;
    private static final byte LONG_TYPE = 6;
    private static final byte DOUBLE_TYPE = 7;
    private static final byte STRING_TYPE = 8;
    private static final byte NULL_TYPE = -1;

    /**
     * Enum for type classification.
     */
    public enum TypeCategory {
        /**
         * 8-bit signed integer type.
         */
        BYTE("byte", 1, true, true),
        /**
         * Boolean type.
         */
        BOOLEAN("boolean", 1, true, true),
        /**
         * Character type.
         */
        CHARACTER("char", 2, true, true),
        /**
         * 16-bit signed integer type.
         */
        SHORT("short", 2, true, true),
        /**
         * 32-bit signed integer type.
         */
        INTEGER("int", 4, true, true),
        /**
         * 32-bit floating point type.
         */
        FLOATING("float", 4, true, false),
        /**
         * 64-bit signed integer type.
         */
        LONG_VAL("long", 8, true, true),
        /**
         * 64-bit floating point type.
         */
        DOUBLE_VAL("double", 8, true, false),
        /**
         * String reference type.
         */
        STRING("String", -1, false, false),
        /**
         * Null type.
         */
        NULL("null", 0, false, false);

        private final String name;
        private final int size;
        private final boolean primitive;
        private final boolean integral;

        /**
         * Constructor for TypeCategory enum.
         * 
         * @param name      type name
         * @param size      type size in bytes (-1 for variable)
         * @param primitive true if primitive type
         * @param integral  true if integral type
         */
        TypeCategory(String name, int size, boolean primitive, boolean integral) {
            this.name = name;
            this.size = size;
            this.primitive = primitive;
            this.integral = integral;
        }

        /**
         * Gets type name.
         * 
         * @return type name string
         */
        public String getName() {
            return name;
        }

        /**
         * Gets type size in bytes.
         * 
         * @return size (-1 if variable)
         */
        public int getSize() {
            return size;
        }

        /**
         * Checks if type is primitive.
         * 
         * @return true if primitive
         */
        public boolean isPrimitive() {
            return primitive;
        }

        /**
         * Checks if type is integral.
         * 
         * @return true if integral (byte, boolean, char, short, int, long)
         */
        public boolean isIntegral() {
            return integral;
        }
    }

    /**
     * TypeDetector: Runtime type detection and information retrieval.
     * Automatically detects and stores type information from values.
     */
    public static class TypeDetector {
        private byte typeId;
        private LocalDateTime detectionTime;
        private String lastValueString;

        /**
         * Default constructor. Initializes to null type.
         */
        public TypeDetector() {
            typeId = NULL_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = "null";
        }

        /**
         * Constructor from byte value.
         * 
         * @param val byte value
         */
        public TypeDetector(byte val) {
            typeId = BYTE_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from boolean value.
         * 
         * @param val boolean value
         */
        public TypeDetector(boolean val) {
            typeId = BOOLEAN_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from char value.
         * 
         * @param val character value
         */
        public TypeDetector(char val) {
            typeId = CHAR_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from short value.
         * 
         * @param val short value
         */
        public TypeDetector(short val) {
            typeId = SHORT_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from int value.
         * 
         * @param val integer value
         */
        public TypeDetector(int val) {
            typeId = INT_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from float value.
         * 
         * @param val float value
         */
        public TypeDetector(float val) {
            typeId = FLOAT_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from long value.
         * 
         * @param val long value
         */
        public TypeDetector(long val) {
            typeId = LONG_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from double value.
         * 
         * @param val double value
         */
        public TypeDetector(double val) {
            typeId = DOUBLE_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Constructor from String value.
         * 
         * @param val string value
         */
        public TypeDetector(String val) {
            typeId = STRING_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = val != null ? val : "null";
        }

        /**
         * Copy constructor.
         * 
         * @param other TypeDetector to copy
         */
        public TypeDetector(TypeDetector other) {
            if (other == null) {
                throw new JException.NullValue("Cannot copy null TypeDetector");
            }
            this.typeId = other.typeId;
            this.detectionTime = other.detectionTime;
            this.lastValueString = other.lastValueString;
        }

        /**
         * Sets type from byte value.
         * 
         * @param val byte value
         */
        public void setType(byte val) {
            typeId = BYTE_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from boolean value.
         * 
         * @param val boolean value
         */
        public void setType(boolean val) {
            typeId = BOOLEAN_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from char value.
         * 
         * @param val character value
         */
        public void setType(char val) {
            typeId = CHAR_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from short value.
         * 
         * @param val short value
         */
        public void setType(short val) {
            typeId = SHORT_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from int value.
         * 
         * @param val integer value
         */
        public void setType(int val) {
            typeId = INT_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from float value.
         * 
         * @param val float value
         */
        public void setType(float val) {
            typeId = FLOAT_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from long value.
         * 
         * @param val long value
         */
        public void setType(long val) {
            typeId = LONG_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from double value.
         * 
         * @param val double value
         */
        public void setType(double val) {
            typeId = DOUBLE_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = String.valueOf(val);
        }

        /**
         * Sets type from String value.
         * 
         * @param val string value
         */
        public void setType(String val) {
            typeId = STRING_TYPE;
            detectionTime = LocalDateTime.now();
            lastValueString = val != null ? val : "null";
        }

        /**
         * Sets type from another TypeDetector.
         * 
         * @param other TypeDetector to copy
         */
        public void setType(TypeDetector other) {
            if (other == null) {
                throw new JException.NullValue("Cannot set type from null TypeDetector");
            }
            this.typeId = other.typeId;
            this.detectionTime = LocalDateTime.now();
            this.lastValueString = other.lastValueString;
        }

        /**
         * Gets the type name.
         * 
         * @return type name as string
         */
        public String getTypeName() {
            return getTypeCategory().getName();
        }

        /**
         * Gets the type category enum.
         * 
         * @return TypeCategory enum value
         */
        public TypeCategory getTypeCategory() {
            switch (typeId) {
                case BYTE_TYPE:
                    return TypeCategory.BYTE;
                case BOOLEAN_TYPE:
                    return TypeCategory.BOOLEAN;
                case CHAR_TYPE:
                    return TypeCategory.CHARACTER;
                case SHORT_TYPE:
                    return TypeCategory.SHORT;
                case INT_TYPE:
                    return TypeCategory.INTEGER;
                case FLOAT_TYPE:
                    return TypeCategory.FLOATING;
                case LONG_TYPE:
                    return TypeCategory.LONG_VAL;
                case DOUBLE_TYPE:
                    return TypeCategory.DOUBLE_VAL;
                case STRING_TYPE:
                    return TypeCategory.STRING;
                case NULL_TYPE:
                    return TypeCategory.NULL;
                default:
                    return TypeCategory.NULL;
            }
        }

        /**
         * Gets the type size in bytes.
         * 
         * @return size in bytes, or -1 for variable size (String), or 0 for null
         */
        public int getTypeSize() {
            return getTypeCategory().getSize();
        }

        /**
         * Gets the type ID code.
         * 
         * @return internal type code
         */
        public byte getTypeId() {
            return typeId;
        }

        /**
         * Checks if type is null.
         * 
         * @return true if null type
         */
        public boolean isNull() {
            return typeId == NULL_TYPE;
        }

        /**
         * Checks if type is primitive.
         * 
         * @return true if primitive type (byte, boolean, char, short, int, float, long,
         *         double)
         */
        public boolean isPrimitive() {
            return typeId >= BYTE_TYPE && typeId <= DOUBLE_TYPE;
        }

        /**
         * Checks if type is integral.
         * 
         * @return true if integral type (byte, boolean, char, short, int, long)
         */
        public boolean isIntegral() {
            return typeId == BYTE_TYPE || typeId == BOOLEAN_TYPE || typeId == CHAR_TYPE ||
                    typeId == SHORT_TYPE || typeId == INT_TYPE || typeId == LONG_TYPE;
        }

        /**
         * Checks if type is floating point.
         * 
         * @return true if float or double
         */
        public boolean isFloatingPoint() {
            return typeId == FLOAT_TYPE || typeId == DOUBLE_TYPE;
        }

        /**
         * Checks if type is numeric.
         * 
         * @return true if numeric type (integral or floating point)
         */
        public boolean isNumeric() {
            return isPrimitive() && typeId != BOOLEAN_TYPE && typeId != CHAR_TYPE;
        }

        /**
         * Checks if type is reference type.
         * 
         * @return true if String
         */
        public boolean isReference() {
            return typeId == STRING_TYPE;
        }

        /**
         * Checks if types are compatible for assignment.
         * 
         * @param other other TypeDetector
         * @return true if compatible
         */
        public boolean isCompatibleWith(TypeDetector other) {
            if (other == null) {
                throw new JException.NullValue("Cannot compare with null TypeDetector");
            }
            // Same type is always compatible
            if (this.typeId == other.typeId) {
                return true;
            }
            // Null can be assigned to any reference type
            if (other.typeId == NULL_TYPE && this.typeId == STRING_TYPE) {
                return true;
            }
            // Numeric types can be promoted
            if (this.isNumeric() && other.isNumeric()) {
                return true;
            }
            return false;
        }

        /**
         * Gets detection timestamp.
         * 
         * @return LocalDateTime when type was detected
         */
        public LocalDateTime getDetectionTime() {
            return detectionTime;
        }

        /**
         * Gets last value string representation.
         * 
         * @return string representation of last value
         */
        public String getLastValueString() {
            return lastValueString;
        }

        /**
         * Gets detailed type information report.
         * 
         * @return formatted information string
         */
        public String getDetailedInfo() {
            StringBuilder sb = new StringBuilder();
            sb.append(String.format("╔════════════════════════════════════════╗%n"));
            sb.append(String.format("║  Type Information Report                ║%n"));
            sb.append(String.format("╠════════════════════════════════════════╣%n"));
            sb.append(String.format("║ Type Name:        %-20s  ║%n", getTypeName()));
            sb.append(String.format("║ Type ID:          %-20d  ║%n", typeId));
            sb.append(String.format("║ Type Size:        %-20s  ║%n",
                    getTypeSize() == -1 ? "Variable" : getTypeSize() + " bytes"));
            sb.append(String.format("║ Is Primitive:     %-20s  ║%n", isPrimitive()));
            sb.append(String.format("║ Is Integral:      %-20s  ║%n", isIntegral()));
            sb.append(String.format("║ Is Floating Pt:   %-20s  ║%n", isFloatingPoint()));
            sb.append(String.format("║ Is Numeric:       %-20s  ║%n", isNumeric()));
            sb.append(String.format("║ Is Reference:     %-20s  ║%n", isReference()));
            sb.append(String.format("║ Detection Time:   %-20s  ║%n",
                    detectionTime.format(DateTimeFormatter.ofPattern("HH:mm:ss"))));
            sb.append(String.format("║ Last Value:       %-20s  ║%n",
                    lastValueString.length() > 18 ? lastValueString.substring(0, 18) + ".." : lastValueString));
            sb.append(String.format("╚════════════════════════════════════════╝%n"));
            return sb.toString();
        }

        /**
         * Compares two TypeDetectors for equality.
         * 
         * @param other TypeDetector to compare
         * @return true if same type
         */
        public boolean equals(TypeDetector other) {
            return other != null && this.typeId == other.typeId;
        }

        /**
         * Gets string representation.
         * 
         * @return formatted type information
         */
        @Override
        public String toString() {
            return String.format("JType[%s]", getTypeName());
        }
    }

    /**
     * Type utilities and helper methods.
     */
    public static class TypeUtils {
        /**
         * Detects type from Object.
         * 
         * @param obj object to analyze
         * @return TypeDetector with detected type
         */
        public static TypeDetector detectFromObject(Object obj) {
            if (obj == null) {
                return new TypeDetector();
            }
            if (obj instanceof Byte) {
                return new TypeDetector((Byte) obj);
            } else if (obj instanceof Boolean) {
                return new TypeDetector((Boolean) obj);
            } else if (obj instanceof Character) {
                return new TypeDetector((Character) obj);
            } else if (obj instanceof Short) {
                return new TypeDetector((Short) obj);
            } else if (obj instanceof Integer) {
                return new TypeDetector((Integer) obj);
            } else if (obj instanceof Float) {
                return new TypeDetector((Float) obj);
            } else if (obj instanceof Long) {
                return new TypeDetector((Long) obj);
            } else if (obj instanceof Double) {
                return new TypeDetector((Double) obj);
            } else if (obj instanceof String) {
                return new TypeDetector((String) obj);
            }
            return new TypeDetector(); // null
        }

        /**
         * Gets default value for type category.
         * 
         * @param category TypeCategory
         * @return default value as string
         */
        public static String getDefaultValue(TypeCategory category) {
            switch (category) {
                case BYTE:
                    return "0";
                case BOOLEAN:
                    return "false";
                case CHARACTER:
                    return "\\u0000";
                case SHORT:
                    return "0";
                case INTEGER:
                    return "0";
                case FLOATING:
                    return "0.0f";
                case LONG_VAL:
                    return "0L";
                case DOUBLE_VAL:
                    return "0.0";
                case STRING:
                    return "null";
                case NULL:
                    return "null";
                default:
                    return "null";
            }
        }

        /**
         * Converts between compatible types.
         * 
         * @param from source type
         * @param to   target type
         * @return true if conversion is possible
         */
        public static boolean canConvert(TypeCategory from, TypeCategory to) {
            // Primitive to primitive conversion
            if (from.isPrimitive() && to.isPrimitive()) {
                // Numeric to numeric
                if (from != TypeCategory.BOOLEAN && from != TypeCategory.CHARACTER &&
                        to != TypeCategory.BOOLEAN && to != TypeCategory.CHARACTER) {
                    return true;
                }
            }
            // Any type to String
            if (to == TypeCategory.STRING) {
                return true;
            }
            // Same type
            if (from == to) {
                return true;
            }
            return false;
        }
    }
}