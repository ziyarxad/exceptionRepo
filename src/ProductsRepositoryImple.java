import java.util.ArrayList;
import java.util.List;

public class ProductsRepositoryImple implements ProductsRepository {
    List<Products> products;

    ProductsRepositoryImple(List<Products> products) {
        this.products = products;
    }

    List<Products> products() {
        return products;
    }

    @Override
    public Products findById(Integer id) {
        Products found = null;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getId() == id) {
                found = products.get(i);
            }
        }
        if (found == null) {
            throw new IllegalArgumentException("if metod without" + id);
        }
        return found;
    }

    @Override
    public List<Products> findByMaxMin(int min, int max) {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() > min && products.get(i).getPrice() < max) {
                result.add(products.get(i));
            }
        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException("if metod without" + min + " - " + max);
        }
        return result;
    }

    @Override
    public Products findMaxProducts() {
        Products maxProduct = null;
        int max = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() > max) {
                max = products.get(i).getPrice();
                maxProduct = products.get(i);
            }
        }
        if (maxProduct == null) {
            throw new IllegalArgumentException(" if metod without " + maxProduct);
        }
        return maxProduct;
    }

    @Override
    public Products findMinProducts() {
        Products minProduct = products.get(0);
        int min = products.get(0).getPrice();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() < min) {
                min = products.get(i).getPrice();
                minProduct = products.get(i);
            }
        }
        if (minProduct == null) {
            throw new IllegalArgumentException(" if metod without " + minProduct);
        }
        return minProduct;
    }

    @Override
    public int totalMinMax() {
        int total = 0;
        int min = products.get(0).getPrice();
        int max = 0;
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getPrice() < min) {
                min = products.get(i).getPrice();
            }
            if (products.get(i).getPrice() > max) {
                max = products.get(i).getPrice();
            }
            total = total + products.get(i).getPrice();
        }
        if (total == 0) {
            throw new IllegalArgumentException("if metod without " + total);
        }
        return total;
    }

    @Override
    public List<Products> findNameFirstlastA() {
        List<Products> result = new ArrayList<>();
        for (int i = 0; i < products.size(); i++) {
            if (products.get(i).getName().startsWith("a") && products.get(i).getName().endsWith("a")) {
                result.add(products.get(i));
            }
        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException(" if metod without " + result);
        }
        return result;
    }
}
