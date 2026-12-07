public class ElectronicProduct extends Product {

    private int warrantyPeriod;
    private double powerRating;

    public ElectronicProduct(String productCode, String productName,
            String brand, double sellingPrice,
            int warrantyPeriod, double powerRating) {

        super(productCode, productName, brand, sellingPrice);

        this.warrantyPeriod = warrantyPeriod;
        this.powerRating = powerRating;
    }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();

        System.out.println("Warranty Period: " + warrantyPeriod + " months");
        System.out.println("Power Rating: " + powerRating + " watts");
    }

    public double calculateWarrantyExpiryYears() {
        return warrantyPeriod / 12.0;
    }
}
