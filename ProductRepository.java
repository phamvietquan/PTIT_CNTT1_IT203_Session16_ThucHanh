import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ProductRepository implements IRepository<Product> {
    private List<Product> productList = new ArrayList<>();
    private Map<String, Product> productMap = new HashMap<>();

    @Override
    public boolean add(Product item) {
        if (productMap.containsKey(item.getId())) {
            return false;
        }
        productList.add(item);
        productMap.put(item.getId(), item);
        return true;
    }

    @Override
    public boolean removeById(String id) {
        Product p = productMap.remove(id);
        if (p != null) {
            productList.remove(p);
            return true;
        }
        return false;
    }

    @Override
    public Product findById(String id) {
        return productMap.get(id);
    }

    @Override
    public List<Product> findAll() {
        return productList;
    }

    public Map<String, Integer> countByType() {
        Map<String, Integer> result = new HashMap<>();
        int electronic = 0;
        int food = 0;
        for (Product p : productList) {
            if (p instanceof ElectronicProduct) {
                electronic++;
            } else if (p instanceof FoodProduct) {
                food++;
            }
        }
        result.put("Electronic", electronic);
        result.put("Food", food);
        return result;
    }
}
