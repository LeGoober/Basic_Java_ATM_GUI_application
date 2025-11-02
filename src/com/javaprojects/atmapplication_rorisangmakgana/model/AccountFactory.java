package com.javaprojects.atmapplication_rorisangmakgana.model;

public class AccountFactory extends Account{
    public AccountFactory(String userName, int theAccNumber, int thePin, double theAvailableBalance, double theTotalBalance, int isAdmin){
        super(userName, theAccNumber, thePin, theAvailableBalance, theTotalBalance, isAdmin);
        setUserName(userName);
        setAccNumber(theAccNumber);
        setPin(thePin);
        setAvailableBalance(theAvailableBalance);
        setTotalBalance(theTotalBalance);
        setAdmin(isAdmin);
    }
}
