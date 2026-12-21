public class Employee {
    private Integer id;
    private String name;
    private int salary;
    private boolean bu;
    private Deporment deporment;

    Employee(Integer id, String name, int salary, boolean bu, Deporment deporment) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.bu = bu;
        this.deporment = deporment;
    }

    public Integer getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }

    public boolean getBu() {
        return bu;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSalary(int salary) {
        this.salary = salary;
    }

    public void setBu(boolean bu) {
        this.bu = bu;
    }

    public Deporment getDeporment() {
        return deporment;
    }

    public void setDeporment(Deporment deporment) {
        this.deporment = deporment;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", salary=" + salary +
                ", bu=" + bu +
                ", deporment=" + deporment +
                '}';
    }
}
