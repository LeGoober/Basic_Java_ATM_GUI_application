package com.javaprojects.atmapplication_rorisangmakgana.transaction;

import com.javaprojects.atmapplication_rorisangmakgana.ui.Screen;
import com.javaprojects.atmapplication_rorisangmakgana.ui.Keypad;
import com.javaprojects.atmapplication_rorisangmakgana.database.BankDatabase;
import com.javaprojects.atmapplication_rorisangmakgana.hardware.DepositSlot;
import java.awt.*;
import java.awt.event.*;

public class Deposit extends Transaction{
    private double amount; //this double var is for the amount the User wants to deposit
    private Keypad keypad; //This attribute creates a instance of the Keyboard GUI and creates a keyboard object
    private DepositSlot depositSlot;//This attribute creates a instance of the DepositSlot GUI and creates a depositSlot object
    private final static int CANCELLED = 0; //this static int is the constant for the Cancel Operation

public Deposit(int userAccNumber, Screen atmScreen, BankDatabase atmBankDatabase, Keypad atmKeypad, DepositSlot atmDepositSlot){
    //this method call to the superclass initialises its constructor
    super(userAccNumber, atmScreen, atmBankDatabase);
    //we then initialise the references to the Keyboard and the deposit slots
    keypad = atmKeypad;
    depositSlot = atmDepositSlot;
}//end of deposit constructor
//this method performs the User Transaction to deposit
@Override
public void execute(){
    promptForDepositAmount();
}
public void makeDeposit(double amount){
    BankDatabase bankDatabase = getBankDatabase();//get reference
    Screen screen = getScreen();//get reference
    
    //now we check whether the user entered a deposit amount or cancelled the operation
    if(amount != CANCELLED){
        //we then request for the deposit envelope containing the amount
        screen.messageJLabel2.setText("\n Please insert a Deposit Envelope containing: R" + amount);
        boolean envelopeReceived = depositSlot.isEnvelopeReceived();//boolean to check whether we received the envelope
        //now we use a conditional to check whether it was received
        if(envelopeReceived){
            screen.messageJLabel2.setText("\n Your envelope has been " + "received. \nNOTE: The money you deposited won't");
            screen.messageJLabel3.setText("be available until we verify the amount of any " + "enclosed cash/checks clear");
            
            //this reflects the credit amount for the deposit made
            bankDatabase.credit(getAccNumber(), amount);
        }
        else{//else deposit not received
            screen.messageJLabel2.setText("\n You did not insert an " + "envelope, so the ATM has terminated the transaction.");
        }
    }
    else{//if user Cancels the Transaction instead of entering amount
        screen.messageJLabel2.setText("\n Cancelling Transaction...");
    }
}
//This method Prompts the user to enter a deposit amount in Cents
private void promptForDepositAmount(){
Screen screen = getScreen();

//displaying the Prompt
screen.depositGUI();//reference to the deposit screen asking for amount
screen.Mainframe.add(keypad.addKeypad(), BorderLayout.SOUTH);
screen.Mainframe.setSize(500, 650);
DepositCheck check1 = new DepositCheck();
keypad.BEnter.addActionListener(check1);
        screen.Mainframe.revalidate();
    //this revalidate method call to the mainframe checks whether the User cancelled their transaction or entered a valid amount
    //return the Rand amount
    
}
//We now create a class that implements the AcctionListener to check for the User Interactions when depositing
private class DepositCheck implements ActionListener{
    @Override
    public void actionPerformed(ActionEvent e){
        double input = Integer.parseInt(screen.inputField2.getText());
        double amount = input /100;
        
        makeDeposit(amount);
    }
}

}
