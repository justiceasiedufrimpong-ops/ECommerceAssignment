public class InventoryApp {

    public static void main(String[] args) {

        // Create electronic products
        ElectronicProduct laptop = new ElectronicProduct(
                "E001", "Laptop", "HP", 5000.00, 24, 65);

        ElectronicProduct television = new ElectronicProduct(
                "E002", "Television", "Samsung", 3500.00, 12, 120);

        // Create household products
        HouseholdProduct chair = new HouseholdProduct(
                "H001", "Chair", "HERMAN MILLER", 450.00, "Wood", 5.5);

        HouseholdProduct table = new HouseholdProduct(
                "H002", "Table", "JUSTICE FURNITURE", 1200.00, "Mahogany", 15.0);

        // Display electronic products
        System.out.println("===== ELECTRONIC PRODUCTS =====");

        laptop.displayProductDetails();
        System.out.println("Warranty Expiry: "
                + laptop.calculateWarrantyExpiryYears() + " years");

        System.out.println();

        television.displayProductDetails();
        System.out.println("Warranty Expiry: "
                + television.calculateWarrantyExpiryYears() + " years");

        // Display household products
        System.out.println("\n===== HOUSEHOLD PRODUCTS =====");

        chair.displayProductDetails();

        System.out.println();

        table.displayProductDetails();

        // Calculate bulk prices
        System.out.println("\n===== BULK PRICE CALCULATIONS =====");

        System.out.println("3 Laptops: GH₵"
                + laptop.calculateBulkPrice(3));

        System.out.println("2 Chairs: GH₵"
                + chair.calculateBulkPrice(2));

        // Calculate total inventory value
        double totalInventoryValue =
                5000.00 + 3500.00 + 450.00 + 1200.00;

        System.out.println("\nTotal Inventory Value: GH₵"
                + totalInventoryValue);
    }
}
