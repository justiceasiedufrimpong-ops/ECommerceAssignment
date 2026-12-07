public class HouseholdProduct extends Product {

    private String material;
    private double productWeight;

    public HouseholdProduct(String productCode, String productName,
            String brand, double sellingPrice,
            String material, double productWeight) {

        super(productCode, productName, brand, sellingPrice);

        this.material = material;
        this.productWeight = productWeight;
    }

    @Override
    public void displayProductDetails() {
        super.displayProductDetails();

        System.out.println("Material: " + material);
        System.out.println("Product Weight: " + productWeight + " kg");
    }
}
