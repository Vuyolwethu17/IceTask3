/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.icetask3.icetask3;

import java.util.Scanner;

/**
 *
 * @author vuyolwethumpongose
 */
public class IceTask3 {

    public static void main(String[] args) {
     Scanner scanner = new Scanner(System.in);
     Person person = new Person();
     
System.out.print("Enter your name: ");
String name = scanner.nextLine();

System.out.println(person.loginStatus(name));

    }
}