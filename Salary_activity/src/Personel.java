/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrative_activity;

/**
 *
 * @author PC
 */
public class Personel {
    private int personnelID;
    private String name;
    private double salary;
        
public Personel(int personnelID, String name, double salary){
    this.personnelID = personnelID;
    this.name = name;
    this.salary = salary;
}
   //gets 
public int getPersonnelID(){
    return personnelID;
}

public String getName(){
    return name;
}

public double getSalary(){
    return salary;
}

  //sets
public void setPersonnelID(int personnelID){
    this.personnelID = personnelID;
}

public void setName(String name){
    this.name = name;
}

public void setSalary(double salary){
    this.salary = salary;
}

public void displayInfo(){
    System.out.println("Personnel ID: " + personnelID);
    System.out.println("Name: " + name);
    System.out.println("Salary: " + salary);
}
}
