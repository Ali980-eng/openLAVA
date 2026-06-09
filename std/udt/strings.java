package lava.std.udt;

import java.lang.StringBuilder;
import java.util.Vector;

import JLite.JException;

import java.util.Map;
import java.util.HashMap;

public class strings {

    /**
     * Generates a string consisting of 'n' newline characters.
     *
     * @param n the number of newline characters to generate
     * @return a string with 'n' newline characters
     */
    public static String newlines(int n) {
        if (n == 0) {
            return new String();
        }
        if (n < 0) {
            n = Math.abs(n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Generates a string consisting of 'n' tab characters.
     * 
     * @param n the number of tab characters to generate
     * @return a string with 'n' tab characters
     */
    public static String tabs(int n) {
        if (n == 0) {
            return new String();
        }
        if (n < 0) {
            n = Math.abs(n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append("\t");
        }
        return sb.toString();
    }

    /**
     * Generates a string consisting of 'n' space characters.
     * 
     * @param n the number of space characters to generate
     * @return a string with 'n' space characters
     */
    public static String spaces(int n) {
        if (n == 0) {
            return new String();
        }
        if (n < 0) {
            n = Math.abs(n);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(" ");
        }
        return sb.toString();
    }

    /**
     * Generates a separator string of specified length using the given character.
     * 
     * @param length the length of the separator string to generate
     * @param ch     the character to use for the separator
     * @return a string of 'length' characters of type 'ch'
     */
    public static String seperator(int length, char ch) {
        if (ch == '~' || ch == '-' || ch == '#' || ch == '*' || ch == '=') {
            StringBuilder s = new StringBuilder();
            for (int i = length; i >= 0; i--) {
                s.append(ch);
            }
            return s.toString();
        } else {
            throw new JException.InvalidInput("The seperator is invalid.");
        }
    }

    /**
     * Converts a character to its string representation.
     * 
     * @param c the character to convert
     * @return a string representation of the character
     */
    public static String toString(char c) {
        StringBuilder result = new StringBuilder();
        result.append(c);
        return result.toString();
    }

    /**
     * Checks if a character is a letter (A-Z or a-z).
     * 
     * @param c the character to check
     * @return true if the character is a letter, false otherwise
     */
    public static boolean is_letter(char c) {
        if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks if a character is an uppercase letter (A-Z).
     * 
     * @param c the character to check
     * @return true if the character is an uppercase letter, false otherwise
     */
    public static boolean is_upper(char c) {
        if (c >= 'A' && c <= 'Z') {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Checks if a character is a lowercase letter (a-z).
     * 
     * @param c the character to check
     * @return true if the character is a lowercase letter, false otherwise
     */
    public static boolean is_lower(char c) {
        if (c >= 'a' && c <= 'z') {
            return true;
        } else {
            return false;
        }
    }

    /**
     * Converts the character at the specified index of the original string to
     * uppercase.
     * 
     * @param Original the original string
     * @param index    the index of the character to convert
     * @return a new string with the character at index converted to uppercase
     */
    public static String upper_cast(String Original, int index) {
        if (index >= Original.length()) {
            return new String();
        }
        StringBuilder result = new StringBuilder(Original);
        char temp = result.charAt(index);
        if (is_letter(temp) && is_lower(temp)) {
            temp += ' ';
            result.replace(index, index, toString(temp));
        } else {
            result.replace(index, index, toString(temp));
        }
        return result.toString();
    }

    /**
     * Converts the character at the specified index of the original string to
     * lowercase.
     * 
     * @param Original the original string
     * @param index    the index of the character to convert
     * @return a new string with the character at index converted to lowercase
     */
    public static String lower_cast(String Original, int index) {
        if (index >= Original.length()) {
            return new String();
        }
        StringBuilder result = new StringBuilder(Original);
        char temp = result.charAt(index);
        if (is_letter(temp) && is_upper(temp)) {
            temp -= ' ';
            result.replace(index, index, toString(temp));
        } else {
            result.replace(index, index, toString(temp));
        }
        return result.toString();
    }

    /**
     * Converts the first character of the original string to uppercase and the rest
     * to lowercase.
     * 
     * @param Original the original string
     * @return a new string with the first character uppercase and the rest
     *         lowercase
     */
    public static String upper_cast(String Original) {
        StringBuilder result = new StringBuilder();
        for (char cloop : Original.toCharArray()) {
            if (is_letter(cloop) && is_lower(cloop)) {
                result.append(cloop + ' ');
            } else {
                result.append(cloop);
            }
        }
        return result.toString();
    }

    /**
     * Converts all characters of the original string to lowercase.
     * 
     * @param Original the original string
     * @return a new string with all characters converted to lowercase
     */
    public static String lower_cast(String Original) {
        StringBuilder result = new StringBuilder();
        for (char cloop : Original.toCharArray()) {
            if (is_letter(cloop) && is_upper(cloop)) {
                result.append(cloop - ' ');
            } else {
                result.append(cloop);
            }
        }
        return result.toString();
    }

    /**
     * Converts the original string to capitalized form:
     * the first letter is uppercase and the rest are lowercase.
     * 
     * @param Original the original string
     * @return a new string in capitalized form
     */
    public static String capitalized_cast(String Original) {
        if (Original.isEmpty()) {
            return new String();
        }
        boolean start = true;
        StringBuilder result = new StringBuilder();
        for (char cloop : Original.toCharArray()) {
            if (start && is_letter(cloop) && is_lower(cloop)) {
                result.append(cloop + ' ');
                start = false;
            } else {
                start = false;
            }
            if (is_letter(cloop) && is_upper(cloop)) {
                result.append(cloop - ' ');
            } else {
                result.append(cloop);
            }
        }
        return result.toString();
    }

    public static class string {
        private int fixedLength = -1;
        private String str;

        /**
         * Default constructor
         */
        public string() {
            this.str = "";
        }

        /**
         * Constructor with character array
         * 
         * @param chars the character array to initialize the string
         */
        public string(char[] chars) {
            this.str = new String(chars);
        }

        /**
         * Constructor with fixed length
         * 
         * @param length the fixed length of the string
         */
        public string(int length) {
            this.fixedLength = length;
            this.str = "";
        }

        /**
         * Constructor with string
         * 
         * @param s the string to initialize the object
         */
        public string(String s) {
            if (fixedLength != -1 && s.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = s;
        }

        public string(string other) {
            if (fixedLength != -1 && other.str.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = other.str;
        }

        public void set(String s) {
            if (fixedLength != -1 && s.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = s;
        }

        public void set(string other) {
            if (fixedLength != -1 && other.str.length() != fixedLength) {
                throw new IllegalArgumentException("String length must be " + fixedLength);
            }
            this.str = other.str;
        }

        public void fix(int length) {
            this.fixedLength = length;
        }

        public void unfix() {
            this.fixedLength = -1;
        }

        public String get() {
            return this.str;
        }

        public int length() {
            if (this.str == null) {
                return 0;
            }
            if (fixedLength != -1) {
                return fixedLength;
            }
            return this.str.length();
        }

        public char charAt(int index) {
            if (index < 0 || index >= this.str.length()) {
                throw new IndexOutOfBoundsException("Index: " + index + ", Length: " + this.str.length());
            }
            return this.str.charAt(index);
        }

        public boolean equals(string other) {
            return this.str.equals(other.str);
        }

        public boolean equals(String s) {
            return this.str.equals(s);
        }

        public String toString() {
            return this.str;
        }

        public boolean isFixed() {
            return this.fixedLength != -1;
        }

        public void empty() {
            this.str = "";
        }

        public boolean is_empty() {
            return this.str == null;
        }

        public boolean exist(char c) {
            return this.str.indexOf(c) != -1;
        }

        public int indexOf(char c) {
            return this.str.indexOf(c);
        }

        public int indexOf(string substr) {
            return this.str.indexOf(substr.str);
        }

        public int indexOf(String substr) {
            return this.str.indexOf(substr);
        }

        public string substring(int beginIndex, int endIndex) {
            return new string(this.str.substring(beginIndex, endIndex));
        }

        public void add(char c) {
            this.str += c;
        }

        public void add(String s) {
            this.str += s;
        }

        public void add(string other) {
            this.str += other.str;
        }

        public void insert(int index, char c) {
            this.str = this.str.substring(0, index) + c + this.str.substring(index);
        }

        public void remove(int beginIndex, int endIndex) {
            this.str = this.str.substring(0, beginIndex) + this.str.substring(endIndex);
        }

        public void remove(char c) {
            this.str = this.str.replace(String.valueOf(c), "");
        }

        public void remove(int index) {
            this.str = this.str.substring(0, index) + this.str.substring(index + 1);
        }

        public void remove(String substr) {
            this.str = this.str.replace(substr, "");
        }

        public void remove(string substr) {
            this.str = this.str.replace(substr.str, "");
        }
    };

    public static class paragraph {
        private int FLS = -1, FLV = -1;
        private Vector<String> lines;

        public paragraph() {
            this.lines = new Vector<String>();
            FLS = -1;
            FLV = -1;
        }

        public paragraph(int fixedSize) {
            this.lines = new Vector<String>();
            FLS = fixedSize;
            FLV = fixedSize;
        }

        public paragraph(int fixedLineSize, int fixedLineVector) {
            this.lines = new Vector<String>();
            FLS = fixedLineSize;
            FLV = fixedLineVector;
        }

        public paragraph(Vector<String> lines) {
            this.lines = new Vector<String>(lines);
            FLS = -1;
            FLV = -1;
        }

        public paragraph(paragraph other) {
            this.lines = new Vector<String>(other.lines);
            FLS = other.FLS;
            FLV = other.FLV;
        }

        void fix(int size) {
            FLS = size;
            FLV = size;
        }

        void fix(int lineSize, int lineVector) {
            FLS = lineSize;
            FLV = lineVector;
        }

        void fixLineSize(int size) {
            FLS = size;
        }

        void fixLineVector(int size) {
            FLV = size;
        }

        void unfix() {
            FLS = -1;
            FLV = -1;
        }

        Vector<String> get() {
            return lines;
        }

        String get(int index) {
            return lines.get(index);
        }

        void set(Vector<String> lines) {
            if (FLV != -1 && lines.size() != FLV) {
                throw new IllegalArgumentException("Line vector size must be " + FLV);
            }
            for (String line : lines) {
                if (FLS != -1 && line.length() != FLS) {
                    throw new IllegalArgumentException("Line length must be " + FLS);
                }
            }
            this.lines = new Vector<String>(lines);
        }

        void set(int index, String line) {
            if (FLS != -1 && line.length() != FLS) {
                throw new IllegalArgumentException("Line length must be " + FLS);
            }
            lines.set(index, line);
        }

        int size() {
            return lines.size();
        }

        int size(int index) {
            return lines.get(index).length();
        }

        int length(int index) {
            return size(index);
        }

        public void add(String line) {
            if (FLS != -1 && line.length() != FLS) {
                throw new IllegalArgumentException("Line length must be " + FLS);
            }
            if (FLV != -1 && lines.size() >= FLV) {
                throw new IllegalArgumentException("Line vector size must be " + FLV);
            }
            lines.add(line);
        }

        public void remove(int index) {
            lines.remove(index);
        }

        public void empty() {
            lines.clear();
        }

        public boolean is_empty() {
            return lines.isEmpty();
        }

        public boolean is_empty(int index) {
            return lines.get(index).isEmpty();
        }

        public boolean isFixed() {
            return FLS != -1 && FLV != -1;
        }

        public Map<Character, Double> FrequencyAnalysis() {
            Map<Character, Double> freqMap = new HashMap<Character, Double>();
            int totalChars = 0;
            for (String line : lines) {
                for (char c : line.toCharArray()) {
                    if (freqMap.containsKey(c)) {
                        freqMap.put(c, freqMap.get(c) + 1);
                    } else {
                        freqMap.put(c, 1.0);
                    }
                    totalChars++;
                }
            }
            for (Character key : freqMap.keySet()) {
                freqMap.put(key, freqMap.get(key) / totalChars);
            }
            return freqMap;
        }
    }
}