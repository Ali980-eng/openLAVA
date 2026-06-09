package lava.std.udt;

import java.util.Vector;

public class vectors {

    public static class vector<T> {
        private int fixsize = -1;
        private Vector<T> value;

        public vector() {
            value = new Vector<>();
        }

        public vector(int fixsize) {
            this.fixsize = fixsize;
        }

        public vector(vector<T> other) {
            fixsize = other.fixsize;
            value = other.value;
        }

        public vector(Vector<T> other) {
            fixsize = -1;
            value = other;
        }

        public void fix(int fixsize) {
            this.fixsize = fixsize;
        }

        public void unfix() {
            fixsize = -1;
        }

        public void set(vector<T> other) {
            fixsize = other.fixsize;
            value = other.value;
        }

        public void set(Vector<T> other) {
            fixsize = -1;
            value = other;
        }

        public Vector<T> get() {
            return value;
        }

        public vector<T> get_object() {
            return this;
        }

        public void empty() {
            value.clear();
        }

        public void reset() {
            fixsize = -1;
            value = new Vector<>();
        }

        public void add(T element) {
            if (fixsize == value.size()) {
                // new JWarning.OutOfRange("The element added exceeds the fixed size range.");
                unfix();
            }
            value.add(value.size() - 1, element);
        }

        public void add(int index, T element) {
            if (index >= value.size()) {
                // new JWarning.WrongIndexing("The index value exceeds the size of the
                // vector.");
                index = value.size() - 1;
            }
            if (fixsize == value.size()) {
                // new JWarning.OutOfRange("The element added exceeds the fixed size range.");
                unfix();
            }
            value.add(index, element);
        }

        public T remove() {
            return value.removeLast();
        }

        public T remove(int index) {
            if (fixsize != -1 && index >= fixsize) {
                // throw new JException.InvalidInput("The index value exceeds the size of the
                // vector.");
            }
            if (index >= value.size()) {
                // throw new JException.InvalidInput("The index value exceeds the size of the
                // vector.");
            }
            return value.remove(index);
        }

        public T at() {
            return value.elementAt(value.size() - 1);
        }

        public T at(int index) {
            if (fixsize != -1 && index >= fixsize) {
                // throw new JException.InvalidInput("The index value exceeds the size of the
                // vector.");
            }
            if (index >= value.size()) {
                // throw new JException.InvalidInput("The index value exceeds the size of the
                // vector.");
            }
            return value.elementAt(index);
        }

        public int size() {
            if (fixsize != -1) {
                return fixsize;
            }
            return value.size();
        }

        public boolean is_fixed() {
            return fixsize != -1;
        }

        public int capacity() {
            return value.capacity();
        }

        public boolean is_empty() {
            return value.isEmpty();
        }

        public boolean is_full() {
            if (fixsize != -1) {
                return value.size() == fixsize;
            }
            return false;
        }

        public boolean exist(T element) {
            for (int i = 0; i < value.size(); i++) {
                if (value.elementAt(i).equals(element)) {
                    return true;
                }
            }
            return false;
        }

        public int where(T element) {
            for (int i = 0; i < value.size(); i++) {
                if (value.elementAt(i).equals(element)) {
                    return i;
                }
            }
            // new JWarning.UndefinedBehavior("The element is not found in the vector.");
            return -1;
        }

        public boolean compare(vector<T> other) {
            if (this.size() != other.size()) {
                return false;
            }
            for (int i = 0; i < this.size(); i++) {
                if (!this.at(i).equals(other.at(i))) {
                    return false;
                }
            }
            return true;
        }

        public boolean compare(Vector<T> other) {
            if (this.size() != other.size()) {
                return false;
            }
            for (int i = 0; i < this.size(); i++) {
                if (!this.at(i).equals(other.elementAt(i))) {
                    return false;
                }
            }
            return true;
        }

        public boolean compare(T element, int index) {
            if (this.size() <= index) {
                return false;
            }
            return this.at(index).equals(element);
        }

        public void swap(Vector<T> value) {
            Vector<T> temp = new Vector<T>(value);
            value = this.value;
            this.value = temp;
        }

        public void swap(vector<T> other) {
            swap(other.value);
        }
    }

    public static class vector_2d<T> {
        int n = -1, m = -1;
        private Vector<Vector<T>> matrix;

        public vector_2d() {
            matrix = new Vector<Vector<T>>();
        }

        public vector_2d(int size) {
            n = size;
            m = size;
        }

        public vector_2d(int n, int m) {
            this.n = n;
            this.m = m;
        }

        public vector_2d(Vector<Vector<T>> matrix) {
            this.matrix = matrix;
        }

        public vector_2d(vector_2d<T> other) {
            matrix = other.matrix;
        }

        public void set(int size) {
            this.n = size;
            this.m = size;
        }

