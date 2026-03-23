import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static MongoCollection<Document> col;

    // ─── ADD PRODUCT ───────────────────────────────────────────
    static void addProduct() {
        System.out.print("Product Name : "); String name = sc.nextLine();
        System.out.print("Price        : "); double price = sc.nextDouble();
        System.out.print("Quantity     : "); int qty = sc.nextInt(); sc.nextLine();

        Document doc = new Document("name", name)
                .append("price", price)
                .append("quantity", qty);

        col.insertOne(doc);
        System.out.println("✅ Product added!");
    }

    // ─── VIEW ALL PRODUCTS ─────────────────────────────────────
    static void viewProducts() {
        System.out.println("\n─────────────────────────────────────────");
        System.out.printf("%-20s %-10s %-8s%n", "Name", "Price", "Qty");
        System.out.println("─────────────────────────────────────────");

        for (Document doc : col.find()) {
            System.out.printf("%-20s %-10.2f %-8d%n",
                    doc.getString("name"),
                    doc.getDouble("price"),
                    doc.getInteger("quantity"));
        }
        System.out.println("─────────────────────────────────────────\n");
    }

    // ─── UPDATE QUANTITY ───────────────────────────────────────
    static void updateQuantity() {
        System.out.print("Product Name to update : "); String name = sc.nextLine();
        System.out.print("New Quantity           : "); int qty = sc.nextInt(); sc.nextLine();

        var result = col.updateOne(Filters.eq("name", name), Updates.set("quantity", qty));
        System.out.println(result.getMatchedCount() > 0 ? "✅ Updated!" : "⚠️ Product not found.");
    }

    // ─── DELETE PRODUCT ────────────────────────────────────────
    static void deleteProduct() {
        System.out.print("Product Name to delete : "); String name = sc.nextLine();

        var result = col.deleteOne(Filters.eq("name", name));
        System.out.println(result.getDeletedCount() > 0 ? "✅ Deleted!" : "⚠️ Product not found.");
    }

    // ─── MAIN MENU ─────────────────────────────────────────────
    public static void main(String[] args) {
        MongoDatabase db = DBConnection.getDatabase();
        col = db.getCollection("products");

        System.out.println("╔══════════════════════════╗");
        System.out.println("║   Product Inventory DB   ║");
        System.out.println("╚══════════════════════════╝");

        while (true) {
            System.out.println("\n1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Quantity");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("\nChoice: ");

            int choice = sc.nextInt(); sc.nextLine();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> viewProducts();
                case 3 -> updateQuantity();
                case 4 -> deleteProduct();
                case 5 -> { System.out.println("Bye! 👋"); return; }
                default -> System.out.println("Invalid choice.");
            }
        }
    }
}