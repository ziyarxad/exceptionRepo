import java.util.List;

public interface EmployeeRepository {
    //Создать метод который будет находить всех сотрудников
// это в заканчивается определённые слова передачей аргумента и перевернуть его зарплату задом наперёд
    List<Employee> findEmployeeeLastArgumentSalaryTurn(String last);

    //    Создать метод который будет находить для сотрудников и продублировать как же цифру в зарплате два раза
    List<Employee> findEmployeeSalaryX2();

    //    Который будет находить и сотрудников определённого отдела делать в баланс отрицательный плюс чтобы баланс заканчивается на ноль
    List<Employee> findEmployeeBalanceNegativeAndLastZero(Deporment deporment);

    //    Создать метод который будет находить всех сотрудников имени которых встречается четное количество букв а и б перевернуть это имя задан наперёд если это так
    List<Employee> findEmployeeNameTurnNameHaveBandA();

    //    Создать метод который будет находить всех сотрудников у кого центральные символ будет цифра посчитать это количество и вернуть его
    int findEmployeeCenterCountNumbers();
}
