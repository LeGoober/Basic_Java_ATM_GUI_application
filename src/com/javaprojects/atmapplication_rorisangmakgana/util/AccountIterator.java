package com.javaprojects.atmapplication_rorisangmakgana.util;

import com.javaprojects.atmapplication_rorisangmakgana.model.Account;
import java.util.*;

public class AccountIterator implements Iterator{
    ArrayList<Account> accounts;
    
    public AccountIterator(ArrayList<Account> accounts){
        this.accounts = accounts;
    }
    
    @Override
    public boolean hasNext(int position){
        if(position >= accounts.size()){
            return false;
        }
        else{
        return true;
        }
    }
    
    @Override
    public Object next(int position){
        Account accountItem = accounts.get(position);
        return accountItem;
    }  
    
    @Override
    public boolean hasPrev(int position){
        if(position == 0){
            return false;
        }
        else{
            return true;
        }
    }  
}
