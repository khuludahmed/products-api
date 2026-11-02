package uk.ac.westminster.products_api;

public class DigitalProduct extends Product implements Discountable {
    private String downloadUrl;
    private double downloadSizeMB;
    private double discountedPrice;


    public DigitalProduct() {
    }

    public DigitalProduct(Long id, String name, double price,
                          String downloadUrl, double downloadSizeMB) {
        super(id, name, price); // must be the first statement
        this.downloadUrl = downloadUrl;
        this.downloadSizeMB = downloadSizeMB;
        this.discountedPrice=getPrice();
    }

    public String getDownloadUrl() {
        return downloadUrl;
    }

    public double getDownloadSizeMB() {
        return downloadSizeMB;
    }

    public void setDownloadUrl(String downloadUrl) {
        this.downloadUrl = downloadUrl;
    }

    public void setFileSizeMB(double downloadSizeMB) {
        this.downloadSizeMB = downloadSizeMB;
    }

    @Override
    public String getSummary() {
        return "Name: " + getName() + " | Url: " + downloadUrl;

    }

    @Override
    public void applyDiscount(double rate) {
        discountedPrice =getPrice() * (1-rate);
    }

    @Override
    public double getDiscountedPrice() {
        return discountedPrice;
    }
}
