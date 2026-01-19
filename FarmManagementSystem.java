package week11;


/**
 * Write a description of class farmmanagementsystem here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class FarmManagementSystem {
    public static void main(String[] args) {

        Crop[] crops = {
            new Rice(1.5),
            new Wheat(2.5),
            new Maize(1.4)
        };

        for (Crop crop : crops) {
            crop.displayCropInfo();
            System.out.println("Estimated Yield: " + crop.calculateYield() + " tons");
            System.out.println("Water Requirement: " + crop.calculateWaterRequirement() + " liters");

            Transportable t = (Transportable) crop;
            System.out.println("Transport Cost: Rs " + t.calculateTransportCost());
            System.out.println("Transport Method: " + t.getTransportMethod());
            System.out.println();
        }
    }
}