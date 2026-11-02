package uk.ac.westminster.products_api;

public class PhysicalProduct extends Product implements Discountable{
    private double weightKg;
    private String dimensions;
    private double discountedPrice;


    public PhysicalProduct() {
    }
    public PhysicalProduct(Long id, String name, double price,
                           double weightKg, String dimensions) {
        super(id, name, price); // must be the first statement
        this.weightKg = weightKg;
        this.dimensions = dimensions;
        this.discountedPrice=getPrice();
    }
    public double getWeightKg() { return weightKg; }

    public String getDimensions() { return dimensions; }

    public void setWeightKg(double weightKg) {
        this.weightKg = weightKg;
    }
    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }
    @Override
    public String getSummary() {
        return "Name: " + getName() + " | Weight: " + weightKg;

    }

    @Override
    public void applyDiscount(double rate) {
        double cappedRate = Math.min(rate,0.2);
        discountedPrice=getPrice() * (1-cappedRate);

    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}