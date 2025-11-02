package com.javaprojects.atmapplication_rorisangmakgana;

import com.javaprojects.atmapplication_rorisangmakgana.model.Account;
import com.javaprojects.atmapplication_rorisangmakgana.ui.Screen;
import com.javaprojects.atmapplication_rorisangmakgana.ui.Keypad;
import com.javaprojects.atmapplication_rorisangmakgana.database.BankDatabase;
import com.javaprojects.atmapplication_rorisangmakgana.hardware.CashDispenser;
import com.javaprojects.atmapplication_rorisangmakgana.hardware.DepositSlot;
import com.javaprojects.atmapplication_rorisangmakgana.transaction.*;
import com.javaprojects.atmapplication_rorisangmakgana.util.Iterator;

import java.awt.event.*;
import java.awt.*;
import javax.swing.*;

public class ATM {
    private boolean userAuthenticated; //This checks if the user is authenticated
    private int currentAccNumber; //This creates an account number for the user
    private Screen screen; //This class we still need to create, but this is the ATM screen
    private Keypad keypad; //This is the ATM Keypad class we need to create
    private CashDispenser cashDispenser; // This is the Cash Dispenser class 
    private DepositSlot depositSlot; //this  is the Deposit Slot class
    private BankDatabase bankDatabase; //this is the Bank Database class
    private int AdminCheck; // this holds the information of the Admin
    private String userInput = "";
    private int position;
    private static ATM uniqueInstance; //This is a static variable(means its kinda independent from the class functionality and only runs once instance)
    Iterator Users = BankDatabase.createIterator();//This is instantiating a Iterator object and passing a BankDatabase method to create a new Iterator object
    
    //These are constants that correspond to the main method options on the ATM
    private static final int BALANCE_INQUIRY = 1;
    private static final int WITHDRAWL = 2;
    private static final int DEPOSIT = 3;
    private static final int EXIT = 4;
    
