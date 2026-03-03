import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        ProductRepository repo = new ProductRepository();

        repo.add(new ElectronicProduct("E01", "TV", 10000000, 24));
        repo.add(new ElectronicProduct("E02", "Laptop", 15000000, 12));
        repo.add(new FoodProduct("F01", "Banana", 20000, 10));
        repo.add(new FoodProduct("F02", "Milk", 30000, 5));

        List<Product> products = repo.findAll();

        for (Product p : products) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
            System.out.println();
        }

        Product found = repo.findById("E01");
        if (found != null) {
            System.out.println("Tìm thấy sản phẩm:");
            found.displayInfo();
            System.out.println("Thành tiền: " + found.calculateFinalPrice());
        }

        Collections.sort(products, new Comparator<Product>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Double.compare(o1.getPrice(), o2.getPrice());
            }
        });

        System.out.println("\nDanh sách sau khi sắp xếp theo giá tăng dần:");
        for (Product p : products) {
            p.displayInfo();
            System.out.println("Thành tiền: " + p.calculateFinalPrice());
            System.out.println();
        }

        Map<String, Integer> statistics = repo.countByType();
        System.out.println("Thống kê:");
        for (Map.Entry<String, Integer> entry : statistics.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }
    }
}

