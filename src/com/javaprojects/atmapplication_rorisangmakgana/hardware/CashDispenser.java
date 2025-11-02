package com.javaprojects.atmapplication_rorisangmakgana.hardware;

public class CashDispenser {
    private final static int INITIAL_COUNT = 1000; //This static integer sets the amount of bills in the Dispenser
    private int count; //this integer sets the number of R20 remaining in the Dispenser
    
    public CashDispenser(){
        count = INITIAL_COUNT;//set the count attribute to the default of the static variable/attribute
    }
    //This method simulates the dispensing of a specified amount of cash
    public void dispenseCash(int amount){
        int billsRequired = amount / 20; //the number of R20 required by the user
        count -= billsRequired; //updates the amount of bills left in the Dispenser
    }
    //this boolean method indicates whether the User has the Funds to draw from their account
    public boolean isSufficientCashAvailable(int amount){
        int billsRequired = amount;//no. of R20's remaining
        return count >= billsRequired ? true : false;
    }
    
}
