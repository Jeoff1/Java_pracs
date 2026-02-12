/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package integrative_activity;
import java.util.Scanner;
import java.util.ArrayList;
/**
 *
 * @author Ricafort
 */
public class Integrative_Activity {
    private static ArrayList<Personel> personnelList = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);
    
    
private static void displayMenu(){
    System.out.println("Personnel Manager");
    System.out.println("1. Add a Teacher");
    System.out.println("2. Add an Admin Staff");
    System.out.println("3. Display all Personnel Info");
    System.out.println("4. Exit");
}

private static void addTeacher(){
    Scanner scanner = new Scanner(System.in);
    
    int id;
    String name;
    System.out.println("Adding a teacher:");
    
    System.out.println("Enter Teacher's ID: ");
        id = scanner.nextInt();
    
        scanner = new Scanner(System.in);
    System.out.print("Name of Personnel: ");
        name = (String)scanner.nextLine();
    
        scanner = new Scanner(System.in);
    System.out.print("Enter Base Salary: ");
        double salary = getDouble();
        
        System.out.print("Enter Subject Handled: ");
        String subject = scanner.nextLine();
        
        System.out.print("Enter Teaching Load (hours): ");
        int teachingLoad = getInt();
        
        Teacher teacher = new Teacher(id, name, salary, subject, teachingLoad);
        personnelList.add(teacher);
        
        System.out.println("Teacher added successfully");
}

private static void addAdminStaff() {
        System.out.println("ADD ADMIN STAFF");
        
        scanner = new Scanner(System.in);
        System.out.print("Enter AdminStaff ID: ");
        int id = scanner.nextInt();
        
        scanner = new Scanner(System.in);
        System.out.print("Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Base Salary: ");
        double salary = getDouble();
        
        System.out.print("Enter Department: ");
        String department = scanner.nextLine();
        
        System.out.print("Enter Overtime Hours: ");
        int overtimeHours = getInt();
        
        AdminStaff adminStaff = new AdminStaff(id, name, salary, department, overtimeHours);
        personnelList.add(adminStaff);
        
        System.out.println("\n✓ Admin Staff added successfully!");
    }
    
    private static double getDouble() {
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
    
    private static int getInt() {
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }
    
    private static void displayAllPersonnel() {
        if (personnelList.isEmpty()) {
            System.out.println("\nNo personnel records found!");
            return;
        }
        
        System.out.println("\nALL PERSONNEL INFORMATION");
        for (Personel person : personnelList) {
            person.displayInfo();
        }
        System.out.println(" ");
    }
    
    public static void main(String[] args) {
       int choice;
       
       do{
           displayMenu();
           System.out.println("Enter choice here: ");
           
           while(!scanner.hasNextInt()){
               System.out.print("Invalid! Enter a valid input here(1-4): ");
               scanner.next();
           }
           choice = scanner.nextInt();
           scanner.nextLine();
           
           switch (choice) {
                case 1:
                    addTeacher();
                    break;
                case 2:
                    addAdminStaff();
                    break;
                case 3:
                    displayAllPersonnel();
                    break;
                case 4:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("\nInvalid choice! Please select 1-4.");
            }
            
        } while (choice != 4);
        
        scanner.close();
    }
}
    
    
