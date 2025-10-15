
class Duck extends Bird {

    String makeNoise() {
        return "quack";
    }

    void move(int numSteps) {
        super.move(3 * numSteps);
    }
}
