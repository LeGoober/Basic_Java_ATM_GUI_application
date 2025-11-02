package com.javaprojects.atmapplication_rorisangmakgana.transaction;

import com.javaprojects.atmapplication_rorisangmakgana.ui.Screen;
import com.javaprojects.atmapplication_rorisangmakgana.ui.Keypad;
import com.javaprojects.atmapplication_rorisangmakgana.database.BankDatabase;
import com.javaprojects.atmapplication_rorisangmakgana.hardware.CashDispenser;
import java.awt.*;
import java.awt.event.*;

public class Withdrawl extends Transaction{
    private int amount;//this is the amount to withdraw
    private Keypad keypad;//keypad obj reference
    private CashDispenser cashDispenser;//dispenser obj reference

    //constant corresponding with the menu option to cancel
    private final static int CANCELLED = 6;
    
    public Withdrawl(int userAccNumber, Screen atmScreen, BankDatabase atmBankDatabase, Keypad atmKeypad, CashDispenser atmCashDispenser){
        super(userAccNumber, atmScreen, atmBankDatabase);
        //we initialise the references to the objects
        keypad = atmKeypad;
        cashDispenser = atmCashDispenser;
    }
    @Override
    //We are performing the transaction with this message
    public void execute(){
        displayMenuOfAmounts();
    }
    public void transaction(int amount){
        BankDatabase bankDatabase = getBankDatabase();
        Screen screen = getScreen();
        double availableBalance;
        // we then check whether the user chose a withdrawl amont or cancelled
        availableBalance = bankDatabase.getAvailableBalance(getAccNumber());
            //We check if the user has the cash to dispense
            if(amount <= availableBalance){
                //Now we check whether the user has enough money in their account
                if(cashDispenser.isSufficientCashAvailable(amount)){
                    //now we update the account to reflect the transaction
                    bankDatabase.debit(getAccNumber(), amount);
                    cashDispenser.dispenseCash(amount);
                    
                    //instruct the user to take the cash
                    screen.messageJLabel7.setText("\nYour cash has been " + "dispensed. Please take the money.");
                }
                else{
                    screen.messageJLabel7.setText("\n Insufficient cash available \nPlease choose a smaller amount");
                }
            }
            else{
                screen.messageJLabel7.setText("\n Insufficient funds available,\n Try a smaller amount");
            }
    }
    
    //now we create a meunu of withdrawl amounts and the option to cancel
    // then we return the chosen amount or 0 if the user cancels
    private void displayMenuOfAmounts(){
        int userChoice = 0;
        
        Screen screen = getScreen();
        screen.createWithdrawl();
        screen.Mainframe.add(keypad.addKeypad(), BorderLayout.SOUTH);
        screen.Mainframe.setSize(500, 650);
        Withdraw1 check1 = new Withdraw1();
        Withdraw2 check2 = new Withdraw2();
        Withdraw3 check3 = new Withdraw3();
        Withdraw4 check4 = new Withdraw4();
        Withdraw5 check5 = new Withdraw5();
        Keypad.B1.addActionListener(check1);
        Keypad.B2.addActionListener(check2);
        Keypad.B3.addActionListener(check3);
        Keypad.B4.addActionListener(check4);
        Keypad.B5.addActionListener(check5);
        
        screen.Mainframe.revalidate();
    }
    
    public class Withdraw1 implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            transaction(20);
        }
    }
    public class Withdraw2 implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            transaction(50);
        }
    }
    public class Withdraw3 implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            transaction(100);
        }
    }
    public class Withdraw4 implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            transaction(200);
        }
    }
    public class Withdraw5 implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            transaction(CANCELLED);
        }
    }
}
