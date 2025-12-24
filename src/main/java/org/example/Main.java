package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int CorrectAnswersCount = 0;
        while(true){
            System.out.println("Введите год в формате yyyy");
            int year = scanner.nextInt();
            System.out.println("Введите количество дней в году");
            int days = scanner.nextInt();
            int countDays = countDaysInYear(year);
            if(countDays==days){
                System.out.println("Верно, еще раз");
                CorrectAnswersCount++;
            }else{
                System.out.println("Неверно, пока");
                break;
            }
        }
        System.out.println("Вы ответили правильно "+CorrectAnswersCount+" раз");
        /*int daysInYear;// = (year%400==0) ? 366 : 365;
        if (year%400==0){
            daysInYear=366;
        }else if(year%100==0){
            daysInYear=365;
        }else if(year%4==0){
            daysInYear=366;
        }else{
            daysInYear=365;
        }
        System.out.println("В этом году "+daysInYear+" дней");*/
    }
    public static int countDaysInYear(int year){
        int countDays;
        if (year%400==0){
            countDays=366;
        }else if(year%100==0){
            countDays=365;
        }else if(year%4==0){
            countDays=366;
        }else{
            countDays=365;
        }
        return countDays;
    }
}