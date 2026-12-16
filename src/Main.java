import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Products products = new Products(1, "Iphone", 1000, true);
        Products products1 = new Products(2, "aSamsunga", 4000, false);
        Products products2 = new Products(3, "AirPods", 2000, false);
        Products products3 = new Products(4, "Mouse", 800, true);
        List<Products> productsList = new ArrayList<>();
        productsList.add(products);
        productsList.add(products1);
        productsList.add(products2);
        productsList.add(products3);
        ProductsRepositoryImple productsRepositoryImple = new ProductsRepositoryImple(productsList);
//        Products findByIdd = productsRepositoryImple.findById(1);
//        System.out.println(findByIdd);
//        List<Products> findByMaxmin = productsRepositoryImple.findByMaxMin(400,800);
//        System.out.println(findByMaxmin);
//        Products findMax = productsRepositoryImple.findMaxProducts();
//        System.out.println(findMax);
//        Products findMin = productsRepositoryImple.findMinProducts();
//        System.out.println(findMin);
//        int findTotalProductMaxMin = productsRepositoryImple.totalMinMax();
//        System.out.println(findTotalProductMaxMin);
//        List<Products> findProductlastfirstA = productsRepositoryImple.findNameFirstlastA();
//        System.out.println(findProductlastfirstA);
    }
}
