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
    //    Метод который продублирует каждый символ по три раз в логине

    @Override
    public List<Accounts> findLoginDubleThree() {
        List<Accounts> result = new ArrayList<>();
        for (Accounts accounts1 : accounts) {
            String empty = "";
            String login = accounts1.getLogin();
            for (int i = 0; i < login.length(); i++) {
                for (int j = 0; j < 3; j++) {
                    empty = empty + login.charAt(i);
                }
            }
            accounts1.setLogin(empty);
            result.add(accounts1);
        }
        return result;

    }

    //    Создать метод который продублирует последнюю букву логина и пароля по 5 раз

    @Override
    public List<Accounts> findLoginLastPasswordDublefive() {
        List<Accounts> result = new ArrayList<>();
        for (Accounts accounts1 : this.accounts) {
            String fp = accounts1.getLogin().substring(0, accounts1.getLogin().length() - 1);
            String lp = accounts1.getLogin().substring(accounts1.getLogin().length() - 1);

            String fpp = accounts1.getPassword().substring(0, accounts1.getPassword().length() - 1);
            String lpp = accounts1.getPassword().substring(accounts1.getPassword().length() - 1);
            String empty = "";
            String empty1 = "";
            for (int i = 0; i < 5; i++) {
                empty = empty + lp;
                empty1 = empty1 + lpp;
            }
            accounts1.setLogin(fp + empty);
            accounts1.setPassword(fpp + empty1);
            result.add(accounts1);
        }
        return result;
    }

    //    Создать метод который найт общую сумму всех счетов если логи и пароль заканчиваются на один символ
    @Override
    public int totalFindAccountLoginAndPasswordFinish() {
        int total = 0;
        for (int i = 0; i < accounts.size(); i++) {
            String LastLog = accounts.get(i).getLogin().substring(accounts.get(i).getLogin().length() - 1);
            String lastPas = accounts.get(i).getPassword().substring(accounts.get(i).getPassword().length() - 1);
            for (int j = 0; j < LastLog.length(); j++) {
                if (LastLog.equals(lastPas)) {
                    total = total + accounts.get(i).getBalance();
                }
            }
        }
        return total;
    }
    //   Создать метод который надет все аккаунты чье баланс будет больше переданного через аргумент и заменить их баланс на это значение

    @Override
    public List<Accounts> findBalanceMoreArgument(int balance) {
        List<Accounts> result = new ArrayList<>();
        for (int i = 0; i < accounts.size(); i++) {
            if (accounts.get(i).getBalance() > balance) {
                accounts.get(i).setBalance(balance);
                result.add(accounts.get(i));
            }
        }
        return result;
    }

    //    Создать метод который найдет среднее значение все счетов и присвоит все счетам это значение
    @Override
    public List<Accounts> findAverageAccounts() {

        int total = 0;
        for (int i = 0; i < accounts.size(); i++) {
            total = total + accounts.get(i).getBalance();
        }
        int avg = total / accounts.size();
        for (Accounts accounts1 : accounts) {
            accounts1.setBalance(avg);
        }
        return accounts;
    }

    @Override
    public List<Accounts> findAccountPasswordRavniyLogin() {
        List<Accounts> result = new ArrayList<>();
        for (int i = 0; i < accounts.size(); i++) {
            String fpL = accounts.get(i).getLogin().substring(0, 1);
            String lpL = accounts.get(i).getLogin().substring(accounts.get(i).getLogin().length() - 1);
            String fpP = accounts.get(i).getPassword().substring(0, 1);
            String lpP = accounts.get(i).getPassword().substring(accounts.get(i).getPassword().length() - 1);
            if (fpL.equals(fpP) && lpL.equals(lpP)) {
                result.add(accounts.get(i));
            }
        }
        return result;
    }

}