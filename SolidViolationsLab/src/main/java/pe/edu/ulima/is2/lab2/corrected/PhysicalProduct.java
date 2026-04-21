package pe.edu.ulima.is2.lab2.corrected;

public class PhysicalProduct extends Product implements IShippable {
    private double weight;

    public PhysicalProduct(double weight, String name, double basePrice) {
        super(name, basePrice);
        this.weight = weight;
    }

    @Override
    public double calculatePrice() {
        return basePrice * 1.15;
    }

    @Override
    public double calculateShippingCost() {
        return weight * 2.5;
    }

    @Override
    public boolean requiresPhysicalDelivery() {
        return true;
    }
}
