import java.util.ArrayList;
import java.util.List;

public class AccountsRepositoryImple implements AccountsRepository {
    List<Accounts> accounts;

    AccountsRepositoryImple(List<Accounts> accounts) {
        this.accounts = accounts;
    }

    List<Accounts> accounts() {
        return accounts;
    }

    //Создать метод который будет находить самый дорогой аккаунт если в нём есть три единицы выкидывать исключения в одном случае возвращать аккаунты
    @Override
    public Accounts findMaxHaveThreeOne() {
        Accounts maxAcc = null;
        int max = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getBalance() > max) {
                max = accounts.get(i).getBalance();
                maxAcc = accounts.get(i);
            }
            int count = 0;
            String maxBalance = maxAcc.getBalance() + "";
            for (int j = 0; j < maxBalance.length(); j++) {
                if (maxBalance.charAt(j) == '1') {
                    count++;
                }
            }
            if (count == 3) {
                if (maxAcc == null) {
                    throw new IllegalArgumentException("if metod without" + maxAcc);
                }
            }
        }
        return maxAcc;
    }

    //Создать метод который будет находить определённый диапазоне balance если таких аккаунтов будет превышать пять выкидывать исключения в любом случае возвращать их
    @Override
    public List<Accounts> finMinMaxBalanceIFmost5000Without(int min, int max) {
        List<Accounts> result = new ArrayList<>();
        int count = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getBalance() > min && accounts.get(i).getBalance() < max) {
                count++;
            }
        }
        if (count > 5) {
            if (result.isEmpty()) {
                throw new IllegalArgumentException("if metod without" + min + " - " + max);
            }
        }
        return result;
    }
//    Создать метод который будет находить все аккаунты по заблокированному статусу есть общий баланс таких аккаунтов будет превышать 1 000 000 выкидывать исключения в этом случае возвращать эти аккаунты

    @Override
    public int findTotalBlocked() {
        int total = 0;
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getBu() == true) {
                total = total + accounts.get(i).getBalance();
            }
            if (total > 1000000) {
                throw new IllegalArgumentException("if metod without " + total);
            }
        }
        return total;
    }

    // Создать метод который будет находить все аккаунты которые заканчивается на определённое
    // число переданное через аргумент если количество таких аккаунтов будет четным 
    // выкидывать исключения в любом случае возвращать его
    @Override
    public List<Accounts> findAccount(int number) {
        List<Accounts> result = new ArrayList<>();
        for (Accounts accounts1 : accounts) {
            String name = accounts1.getName();
            if (name.endsWith(String.valueOf(number))) {
                result.add(accounts1);
            }
        }
        if (result.size() % 2 == 0) {
            throw new IllegalStateException("Accounts number is even");
        }
        return result;
    }
}
