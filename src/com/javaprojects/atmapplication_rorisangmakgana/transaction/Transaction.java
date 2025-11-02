package com.javaprojects.atmapplication_rorisangmakgana.transaction;

import com.javaprojects.atmapplication_rorisangmakgana.ui.Screen;
import com.javaprojects.atmapplication_rorisangmakgana.database.BankDatabase;

public abstract class Transaction {
    private int accNumber;
    protected Screen screen;
    private BankDatabase bankDatabase;
    
    public Transaction(int userAccNumber, Screen atmScreen, BankDatabase atmBankDatabase){
        accNumber = userAccNumber; //this indicates the accounts involved
        screen = atmScreen;//this is the ATM scren
        bankDatabase = atmBankDatabase;//Account Database
    }
    //returns the account number
    public int getAccNumber(){
        return accNumber;
    }
    //Returns instance of ATM screen
    public Screen getScreen(){
        return screen;
    }
    //returns instance of Bank Database
    public BankDatabase getBankDatabase(){
        return bankDatabase;
    }
    //this abstract method performs the transaction
    abstract public void execute();
}
