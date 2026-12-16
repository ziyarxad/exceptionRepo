import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Products products = new Products(1, "Iphone", 2000, true);
        Products products1 = new Products(2, "Samsung", 1800, false);
        Products products2 = new Products(3, "AirPods", 900, false);
        Products products3 = new Products(4, "Mouse", 400, true);
        List<Products> productsList = new ArrayList<>();
        productsList.add(products);
        productsList.add(products1);
        productsList.add(products2);
        productsList.add(products3);
        ProductsRepositoryImple productsRepositoryImple = new ProductsRepositoryImple(productsList);
//        Products findByIdd = productsRepositoryImple.findById(1);
//        System.out.println(findByIdd);
//        List<Products> findByMaxmin = productsRepositoryImple.findByMaxMin(300,800);
//        System.out.println(findByMaxmin);
    }
}
