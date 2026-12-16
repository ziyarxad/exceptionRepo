import java.util.List;

public interface ProductsRepository {
    Products findById(Integer id);
    List<Products> findByMaxMin(int min , int max);
    Products findMaxProducts();
    Products findMinProducts();
    int totalMinMax();
    List<Products> findNameFirstlastA();
}
