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
        Accounts accounts = new Accounts(1, "Dimasss", 3000, true);
        Accounts accounts1 = new Accounts(2, "Mixa1", 9010000, true);
        Accounts accounts2 = new Accounts(3, "Sash", 11100, true);
        Accounts accounts3 = new Accounts(4, "Anton", 1, true);
        List<Accounts> accountsList = new ArrayList<>();
        accountsList.add(accounts);
        accountsList.add(accounts1);
        accountsList.add(accounts2);
        accountsList.add(accounts3);
        AccountsRepositoryImple accountsRepositoryImple = new AccountsRepositoryImple(accountsList);
//        Accounts findMaxBalanceIfHaveThreeOne = accountsRepositoryImple.findMaxHaveThreeOne();
//        System.out.println(findMaxBalanceIfHaveThreeOne);
//        List<Accounts> findminmaxifmostfive = accountsRepositoryImple.finMinMaxBalanceIFmost5000Without(3000, 100000);
//        System.out.println(findminmaxifmostfive);
//        List<Accounts> findAcccounts = accountsRepositoryImple.findAccount(1);
//        System.out.println(findAcccounts);
//        int findtotalblocked = accountsRepositoryImple.findTotalBlocked();
//        System.out.println(findtotalblocked);
    }
}
