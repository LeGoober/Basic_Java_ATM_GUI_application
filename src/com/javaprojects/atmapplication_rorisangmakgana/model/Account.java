package com.javaprojects.atmapplication_rorisangmakgana.model;

public class Account {
    private int accNumber;
    private int pin;
    private double availableBalance;
    private double totalBalance;
    private int admin;
    private String userName;
    
    public Account(String userName, int theAccNumber, int thePin, double theAvailableBalance, double theTotalBalance, int isAdmin){
        setUserName(userName);
        setAccNumber(theAccNumber);
        setPin(thePin);
        setAvailableBalance(theAvailableBalance);
        setTotalBalance(theTotalBalance);
        setAdmin(isAdmin);
    }
    
    public boolean validatePIN(int userPIN){
       return userPIN == getPin();
    }
    
    public int getAccNumber() {
        return accNumber;
    }
    public void setAccNumber(int accNumber) {
        this.accNumber = accNumber;
    }
    
    public int getPin() {
        return pin;
    }
    public void setPin(int pin) {
        this.pin = pin;
    }
    
    public double getAvailableBalance() {
        return availableBalance;
    }
    public void setAvailableBalance(double availableBalance) {
        this.availableBalance = availableBalance;
    }
    
    public double getTotalBalance() {
        return totalBalance;
    }
    public void setTotalBalance(double totalBalance) {
        this.totalBalance = totalBalance;
    }
    
    public int getAdmin() {
        return admin;
    }
    public void setAdmin(int admin) {
        this.admin = admin;
    }
    public int getIsAdmin(){
        return getAdmin();
    }
    
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }
    
    public void debit(double amount){
        setAvailableBalance(getAvailableBalance() - amount);
        setTotalBalance(getTotalBalance() - amount);
    }
    
    public void credit(double amount){
        setTotalBalance(getTotalBalance() + amount);
    }
}
