package problema6;

public class RandomNumbersStub implements RandomNumbers {
    private double burn = 0.99;
    private double growth = 0.99;

    public void setBurn(double burn) {
        this.burn = burn;
    }

    public void setGrowth(double growth) {
        this.growth = growth;
    }

    @Override
    public double nextBurn() {
        return burn;
    }

    @Override
    public double nextGrowth() {
        return growth;
    }
}