        public void set(int n, int m) {
            this.n = n;
            this.m = m;
        }

        public void set(int i1, int i2, T element) {
            if (is_fixed()) {
                if (i2 >= n) {
                    System.err.println("Warning: out of range indexing.");
                    i2 = n - 1;
                } else if (i1 >= m) {
                    System.err.println("Warning: out of range indexing.");
                    i1 = m - 1;
                } else if (i2 < 0) {
                    System.err.println("Warning: out of range indexing.");
                    i2 = 0;
                } else if (i1 < 0) {
                    System.err.println("Warning: out of range indexing.");
                    i2 = 0;
                } else {
                    if (m == matrix.elementAt(i2).size()) {
                        System.err.println("Warning: the subelement is full on set.");
                        return;
                    }
                }
            }
            Vector<T> temp = matrix.elementAt(i1);
            temp.add(i2, element);
            matrix.add(i1, temp);
        }

        public void set(int index, Vector<T> element) {
            if (is_fixed()) {
                if (index >= n) {
                    System.err.println("Warning: out of range indexing.");
                    index = n - 1;
                } else if (index < 0) {
                    System.err.println("Warning: out of range indexing.");
                    index = 0;
                } else {
                    if (matrix.size() == n) {
                        System.err.println("Warning: the subelement is full on set.");
                        return;
                    }
                }
            }
            matrix.set(index, element);
        }

        public void set(Vector<Vector<T>> matrix) {
            if (is_fixed()) {
                if (matrix.size() > n) {
                    throw new IllegalStateException(
                            "The fixed size of the" +
                                    " objects is incompatible.");
                }
                for (int i = 0; i < matrix.size(); i++) {
                    if (matrix.elementAt(i).size() > m) {
                        throw new IllegalStateException(
                                "The fixed size of the" +
                                        " objects is incompatible.");
                    }
                }
            }
            this.matrix = matrix;
        }

        public void set(vector_2d<T> other) {
            if (is_fixed()) {
                if (other.size() > n) {
                    throw new IllegalStateException(
                            "The fixed size of the" +
                                    " objects is incompatible.");
                }
                for (int i = 0; i < other.size(); i++) {
                    if (other.size(i) > m) {
                        throw new IllegalStateException(
                                "The fixed size of the" +
                                        " objects is incompatible.");
                    }
                }
            }
            matrix = other.matrix;
        }

        public Vector<Vector<T>> get() {
            return matrix;
        }

        public Vector<T> get(int index) {
            if (is_fixed()) {
                if (index >= n) {
                    System.err.println("Warning: out of range indexing.");
                    index = n - 1;
                } else if (index < 0) {
                    System.err.println("Warning: out of range indexing.");
                    index = 0;
                }
            } else {
                if (index >= matrix.size()) {
                    System.err.println("Warning: out of range indexing.");
                    index = matrix.size() - 1;
                } else if (index < 0) {
                    System.err.println("Warning: out of range indexing.");
                    index = 0;
                }
            }
            return matrix.elementAt(index);
        }

        public T get(int i1, int i2) {
            if (is_fixed()) {
                if (i1 >= n) {
                    System.err.println("Warning: out of range indexing.");
                    i1 = n - 1;
                }
            }
            return matrix.elementAt(i1).elementAt(i2);
        }

        public void clear() {
            matrix.clear();
        }

        public void add(Vector<T> element) {
            if (is_fixed()) {
                if (matrix.size() == n) {
                    System.err.println("Warning: the subelement is full on add.");
                    unfix();
                }
            }
            matrix.add(element);
        }

        public void add(int index, Vector<T> element) {
            if (is_fixed()) {
                if (matrix.size() == n) {
                    System.err.println("Warning: the subelement is full on add.");
                    unfix();
                }
            }
            if (index >= matrix.size()) {
                System.err.println("Warning: out of range indexing.");
                index = matrix.size() - 1;
            } else if (index < 0) {
                System.err.println("Warning: out of range indexing.");
                index = 0;
            }
            matrix.add(index, element);
        }

        public Vector<T> at() {
            return matrix.remove(matrix.size() - 1);
        }

        public Vector<T> at(int index) {
            if (index >= matrix.size()) {
                System.err.println("Warning: out of range indexing.");
                index = matrix.size() - 1;
            } else if (index < 0) {
                System.err.println("Warning: out of range indexing.");
                index = 0;
            }
            return matrix.remove(index);
        }

        public Vector<T> remove(int index) {
            if (index >= matrix.size()) {
                System.err.println("Warning: out of range indexing.");
                index = matrix.size() - 1;
            } else if (index < 0) {
                System.err.println("Warning: out of range indexing.");
                index = 0;
            }
            return matrix.remove(index);
        }

        public void empty() {
            matrix.clear();
        }

        public boolean is_empty() {
            return matrix.isEmpty();
        }

