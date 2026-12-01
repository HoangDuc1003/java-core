package com.hoang.week01;
import com.hoang.common.Validate;

public class Wallet {
    private final String owner;
    private long balance;

    public Wallet(String owner){
        this.owner = Validate.requiredNonBlank(owner,"owner");
    }

    public void deposit(long amount){
        Validate.requiredPositive(amount,"amount");
        balance += amount;
    }

    public void withdraw(long amount){
        Validate.requiredPositive(amount,"amnont");
        if (amount>balance){
            throw new InsufficientBalanceException(balance, amount);
        }
        balance -= amount;
    }

    public long getBalance() {return balance;}
    public String getOwner() {return owner;}
}