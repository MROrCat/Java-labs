public class CachedFraction implements Fractionable {
    private final Fractionable original;
    private Double cachedValue;

    public CachedFraction(Fractionable original) {
        if (original == null) {
            throw new IllegalArgumentException("Исходная дробь не может быть null");
        }
        this.original = original;
    }

    @Override
    public double doubleValue() {
        if (cachedValue == null) {
            System.out.println("[Вычисление значения дроби...]");
            cachedValue = original.doubleValue();
        }
        return cachedValue;
    }

    @Override
    public void setNumerator(int numerator) {
        original.setNumerator(numerator);
        cachedValue = null; // сброс кэша
    }

    @Override
    public void setDenominator(int denominator) {
        original.setDenominator(denominator);
        cachedValue = null; // сброс кэша
    }

    @Override
    public String toString() {
        return "CachedFraction{" + original + ", cache=" + cachedValue + "}";
    }
}