        public int size() {
            if (n != -1) {
                return n;
            }
            return matrix.size();
        }

        public int size(int i) {
            if (m != -1) {
                return m;
            }
            return matrix.elementAt(i).size();
        }

        public int capacity() {
            return matrix.capacity();
        }

        public boolean is_fixed() {
            return n != -1 && m != -1;
        }

        public boolean is_full() {
            if (is_fixed()) {
                return matrix.size() == n;
            }
            return false;
        }

        public void unfix() {
            n = -1;
            m = -1;
        }

        public void reset() {
            n = -1;
            m = -1;
            matrix = new Vector<Vector<T>>();
        }

        public boolean exist(Vector<T> element) {
            for (int i = 0; i < matrix.size(); i++) {
                if (matrix.elementAt(i).equals(element)) {
                    return true;
                }
            }
            return false;
        }

        public boolean exist(T element) {
            for (int i = 0; i < matrix.size(); i++) {
                Vector<T> row = matrix.elementAt(i);
                for (int j = 0; j < row.size(); j++) {
                    if (row.elementAt(j).equals(element)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public int where(Vector<T> element) {
            for (int i = 0; i < matrix.size(); i++) {
                if (matrix.elementAt(i).equals(element)) {
                    return i;
                }
            }
            // new JWarning.UndefinedBehavior("The element is not found in the vector_2d.");
            return -1;
        }

        public boolean compare(vector_2d<T> other) {
            if (this.size() != other.size()) {
                return false;
            }
            for (int i = 0; i < this.size(); i++) {
                Vector<T> row1 = this.get(i);
                Vector<T> row2 = other.get(i);
                if (row1.size() != row2.size()) {
                    return false;
                }
                for (int j = 0; j < row1.size(); j++) {
                    if (!row1.elementAt(j).equals(row2.elementAt(j))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean compare(Vector<Vector<T>> other) {
            if (this.size() != other.size()) {
                return false;
            }
            for (int i = 0; i < this.size(); i++) {
                Vector<T> row1 = this.get(i);
                Vector<T> row2 = other.elementAt(i);
                if (row1.size() != row2.size()) {
                    return false;
                }
                for (int j = 0; j < row1.size(); j++) {
                    if (!row1.elementAt(j).equals(row2.elementAt(j))) {
                        return false;
                    }
                }
            }
            return true;
        }

        public boolean compare(Vector<T> element, int index) {
            if (this.size() <= index) {
                return false;
            }
            Vector<T> row = this.get(index);
            if (row.size() != element.size()) {
                return false;
            }
            for (int i = 0; i < row.size(); i++) {
                if (!row.elementAt(i).equals(element.elementAt(i))) {
                    return false;
                }
            }
            return true;
        }

        public boolean compare(T element, int i1, int i2) {
            if (this.size() <= i1) {
                return false;
            }
            Vector<T> row = this.get(i1);
            if (row.size() <= i2) {
                return false;
            }
            return row.elementAt(i2).equals(element);
        }
    }

    public static class vector_3d<T> {
        private int n, m, w;
        private Vector<Vector<Vector<T>>> matrix;

        public vector_3d() {
            n = -1;
            m = -1;
            w = -1;
            matrix = new Vector<Vector<Vector<T>>>();
        }

        public vector_3d(short size) {
            this.n = size;
            this.m = size;
            this.w = size;
        }

        public vector_3d(int n) {
            this.n = n;
        }

        public vector_3d(int n, int m) {
            this.n = n;
            this.m = m;
        }

        public vector_3d(int n, int m, int w) {
            this.n = n;
            this.m = m;
            this.w = w;
        }

        public vector_3d(Vector<Vector<Vector<T>>> matrix) {
            n = -1;
            m = -1;
            w = -1;
            this.matrix = matrix;
        }

        public vector_3d(vector_3d<T> other) {
            this.m = other.m;
            this.n = other.n;
            this.w = other.w;
            this.matrix = other.matrix;
        }

        public void reset() {
            n = -1;
            m = -1;
            w = -1;
            this.matrix = new Vector<Vector<Vector<T>>>();
        }

        public boolean is_fixed() {
            return n != -1 && m != -1 && w != -1;
        }

        public void fix(short size) {
            n = size;
            m = size;
            w = size;
        }

        public void fix(int n) {
            this.n = n;
        }

        public void fix(int n, int m) {
            this.n = n;
            this.m = m;
        }

        public void fix(int n, int m, int w) {
            this.n = n;
            this.m = m;
            this.w = w;
        }

        public void unfix() {
            n = -1;
            m = -1;
            w = -1;
        }

        public void set(Vector<Vector<Vector<T>>> matrix) {
        }

        public void set(vector_3d<T> other) {
            this.n = other.n;
            this.m = other.m;
            this.w = other.w;
            this.matrix = other.matrix;
        }
    }
}