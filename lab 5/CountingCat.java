public class CountingCat implements Meowable {
    private final Meowable original;
    private int meowCount;

    public CountingCat(Meowable original) {
        if (original == null) {
            throw new IllegalArgumentException("Объект не может быть null");
        }
        this.original = original;
        this.meowCount = 0;
    }

    @Override
    public void meow() {
        original.meow();
        meowCount++;
    }

    public int getMeowCount() {
        return meowCount;
    }

    @Override
    public String toString() {
        return "CountingDecorator(" + original + ", мяуканий=" + meowCount + ")";
    }
}
