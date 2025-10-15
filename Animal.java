

abstract public class Animal {
    
    int distTraveled = 0;

    abstract String makeNoise();

    void move(int numSteps) {
        this.distTraveled += numSteps;
    }

    int totalDistTraveled() {
        return this.distTraveled;
    }
}
