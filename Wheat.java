package week11;


/**
 * Write a description of class wheat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Wheat extends Crop implements Transportable {

    public Wheat(double landArea) {
        super("Wheat", "Winter", landArea);
    }

    @Override
    public double calculateYield() {
        return landArea * 3.5;
    }

    @Override
    public double calculateWaterRequirement() {
        return landArea * 700;
    }

    @Override
    public double calculateTransportCost() {
        return landArea * 9000;
    }

    @Override
    public String getTransportMethod() {
        return "Mini Truck";
    }
}
