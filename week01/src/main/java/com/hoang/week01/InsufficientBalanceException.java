 package com.hoang.week01;

 public class InsufficientBalanceException extends RuntimeException {
    public InsufficientBalanceException(long balance, long requested){
        super("Balance " + balance + "<requested" + requested);
    }
 }