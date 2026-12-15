package problema6;

import java.util.Random;

public class JavaRandomNumbers implements RandomNumbers {
    private final Random random = new Random();

    @Override
    public double nextBurn() {
        return random.nextDouble();
    }

    @Override
    public double nextGrowth() {
        return random.nextDouble();
    }
}
