package model.entities;

import model.exceptions.DomainException;

public class Account {
    private Integer accountNumber;
    private String accountHolder;
    private double accountBalance;
    private double withdrawLimit;

    public Account() {
    }

    public Account(double accountBalance, String accountHolder, Integer accountNumber, double withdrawLimit) {
        this.accountBalance = accountBalance;
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.withdrawLimit = withdrawLimit;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public void setAccountHolder(String accountHolder) {
        this.accountHolder = accountHolder;
    }

    public Integer getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(Integer accountNumber) {
        this.accountNumber = accountNumber;
    }

    public double getWithdrawLimit() {
        return withdrawLimit;
    }

    public void setWithdrawLimit(double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    public void deposit(double amount){
        accountBalance += amount;
    }

    public void withdraw(double amount) throws DomainException {
        validateWithdraw(amount);
        accountBalance -= amount;
    }

    public void validateWithdraw(double amount) throws DomainException{
        if (amount > withdrawLimit){
            throw new DomainException("Withdraw error: The amount exceeds withdraw limit");
        }
        if (amount > accountBalance ) {
            throw new DomainException("Withdraw balance: Not enough balance");
        }
    }

    @Override
    public String toString(){
        return "New balance "
                + String.format("%.2f", accountBalance);
    }
}
