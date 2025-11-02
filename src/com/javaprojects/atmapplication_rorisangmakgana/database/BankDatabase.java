package com.javaprojects.atmapplication_rorisangmakgana.database;

import com.javaprojects.atmapplication_rorisangmakgana.model.Account;
import com.javaprojects.atmapplication_rorisangmakgana.util.Iterator;
import com.javaprojects.atmapplication_rorisangmakgana.util.AccountIterator;
import com.javaprojects.atmapplication_rorisangmakgana.ui.Screen;
import java.util.*;

public class BankDatabase {
    
    //This static ArrayList stores all the User Accounts, this is our Database
    static ArrayList<Account> accounts = new ArrayList<Account>();
    
    public BankDatabase(){
        /*Looking at the ArrayList, it became evident to me that since we're
        creating an ArrayList that specifically stores objects of type 'Account'
        it takes in the same parameters of that Object
        */
        Account accounts1 = new Account("Customer1", 12345, 11111, 1200.00, 1200.00, 0);
        Account accounts2 = new Account("Customer2", 99333, 27891, 300.00, 300.00, 0);
        Account accounts3 = new Account("Customer3", 77711, 44331, 720.00, 720.00, 0);
        Account accounts4 = new Account("Customer4", 34441, 27222, 10000.00, 10000.00, 0);
        Account accounts5 = new Account("Manager1", 72226, 00000, 0, 0, 1);
        accounts.add(accounts1);
        accounts.add(accounts2);
        accounts.add(accounts3);
        accounts.add(accounts4);
        accounts.add(accounts5);
    }
    
    //this method retrieves the Account object containing specified Account Numbers
    public Account getAccount(int accNumber){
        //We first loop through all the Accounts trying to find the matching Acc. Number 
        for(Account currentAcc : accounts){
            if(currentAcc.getAccNumber() == accNumber){
                return currentAcc;//If the Account matches our search, we return the value
            }
        }
        return null;//If they're aren't any matches, then we return a null value to show that there isn't a matching acc
    }
    //This method matches the Pin that the users entered
    private Account getAccountPin(int Pin){
        //We iterate through the Accounts ArrayList searching for matching User Pins
        for(Account currentAcc : accounts){
            if(currentAcc.getPin() == Pin){
                return currentAcc;
            }
        }
        return null;//If they're aren't any matches, then we return a null value to show that there isn't a matching Pin
    }
   //this method checks whether the User Account and Pin match those in the Database
    public boolean authenticateUser(int userPin){
        Account userAcc = getAccountPin(userPin);
        if(userAcc != null){
            return userAcc.validatePIN(userPin);
        }
        else return false;//If we can't find the Acc. Number, tehn we return false
    }
    //this method return the Available Balance of the User Account with the Acc Number
    public double getAvailableBalance(int userAccNumber){
        return getAccount(userAccNumber).getAvailableBalance();
    }
    //This method  is similar to the one above, where we use the User Account Number to retrieve the Total Balance
    public double getTotalBalance(int userAccNumber){
        return getAccount(userAccNumber).getTotalBalance();
    }
    //We then use the following method to credit an amount to an User Acc. with the Acc. Number
    public void credit(int userAccNumber, double amount){
        getAccount(userAccNumber).credit(amount);
    }
    //This method sets the User Debit amount when its pass in the User Acc. Number and the Amount in the Acc
    public void debit(int userAccNumber, double amount){
        getAccount(userAccNumber).debit(amount);
    }
    //This method returns the Admins User Account
    public int getAdmin(int userAccNumber){
        return getAccountPin(userAccNumber).getIsAdmin();
    }
    //This static method returns an instance of the AccountIterator class and creates an Iterator to iterate between the User Acc.
    public static Iterator createIterator(){
        return new AccountIterator(accounts);
    }
    //This method returns the account number for a given PIN 
    public int getAccPin(int Pin){
        for(Account currentAcc: accounts){
            if(currentAcc.getPin() == Pin){
                return currentAcc.getAccNumber();
            }
        }
        return 0;
    }
    //This following static method adds a user to the Bank Database(the ArrayList)
    public static void addUser(){
        String name = Screen.inputField1.getText();
        int accNumber = Integer.parseInt(Screen.inputField2.getText());
        int pin = Integer.parseInt(Screen.inputField4.getText());
        int balance = Integer.parseInt(Screen.inputField3.getText());
        
        Account newAcc = new Account(name, accNumber, pin, balance, balance, 0);
        accounts.add(newAcc);
        
        Screen.inputField1.setText("");
        Screen.inputField2.setText("");
        Screen.inputField3.setText("");
        Screen.inputField4.setText("");
    }
    //This static method is used to delete a User from the Database
    public static void deleteUser(int position){
        accounts.remove(position);
    }
    
}
