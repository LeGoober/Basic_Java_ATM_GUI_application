package com.javaprojects.atmapplication_rorisangmakgana.transaction;

import com.javaprojects.atmapplication_rorisangmakgana.ui.Screen;
import com.javaprojects.atmapplication_rorisangmakgana.database.BankDatabase;
import java.awt.event.*;

public class BalanceInquiry extends Transaction{
    
    public BalanceInquiry(int userAccNumber, Screen atmScreen, BankDatabase atmBankDatabase){
        super(userAccNumber, atmScreen, atmBankDatabase);
    }
    
    @Override
    //This method performs the Users Transaction
    public void execute(){
        //We first get the references to the bank database and the GUI screen
        BankDatabase bankDatabase = getBankDatabase();
        Screen screen = getScreen();
        //We then get the available balance for the User Account
        double availableBalance = bankDatabase.getAvailableBalance(getAccNumber());
        //Retrieving the total balance for the User Account
        double totalBalance = bankDatabase.getTotalBalance(getAccNumber());
        //We then display the Users balance on the GUI screen
        screen.createBalanceLogin();
        screen.messageJLabel2.setText("Available Balance: R" +  availableBalance);
        screen.messageJLabel3.setText("Total Balance: R" + totalBalance);
        screen.revalidate();
    }   
    
}
