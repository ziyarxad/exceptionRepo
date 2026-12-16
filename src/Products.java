public class Products {
    private Integer id;
    private String name;
    private int price;
    private boolean bu;
    Products(Integer id, String name, int price, boolean bu){
        this.id=id;
        this.name=name;
        this.price=price;
        this.bu=bu;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getPrice() {
        return price;
    }

    public boolean getBu() {
        return bu;
    }

    @Override
    public String toString() {
        return "Products{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", bu=" + bu +
                '}';
    }
}
