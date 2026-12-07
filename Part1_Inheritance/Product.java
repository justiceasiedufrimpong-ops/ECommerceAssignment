public class Product {

    // Private fields
    private String productCode;
    private String productName;
    private String brand;
    private double sellingPrice;

    // Constructor
    public Product(String productCode, String productName,
                   String brand, double sellingPrice) {

        if (sellingPrice <= 0) {
            throw new IllegalArgumentException(
                "Selling price must be greater than zero."
            );
        }

        this.productCode = productCode;
        this.productName = productName;
        this.brand = brand;
        this.sellingPrice = sellingPrice;
    }

    // Getters
    public String getProductCode() {
        return productCode;
    }

    public String getProductName() {
        return productName;
    }

    public String getBrand() {
        return brand;
    }

    public double getSellingPrice() {
        return sellingPrice;
    }

    // Display product details
    public void displayProductDetails() {

        System.out.println("Product Code: " + productCode);
        System.out.println("Product Name: " + productName);
        System.out.println("Brand: " + brand);
        System.out.println("Selling Price: GH₵" + sellingPrice);
    }

    // Calculate bulk price
    public double calculateBulkPrice(int quantity) {

        if (quantity < 0) {
            throw new IllegalArgumentException(
                "Quantity cannot be negative."
            );
        }

        return sellingPrice * quantity;
    }
}