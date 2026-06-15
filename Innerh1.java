class ATM {
    private int TotalBalance = 10000;

    public void getB() {
        System.out.println(TotalBalance);
    }

    public void setBalance(int amount) {
        if (amount > 0) {
            TotalBalance += amount;
        }
    }
}

public class Innerh1 {
    public static void main(String[] args) {
        ATM s1 = new ATM();
        s1.getB();
        s1.setBalance(400);
        s1.getB();
    }
}
    