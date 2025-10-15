
class Bird extends Animal implements FlyingThing, EdibleObject {

    public int getMaxAlt() {
        return 0;
    }
    public int getCalories() {
        return 400;
    }
    public void takeoff() {}
    public void land() {}
    String makeNoise() {
        return "caw";
    }

    void move(int numSteps) {
        super.move(2 * numSteps);
    }
}
    

