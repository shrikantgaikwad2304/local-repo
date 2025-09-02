package com.pancardperson.controller;

import java.util.Scanner;

import com.pancardperson.dao.PancardDao;
import com.pancardperson.dao.PersonDao;
import com.pancardperson.dto.PanCard;
import com.pancardperson.dto.Person;

public class Controller {
public static void main(String[] args) {
    PersonDao personDao=new PersonDao();
    PancardDao pancardDao=new PancardDao();
    Scanner sc=new Scanner(System.in);
    System.out.println("Choose the Interface\n1.PERSON \n2.PANCARD");
    int choice=sc.nextInt();
    switch (choice) {
        case 1:{
            System.out.println("Enter your choice \n1.SAVE DATA \n2.FETCH DATA \n3.UPDATE PERSON DATA \n4.DELETE PERSON \n5.FETCH BY NAME");
            int ch=sc.nextInt();
    
            
            switch (ch) {
                case 1:{
                    System.out.println("ENTER THA NAME");
                    String name=sc.next();
                    System.out.println("ENTER THE MOBILE NUMBER");
                    long mobNumber=sc.nextLong();
                    System.out.println("ENTER PAN NUMBER");
                    String panNumber=sc.next();
                    System.out.println("ENTER THE NAME ON PAN CARD");
                    String pname=sc.next();
                    PanCard panCard=new PanCard(panNumber,pname);
                    Person person=new Person(name,mobNumber,panCard);
                    personDao.savadata(person);

                }
                
                    break;
                case 2:{
                    System.out.println("ENTER ID");
                    int personId=sc.nextInt();
                    personDao.fetchbyid(personId);

                } 
                    break; 
                case 3:{
                    System.out.println("enter the id");
                    int personId=sc.nextInt();
                    System.out.println("enter the new phone number");
                    long phone=sc.nextLong();
                    Person person=new Person();
                    person.setMobNumber(phone);
                    personDao.updatePhone(personId,person);

                }  
                    break;
                case 4:{
                    System.out.println("Enter id which you want to delete");
                    personDao.delete(sc.nextInt());

                }
                break;
                case 5:{
                    System.out.println("Enter the name");
                    String name=sc.next();
                    personDao.fetchByName(name);

                }
                break;
            
                default:{
                    System.out.println("\4ENTER VALID CHOICE");
                }
                    break;
            }

        }
            
            break;
        case 2:{
            System.out.println("choose option \n1.FETCH DETAILS \n2.UPDATE DATA\n3.FETCH BY NAME");
            int num=sc.nextInt();
            switch (num) {
                case 1:{
                    System.out.println("Enter the id");
                    int panId=sc.nextInt();
                    pancardDao.fetchAadhar(panId);
                }
                    
                    break;
                case 2:{
                    System.out.println("Enter ID");
                    int panId=sc.nextInt();
                    System.out.println("Enter updated name");
                    String name=sc.next();
                    PanCard panCard=new PanCard();
                    panCard.setName(name);
                    pancardDao.updateName(panId,panCard);

                }
                break;
                case 3:{
                    System.out.println("Enter the name");
                    String name=sc.next();
                    pancardDao.fetchByName(name);

                }
                break;
                default:{
                    System.out.println("ENTER VALID CHOICE");
                }
                    break;
            }
        }
         break;

        default:{
            System.out.println("\4SELECT CORRECT OPTION");
        }
            break;
    }
}
}
