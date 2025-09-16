/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.myworldclassapp;
import java.util.Scanner;
/**
 *
 * @author RC_Student_lab
 */
public class MyAppsFunction {
   Scanner scanner = new Scanner(System.in);
    public double Calculator(){
        double ans = 0;
        System.out.println("Please enter number 1");
        double num1 = scanner.nextDouble();
        
        System.out.println("Please enter number 2");
        double num2 = scanner.nextDouble();
        
        System.out.println("Please enter your operator (+ - / *)");
        char operator = scanner.next().charAt(0);
        
        switch(operator){
            case '+':
                ans = num1 + num2;
                break;
            case '-':
                ans = num1 - num2;
                break;
            case '/':
                if(num2==0){
                    System.out.println("Error! You cannot divide by 0");
                }else{
                    ans = num1 / num2;
                }
                break;
            case '*':
                ans = num1 * num2;
                break;
            default:
                System.out.println("Please enter a valid operation");      
        }
    
        return ans;
    }
    
    public void checkEvenOrOdd(){
    int num1;
    
        System.out.println("Hi, Please enter a number to check");
        num1 = scanner.nextInt();
        
        if(num1 % 2 == 0){
            System.out.println(num1 + "is even");
        }else{
            System.out.println(num1 + " is odd");
        }
    }
    
    public String checkGradeSymbol(int grades){
        System.out.println("Hi! please enter the users mark");
        int mark = scanner.nextInt();
        if(mark >= 75 && mark <= 100){//using if statement to evaluate users mark
            System.out.println("Grade A");
        }else if(mark >= 60 && mark <=74){
        System.out.println("Grade B");
        }else if(mark >= 50 && mark <=59){
            System.out.println("Grade C");
        }else if(mark >= 0 && mark <= 50){
            System.out.println("Fail");
        }else {
            System.out.println("Value not found");
        }
    return "";
    }
    
    
    public void tempConvert(){
        System.out.println("1 : C - F \n" + "2 : F - C");
        int option = scanner.nextInt();
        if(option == 1){// convert celcius to fahrenheit
            System.out.println("Please enter temp in celcius");   
            double temp = scanner.nextDouble();
            
            temp = (temp * (9/5))+32;
            
            System.out.println("Temperature in fahrenheit: " + temp);
            
        }else if(option == 2){// convert fahrenheit to celcius
            System.out.println("Please enter temp in fahrenheit");
            double temp = scanner.nextDouble();
            temp = (temp = 32)*(5/9);//formula
            System.out.println("Temperature in celsuis: " + temp);
        
        }else{//error handling
            System.out.println("Error enter a valid value between 1 and 2");
        }
    }// end of the tempConvert Method
    }
    