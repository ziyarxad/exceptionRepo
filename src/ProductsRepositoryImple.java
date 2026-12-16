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
}
