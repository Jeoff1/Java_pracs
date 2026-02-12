/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrative_activity;

/**
 *
 * @author PC
 */
public class Teacher extends Personel {
    private String subjectHandled;
    private int teachingLoad;
    
    
    public Teacher(int personnelID, String name, double salary, String subjectHandled, int teachingLoad){
        super(personnelID, name, salary);
        this.subjectHandled = subjectHandled;
        this.teachingLoad = teachingLoad;
    }
    
    public String getSubjectHandled(){
        return subjectHandled;
    }
    
    public int getTeachingLoad(){
        return teachingLoad;
    }
    
    public void setSubjectHandled(String subjectHandled){
        this.subjectHandled = subjectHandled;
    }
    
    public void setTeachingLoad(int teachingLoad){
        this.teachingLoad = teachingLoad;
    }
    
    public double bonusCompute(){
        if(teachingLoad > 24){
            int excessHours = teachingLoad - 24;
            return excessHours * 250;
        }
        return 0;
    }
    
    public void displayInfo(){
        System.out.println("Teacher's Information:");
        super.displayInfo();
        System.out.println("Teacher's ID: " + getPersonnelID());
        System.out.println("Teacher's Name: " + getName());
        System.out.println("Handled subjects: " + subjectHandled);
        System.out.println("Teaching Load: " + teachingLoad + "hrs");
        double bonus = bonusCompute();
        System.out.println("Bonus: " + bonus);
        System.out.println("Total Salary: " + (getSalary() + bonus));
    }
}
