package com.codingTest.practice.bronze.bronze5;

import java.util.Scanner;

public class AlarmClock {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int h = sc.nextInt();
        int m = sc.nextInt();

        if(h==0) {
            if(m>=45) {
                System.out.println(h + " " + (m-45));
            } else {
                h=23;
                System.out.println(h + " " + (60-(45-m)));
            }
        } else {
            if(m>=45) {
                System.out.println(h + " " + (m-45));
            } else {
                System.out.println((h-1) + " " + (60-(45-m)));
            }
        }

    }
}
