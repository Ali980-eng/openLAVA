package lava.std.udt;

public class tuples {
    
    public static class pair<T1, T2> {

        private T1 first;
        private T2 second;

        public pair() {
            first = null;
            second = null;
        }

        public pair(T1 element) {
            first = element;
        }

        public pair(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public pair(pair<T1, T2> other) {
            first = other.first;
            second = other.second;
        }

        public <T3> pair(triple<T1, T2, T3> other) {
            first = other.get_first();
            second = other.get_second();
        }

        public void set(T1 element) {
            first = element;
        }

        public void set(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public void set(pair<T1, T2> other) {
            first = other.first;
            second = other.second;
        }

        public <T3> void set(triple<T1, T2, T3> other) {
            first = other.get_first();
            second = other.get_second();
        }

        public pair<T1, T2> get() {
            return this;
        }

        public T1 get_first() {
            return first;
        }

        public T2 get_second() {
            return second;
        }

        public <T> boolean present(T element) {
            if (element == first || element == second) {
                return true;
            }
            return false;
        }

        public void reset() {
            this.set(new pair<T1, T2>());
        }

        @Override
        public String toString() {
            return "pair: { " + first.toString()
                    + ", " + second.toString() + " }";
        }
    }

    public static class pair_t<T> {
        private T first;
        private T second;

        public pair_t() {
            first = null;
            second = null;
        }

        public pair_t(T element) {
            first = element;
            second = element;
        }

        public pair_t(T first, T second) {
            this.first = first;
            this.second = second;
        }

        public pair_t(pair_t<T> other) {
            first = other.first;
            second = other.second;
        }

        public pair_t(triple_t<T> other) {
            first = other.get(1);
            second = other.get(2);
        }

        public void set(T element) {
            first = element;
            second = element;
        }

        public void set(T first, T second) {
            this.first = first;
            this.second = second;
        }

        public void set(pair_t<T> other) {
            first = other.first;
            second = other.second;
        }

        public void set(triple_t<T> other) {
            first = other.get(1);
            second = other.get(2);
        }

        public pair_t<T> get() {
            return this;
        }

        public T get(boolean first_element) {
            if (first_element) {
                return first;
            }
            return second;
        }

        public T get_t(T element) {
            if (element == first) {
                return second;
            } else if (element == second) {
                return first;
            } else {
                System.err.println("Warning: wronge input value.");
                return first;
            }
        }

        public boolean present(T element) {
            if (element == first || element == second) {
                return true;
            }
            return false;
        }

        public void reset() {
            this.set(new pair_t<T>());
        }

        @Override
        public String toString() {
            return "pair_t: { " + first.toString()
                    + ", " + second.toString() + " }";
        }
    }

    public static class triple<T1, T2, T3> {
        private T1 first;
        private T2 second;
        private T3 third;

        public triple() {
            first = null;
            second = null;
            third = null;
        }

        public triple(T1 first) {
            this.first = first;
        }

        public triple(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public triple(T1 first, T2 second, T3 third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public triple(pair<T1, T2> other) {
            first = other.get_first();
            second = other.get_second();
        }

        public triple(triple<T1, T2, T3> other) {
            first = other.first;
            second = other.second;
            third = other.third;
        }

        public void set(T1 first) {
            this.first = first;
        }

        public void set(T1 first, T2 second) {
            this.first = first;
            this.second = second;
        }

        public void set(T1 first, T2 second, T3 third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public void set(pair<T1, T2> other) {
            first = other.get_first();
            second = other.get_second();
        }

        public void set(triple<T1, T2, T3> other) {
            first = other.first;
            second = other.second;
            third = other.third;
        }

        public triple<T1, T2, T3> get() {
            return this;
        }

        public T1 get_first() {
            return first;
        }

        public T2 get_second() {
            return second;
        }

        public T3 get_third() {
            return third;
        }

        public <T> boolean present(T element) {
            if (element == first || element == second || element == third) {
                return true;
            }
            return false;
        }

        public void reset() {
            this.set(new triple<T1, T2, T3>());
        }

        @Override
        public String toString() {
            return "triple: { " + first.toString()
                    + ", " + second.toString() + ", "
                    + third.toString() + " }";
        }
    }

    public static class triple_t<T> {
        private T first;
        private T second;
        private T third;

        public triple_t() {
            first = null;
            second = null;
            third = null;
        }

        public triple_t(T first) {
            this.first = first;
        }

        public triple_t(T first, T second) {
            this.first = first;
            this.second = second;
        }

        public triple_t(T first, T second, T third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public triple_t(pair_t<T> other) {
            first = other.get(true);
            second = other.get(false);
        }

        public triple_t(triple_t<T> other) {
            first = other.first;
            second = other.second;
            third = other.third;
        }

        public void set(T first) {
            this.first = first;
        }

        public void set(T first, T second) {
            this.first = first;
            this.second = second;
        }

        public void set(T first, T second, T third) {
            this.first = first;
            this.second = second;
            this.third = third;
        }

        public void set(pair_t<T> other) {
            first = other.get(true);
            second = other.get(false);
        }

        public void set(triple_t<T> other) {
            first = other.first;
            second = other.second;
            third = other.third;
        }

        public triple_t<T> get() {
            return this;
        }

        public T get(int index) {
            if (index == 1) {
                return first;
            } else if (index == 2) {
                return second;
            } else if (index == 3) {
                return third;
            } else if (index < 1) {
                System.err.println("ًWarning Out Of Range");
                return first;
            } else {
                System.err.println("ًWarning Out Of Range");
                return third;
            }
        }

        public boolean present(T element) {
            if (element == first || element == second || element == third) {
                return true;
            }
            return false;
        }

        public void reset() {
            this.set(new triple_t<T>());
        }

        @Override
        public String toString() {
            return "triple_t: { " + first.toString()
                    + ", " + second.toString() + ", "
                    + third.toString() + " }";
        }
    }
}