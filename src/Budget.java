import java.util.ArrayList;

// Shaxsiy budjet
public class Budget {
    int income;   // oylik daromad
    ArrayList<Expense> expenses = new ArrayList<>();

    // Oylik daromadni kiritish
    void setIncome(int income) {
        this.income = income;
    }

    // Xarajat kiritish (bir kategoriya bir necha marta kiritilsa qo'shiladi)
    void addExpense(String category, int amount) {
        for (Expense e : expenses) {
            if (e.category.equals(category)) {
                e.amount += amount;
                return;
            }
        }
        expenses.add(new Expense(category, amount));
    }

    // Jami xarajat
    int totalExpenses() {
        int sum = 0;
        for (Expense e : expenses) {
            sum += e.amount;
        }
        return sum;
    }

    // Qolgan mablag'
    int balance() {
        return income - totalExpenses();
    }

    // Daromadga nisbatan foiz
    double percent(int amount) {
        return amount * 100.0 / income;
    }

    void printReport() {
        System.out.println("Oylik daromad: " + income + " so'm\n");
        System.out.println("Kategoriya        Summa      Foiz");
        System.out.println("----------------------------------");
        for (Expense e : expenses) {
            System.out.printf("%-14s %9d   %5.1f%%%n", e.category, e.amount, percent(e.amount));
        }
        System.out.println("----------------------------------");
        System.out.printf("%-14s %9d   %5.1f%%%n", "Jami xarajat", totalExpenses(), percent(totalExpenses()));
        System.out.printf("%-14s %9d   %5.1f%%%n", "Qolgan mablag'", balance(), percent(balance()));
    }
}
