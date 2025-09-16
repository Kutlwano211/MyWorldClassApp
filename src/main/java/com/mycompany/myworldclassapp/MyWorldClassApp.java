/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.myworldclassapp;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class MyWorldClassApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MyAppsFunction method = new MyAppsFunction();
        
        System.out.println("Hi there! Please enter your name");
        String name = scanner.nextLine();
        
        System.out.println("Thanks "+ name + " please choose the program" + "you want to use:");
        System.out.println("1. Calculator");
        System.out.println("2. Check Even or Odd");
        System.out.println("3. Grade evaluator");
        System.out.println("4. Temperature Converter");
        
        int userInput = scanner.nextInt();
        
        switch(userInput){
            case 1:
                double ans = method.Calculator();
                System.out.println(ans);
                break;
            case 2:
                method.checkEvenOrOdd();
                break;
            case 3:
                method.checkGradeSymbol(userInput);
                break;
            case 4:
                method.tempConvert();
                break;
            default:
                System.out.println("Please choose a valid option");
        }
              
    }
}
