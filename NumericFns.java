class NumericFns<T extends Number> {

    T num;

    public NumericFns(T num) {
        this.num = num;
    }

    // reciprocal
    double reciprocal() {
        return 1 / num.doubleValue();
    }

    // fractional part
    double fractionalPart() {
        double value = num.doubleValue();
        return value - Math.floor(value);
    }

    // absolute equality check (Double vs Float etc.)
    static boolean absEqual(Number a, Number b) {
        return Math.abs(a.doubleValue()) == Math.abs(b.doubleValue());
    }
}
