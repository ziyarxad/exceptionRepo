public class Accounts {
    private Integer id;
    private String name;
    private int balance;
    private boolean bu;
    Accounts(Integer id, String name, int balance, boolean bu){
        this.id=id;
        this.name=name;
        this.balance=balance;
        this.bu=bu;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getBalance() {
        return balance;
    }

    public boolean getBu() {
        return bu;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", balance=" + balance +
                ", bu=" + bu +
                '}';
    }

}
