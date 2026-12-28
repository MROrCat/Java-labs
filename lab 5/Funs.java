public class Funs {
    public static void meowsCare(Meowable... meowables) {
        if (meowables == null) return;
        for (Meowable m : meowables) {
            if (m != null) {
                m.meow();
            }
        }
    }
}
