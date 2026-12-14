// Shaxsiy budjet kalkulyatori
// Talaba: Allojonov Bexruz, DI-123 guruh
public class Main {
    public static void main(String[] args) {
        Budget b = new Budget();

        // 1. Oylik daromad
        b.setIncome(6000000);

        // 2. Xarajatlarni kategoriyalar bo'yicha kiritish
        b.addExpense("Oziq-ovqat", 1500000);
        b.addExpense("Ijara", 1800000);
        b.addExpense("Transport", 400000);
        b.addExpense("Kommunal", 350000);
        b.addExpense("Internet", 120000);
        b.addExpense("Oziq-ovqat", 300000);   // yana oziq-ovqat
        b.addExpense("Ko'ngilochar", 500000);

        // 3-5. Jami xarajat, qolgan mablag' va foizlar
        b.printReport();
    }
}
