/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.icetask3.icetask3;

/**
 *
 * @author vuyolwethumpongose
 */
public class Person {
    
    public boolean checkName(String name) {
        if (name.length() > 15) {
            return false;
           
        }
        int capitalCount = 0;
        for (char c : name.toCharArray()) {
            if (Character.isUpperCase(c)) {
                capitalCount++;
                
            }
        }
        return capitalCount >= 2;
        
    }
    public String loginStatus(String name) {
        if (checkName(name)) {
            return "properly logged in";
        } else {
            return "could not login";
        }
    }
    
}
