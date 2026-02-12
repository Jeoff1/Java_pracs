/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package integrative_activity;

/**
 *
 * @author PC
 */
public class AdminStaff extends Personel {
    private String department;
    private int overtimeHours;
    
    public AdminStaff(int personnelID, String name, double salary, String department, int overtimeHours){
        super(personnelID, name, salary);
        this.department = department;
        this.overtimeHours = overtimeHours;
    }
    
    public String getDepartment(){
        return department;
    }
    
    public int getOvertimeHours(){
        return overtimeHours;
    }
    
    public void setDepartment(String department){
        this.department = department;
    }
    
    public void setOvertimeHours(int overtimeHours){
        this.overtimeHours = overtimeHours;
    }
    
    public double OvertimePayCompute(){
        return overtimeHours * 200;
    }
    
    public void displayInfo(){
        System.out.println("AdminStaff's Information:");
        super.displayInfo();
        System.out.println("AdminStaff ID: " + getPersonnelID());
        System.out.println("AdminStaff Name: " + getName());
        System.out.println("Department: " + department);
        System.out.println("Overtime Hours: " + overtimeHours + "hrs");
        double overtimePay = OvertimePayCompute();
        System.out.println("Overtime Pay: " + overtimePay);
        System.out.println("Total Salary: " + (getSalary() + overtimePay));
    }
}
