/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.assignment2;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author GAAMA
 */
public class Assignment2 {
    
     public static void main(String[] args) {
         
          Scanner in=new Scanner(System.in);
        Locale.setDefault(Locale.US);
        
        String stdNames[]=new String[5];
        int stdGrades[][]=new int[5][3];
        int passedStd=0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter Your Name std-"+(i+1)+" : ");
            stdNames[i]=in.nextLine();
            
            int grade=0;
            
            for (int j = 0; j < 3; j++) {
                do{
                    System.out.print("Enter Your Grade std-"+(i+1)+" for Your Subject-"+(j+1)+" : ");
                    grade=in.nextInt();
                    
                    if(grade<0||grade>100)
                        System.out.println("Invalid grade.");
                
                }while(grade<0||grade>100);
                in.nextLine();

                    stdGrades[i][j]=grade;
            }
        }
         
        int passedSubject=0;
        int passedStudents=0;
        for (int i = 0; i < 5; i++) {
           passedSubject=0;
            for (int j = 0; j < 3; j++) {
                if(stdGrades[i][j]>=50)
                    passedSubject++;
            }
           if(passedSubject==3)
               passedStudents++;
            
        }
        
       
        
        int option=0;
        All:{
        while(true){
            System.out.print("Enter Your Option: ");
            option=in.nextInt();
            switch (option) {
                case 1:
                    for (int i = 0; i < 5; i++) {
                        System.out.println(stdNames[i]);
                    }
                    break;
                case 2:
                    for (int i = 0; i < 5; i++) {
                        for (int j = 0; j < 3; j++) {
                            System.out.println("grade for student: "+stdNames[i]+" for subject-"+(j+1)+" : "+stdGrades[i][j]);
                        }
                    }
                    break;
                case 3:
                    in.nextLine();
                    String name="";
                    System.out.println("Enter student name do you want search by: ");
                    name=in.nextLine();
                    int index=0;
                    for (int i = 0; i < 5; i++) {
                        if(stdNames[i].equals(name)){
                         index=i;
                        break;
                        }
                           
                    }
                    for (int i = 0; i < 3; i++) {
                        System.out.print("Grades of subject-"+(i+1)+ " for This Student: "+stdGrades[index][i]+ " , ");
                       
                    }
                    System.out.println("");
                    break;
                case 4:
                    System.out.println("Passed Students: "+passedStudents);
                   break;
                case 0:
                    break All;
                    
            }
        
        
        }
        }
        
        
        
        int[] sumGradesAvg=new int[3];
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 5; j++) {
                sumGradesAvg[i]+=stdGrades[j][i];
            }
        }
        double avgSubj1=(sumGradesAvg[0]/5);
        double avgSubj2=(sumGradesAvg[1]/5);
        double avgSubj3=(sumGradesAvg[2]/5);
        System.out.println(avgSubj1);
        System.out.println(avgSubj2);
        System.out.println(avgSubj3); 
       
    }
    
}
