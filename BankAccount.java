/**
 * BankAccount class tracks balance, deposits, withdrawals, and interest
 * 
 * 
 * @author Tyler Lin
 * @version v1.0
 * @since 3/28/2026
 */
public class BankAccount {

    // instance variables
    private double balance;
    private double deposit;
    private double withdraw;
    private double interest;
    private double monthlyIntRate;

    /**
     * No-arg constructor
     * Sets monthly interest rate to 4.4% / 12
     */
    public BankAccount() {
        monthlyIntRate = 0.044 / 12;
        balance = 0;
        deposit = 0;
        withdraw = 0;
        interest = 0;
    }

    /**
     * Constructor using int balance
     * @param inBalance starting balance
     * @param intRate annual interest rate
     */
    public BankAccount(int inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = (intRate / 100) / 12;
    }

    /**
     * Constructor using double balance
     * @param inBalance starting balance
     * @param intRate annual interest rate
     */
    public BankAccount(double inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = (intRate / 100) / 12;
    }

    /**
     * Adds deposit (double)
     * @param add amount to deposit
     */
    public void makeDeposit(double add) {
        balance += add;
        deposit += add;
    }

    /**
     * Adds deposit (int)
     * @param add amount to deposit
     */
    public void makeDeposit(int add) {
        makeDeposit((double) add);
    }

    /**
     * Subtracts withdrawal (double)
     * @param sub amount to withdraw
     */
    public void makeWithdraw(double sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Subtracts withdrawal (int)
     * @param sub amount to withdraw
     */
    public void makeWithdraw(int sub) {
        makeWithdraw((double) sub);
    }

    /**
     * Calculates and adds monthly interest (only if balance > 0)
     */
    public void calcInterest() {
        if (balance > 0) {
            double monthlyInterest = balance * monthlyIntRate;
            balance += monthlyInterest;
            interest += monthlyInterest;
        }
    }

    /**
     * @return current balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * @return total deposits
     */
    public double getDeposit() {
        return deposit;
    }

    /**
     * @return total withdrawals
     */
    public double getWithdraw() {
        return withdraw;
    }

    /**
     * @return total interest earned
     */
    public double getInterest() {
        return interest;
    }
}