    public ATM(){
        userAuthenticated = false; //User isn't authenticated in the beginning
        currentAccNumber = 0; //The user doesn't have a Acc. Number to start
        
        //The following variables are being instantiated with the constructors of their classes to create GUI elements of the ATM
        screen = new Screen(); //Create the ATM screen
        keypad = new Keypad();// Create a Keypad instance 
        cashDispenser = new CashDispenser();//This creates a Cash Dispenser instance
        depositSlot = new DepositSlot(); //this creates 
        bankDatabase = new BankDatabase();
    //End of ATM constructor
    } 
    public void run(){
        //This is where we welcome and authenticate the User; allows them to perform transactions
        //we still need to instantiate the while loop that will authenticate the user
        //While
        startLogin();
        //else
        
        //performTransactions(); ->This method is called when the user is authed, they can perform transactions
        //userAuthenticated = false; ->this method resets the ATM before the next session
        //currentAccNumber = 0; ->reset the ATM before next session
        //screen.displayMessageLine("\n Thank you, goodbye");
        //end while Loop
    }
    void startLogin(){
        position = 0;
        screen.createLogin();//this method creates an instance of the Login screen
        userInput = "";
        
        Authenticate check = new Authenticate();
        screen.Mainframe.revalidate();
        screen.inputField2.setText("");
        keypad.setButtons();
        addKeypadListeners();
        
        screen.Mainframe.add(keypad.addKeypad(), BorderLayout.SOUTH);
        
        screen.Mainframe.revalidate();
        keypad.BEnter.addActionListener(check);
        screen.Mainframe.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        screen.Mainframe.setSize(500, 650);
        screen.Mainframe.setVisible(true);
        screen.Mainframe.revalidate();
    }
    //This method sets the User Authentication to a Boolean value returned by the database
    public void authenticateUser(int pin){
        userAuthenticated = bankDatabase.authenticateUser(pin);
        //Now we check whether the User Authentication was successful
        if(userAuthenticated){
            int accNumber = bankDatabase.getAccPin(pin);
            AdminCheck = bankDatabase.getAdmin(pin);
            
            if(AdminCheck == 0){
                currentAccNumber = accNumber;
                screen.Mainframe.getContentPane().removeAll();
                screen.Mainframe.revalidate();
                createMenu();
                screen.Mainframe.add(keypad.addKeypad(), BorderLayout.SOUTH);
                screen.Mainframe.revalidate();
            }
            else{
                createAdminGUI();
                Iterator UserIterator = BankDatabase.createIterator();
                AddCheck check = new AddCheck();
                DeleteCheck check2 = new DeleteCheck();
                screen.button2.addActionListener(check);
                screen.button3.addActionListener(check2);
                //currentAccNumber = accNumber;->This saves a Users Account
            }
        }
        else{
            screen.messageJLabel3.setText("Invalid Account Number or Pin. \n Please try again.");
        }
    }//End of User Authentication method
    //This method Authenticates the Users Pin input 
    private class Authenticate implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            //int accNum = Integer.parseInt(screen.InputField1.getText());
            int PIN = Integer.parseInt(screen.inputField2.getText());//This retrieves the PIN code from the GUI
            authenticateUser(PIN);
        }
    }
    //This method is used for Adding a user onto the Database
    private class AddCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            BankDatabase.addUser();
        }
    }
    //This method is for Deleting a User off the Database
    private class DeleteCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            BankDatabase.deleteUser(position);
            position = position -1;
        }
    }
    //This method creates the ATM main menu GUI
    public void createMenu(){
        BalanceCheck check1 = new BalanceCheck();
        DepositCheck check2 = new DepositCheck();
        WithdrawCheck check3 = new WithdrawCheck();
        ExitCheck check4 = new ExitCheck();
        
        screen.Mainframe.getContentPane().removeAll();
        screen.Mainframe.revalidate();
        screen.createMenu();
        Account account1 = bankDatabase.getAccount(currentAccNumber);
        screen.messageJLabel.setText("Welcome: " + account1.getUserName());
        
        //Adding the keypad to the GUI
        screen.Mainframe.add(keypad.addKeypad(), BorderLayout.SOUTH);
        screen.Mainframe.setSize(500, 650);
        
        keypad.B1.addActionListener(check1);
        keypad.B2.addActionListener(check2);
        keypad.B3.addActionListener(check3);
        keypad.B4.addActionListener(check4);
        screen.Mainframe.revalidate();
    }
    //This method displays the main menu and performs the User Transactions
    public class BalanceCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            userInput = "";
            performTransaction(1);
        }
    }
    public class DepositCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            userInput = "";
            performTransaction(3);
        }
    }
    public class WithdrawCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            userInput = "";
            performTransaction(2);
        }
    }
    public class ExitCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            startLogin();
        }
    }
    public void performTransaction(int a){
        //We create a local variable to store transactions currently being processed, this ends up flushing the transaction after user interaction
        Transaction currentTransaction = null;
        
        currentTransaction = createTransaction(a);
        keypad.setButtons();
        addKeypadListeners();
        
        userInput = "";
        screen.inputField2.setText(userInput);
        currentTransaction.execute();
        
        BackCheck back = new BackCheck();
        screen.Exit.addActionListener(back);
        screen.Mainframe.revalidate();
    }
    //This class allows the User to go back to the main menu
    public class BackCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            createMenu();
            screen.Mainframe.add(keypad.addKeypad(), BorderLayout.SOUTH);
            screen.Mainframe.revalidate();
            userInput = "";
            screen.inputField2.setText(userInput);
        }
    }
    private Transaction createTransaction(int type){
        Transaction temp = null;//temporary Transaction variable
        screen.getContentPane().removeAll();
        screen.revalidate();
        
        //Determining what kind of Transaction to create
            if(type == 1){//Creating a new Bank balance Inquiry transaction
                temp = new BalanceInquiry(currentAccNumber, screen, bankDatabase);
            }
            else if(type == 2){//Creating a new Withdrawl transaction
                temp = new Withdrawl(currentAccNumber, screen, bankDatabase, keypad, cashDispenser);
            }
            else if(type == 3){//Creating a new Deposit transaction
                screen.setSize(400, 250);
                temp = new Deposit(currentAccNumber, screen, bankDatabase, keypad, depositSlot);
            }//Ending the Switch/Nested If statements
            return temp; //returning the newly created object
    }
    //This method creates the 'Admin' screen if the ifAdmin field is set to 1
    public void createAdminGUI(){
        screen.Mainframe.getContentPane().removeAll();
        NextCheck nCheck = new NextCheck();
        PrevCheck pCheck = new PrevCheck();
        ExitCheck check4 = new ExitCheck();
        screen.Mainframe.revalidate();
        screen.createAdminPage();
        screen.button1.addActionListener(nCheck);
        screen.button4.addActionListener(pCheck);
        screen.Exit.addActionListener(check4);
        screen.Mainframe.revalidate();
    }
    //This method creates the ActionListeners for the Keypad
    public void addKeypadListeners(){
        BCheck bc = new BCheck();
        BClear bc1 = new BClear();
        keypad.B1.addActionListener(bc);
        keypad.B2.addActionListener(bc);
        keypad.B3.addActionListener(bc);
        keypad.B4.addActionListener(bc);
        keypad.B5.addActionListener(bc);
        keypad.B6.addActionListener(bc);
        keypad.B7.addActionListener(bc);
        keypad.B8.addActionListener(bc);
        keypad.B9.addActionListener(bc);
        keypad.B0.addActionListener(bc);
        keypad.BClear.addActionListener(bc1);
        
    }
    //The following classes check what buttons were pressed on the Keypad
    public class BCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            JButton b = (JButton)e.getSource();
            String label = b.getLabel();
            userInput = userInput + label;
            //Updating the text field using the User Input
            screen.inputField2.setText(userInput);
        }
    }
    public class BClear implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            //Clearing the Input Fields
            userInput = "";
            screen.inputField2.setText(userInput);
        }
    }
    //Action listener used for the iterator Pattern
    public class NextCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            iterateUser(BankDatabase.createIterator());
        }
    }
    public class PrevCheck implements ActionListener{
        @Override
        public void actionPerformed(ActionEvent e){
            prevIterateUser(BankDatabase.createIterator());
        }
    }
    //This is an Action Listener for the Literator patttern
    public void iterateUser(Iterator iterator){
        if(iterator.hasNext(position)==true){
            position = position + 1;
            //Displaying the Current User Account in the GUI message label
            Account accountItem = (Account)iterator.next(position);
            screen.messageJLabel2.setText("Username: " + accountItem.getUserName());
            screen.messageJLabel3.setText("Available Balance: R" + accountItem.getAvailableBalance());
            screen.messageJLabel4.setText("Available Balance: R" + accountItem.getTotalBalance());
        }
    }
    //This is an Action Listener used for the Literator pattern
    public void prevIterateUser(Iterator iterator){
        if(iterator.hasPrev(position) == true){
            position = position - 1;
            Account accountItem = (Account)iterator.next(position);
            screen.messageJLabel2.setText("Username: " + accountItem.getUserName());
            screen.messageJLabel3.setText("Available Balance: R" + accountItem.getAvailableBalance());
            screen.messageJLabel4.setText("Available Balance: R" + accountItem.getTotalBalance());        
        }
    }
    //Code used for the Singleton pattern
    public static ATM getInstance(){
        if(uniqueInstance == null){
            uniqueInstance = new ATM();
        }
        return uniqueInstance;
    }
    
    public static void main(String[] args){
        ATM atm = ATM.getInstance();
        atm.run();
    }
}
