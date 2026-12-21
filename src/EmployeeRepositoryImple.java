import java.util.ArrayList;
import java.util.List;

public class EmployeeRepositoryImple implements EmployeeRepository {
    List<Employee> employees;

    EmployeeRepositoryImple(List<Employee> employees) {
        this.employees = employees;
    }

    List<Employee> employees() {
        return employees;
    }
//Создать метод который будет находить всех сотрудников это в заканчивается определённые слова передачей аргумента и перевернуть его зарплату задом наперёд

    @Override
    public List<Employee> findEmployeeeLastArgumentSalaryTurn(String last) {
        List<Employee> result = new ArrayList<>();
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getName().endsWith(last)) {
                String salary = employees.get(i).getSalary() + "";
                String empty = "";
                for (int j = salary.length() - 1; j >= 0; j--) {
                    empty = empty + salary.charAt(j);
                }
                employees.get(i).setSalary(Integer.parseInt(empty));
                result.add(employees.get(i));
            }
            if (result.isEmpty()) {
                throw new IllegalArgumentException(" if metod without " + result);
            }
        }
        return result;
    }

    //Создать метод который будет находить для сотрудников и продублировать как же цифру в зарплате два раза
    @Override
    public List<Employee> findEmployeeSalaryX2() {
        List<Employee> result = new ArrayList<>();
        for (int i = 0; i < employees.size(); i++) {
            String salary = employees.get(i).getSalary() + "";
            if (Character.isDigit(salary.charAt(i))) {
                employees.get(i).setSalary(employees.get(i).getSalary() * 2);
                result.add(employees.get(i));
            }
        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException(" if method without " + result);
        }
        return result;
    }

    //Который будет находить и сотрудников определённого отдела делать в баланс отрицательный плюс чтобы баланс заканчивается на ноль
    @Override
    public List<Employee> findEmployeeBalanceNegativeAndLastZero(Deporment deporment) {
        List<Employee> result = new ArrayList<>();
        for (int i = 0; i < employees.size(); i++) {
            if (employees.get(i).getDeporment() == deporment) {
                String salary = employees.get(i).getSalary() + "";
                String last = salary.substring(salary.length() - 1);
                for (int j = 0; j < last.length(); j++) {
                    if (last.equals("0")) {
                        result.add(employees.get(i));
                    }
                }
            }
        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException("if metod without " + result);
        }
        return result;
    }
    //    Создать метод который будет находить всех сотрудников имени
    //    которых встречается четное количество букв а и б перевернуть это имя задан наперёд если это так

    @Override
    public List<Employee> findEmployeeNameTurnNameHaveBandA() {
        List<Employee> result = new ArrayList<>();
        for (int i = 0; i < employees.size(); i++) {
            String name = employees.get(i).getName();
            int count = 0;
            for (int j = name.length() - 1; j >= 0; j--) {
                if (name.charAt(j) == 'a' && name.charAt(j) == 'b') {
                    count++;
                }
            }
            if (count % 2 == 0) {
                result.add(employees.get(i));
            }
        }
        if (result.isEmpty()) {
            throw new IllegalArgumentException("if method without " + result);
        }
        return result;
    }

    //    Создать метод который будет находить всех сотрудников у
    //    кого центральные символ будет цифра посчитать это количество и вернуть его
    @Override
    public int findEmployeeCenterCountNumbers() {
        int count = 0;
        for (int i = 0; i < employees.size(); i++) {
            String center = employees.get(i).getName().substring(employees.get(i).getName().length() / 2,
                    employees.get(i).getName().length() / 2 + 1);
                if (Character.isDigit(center.charAt(0))) {
                    count++;
                }
        }
        return count;
    }
}
