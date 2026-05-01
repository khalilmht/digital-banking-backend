package com.Bank.DigitalBanking.Exceptions;

public class BankAccountNotFoundException extends Exception
{
    public BankAccountNotFoundException(String message) {
        super(message);
    }
}
