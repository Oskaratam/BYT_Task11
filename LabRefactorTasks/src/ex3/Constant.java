package ex3;

public class Constant implements Evaluatable {
    private final int value;

    public Constant(int value) {
        this.value = value;
    }

    @Override
    public int evaluate() {
        return value;
    }
}
