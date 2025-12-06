package EmployeePayRollSystem;

import java.security.PrivateKey;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Scanner;

abstract class Employee{
    private String name;
    private int id;

   public Employee(String name,int id){
        this.name = name;
        this.id = id;
   }

    public String getName() {
        return name;
    }
    public int getId(){
        return id;
    }

     abstract double CalculateSalary();

    public void DisplayEmployee(){
        System.out.println("🙎‍♂️Name : " + name +" | "+ " 🪪ID : " + id+" | " + " 💸Salary : " + CalculateSalary());
    }

    public void GenerateSalarySlip(){

        System.out.println("\n====💰Salary Slip====");
        System.out.println("👨Employee Name : " + name);
        System.out.println("🆔Employee ID : " + id);
        System.out.println("💸Base Salary : " + CalculateSalary());
        System.out.println("=====================");
    }
}

class FullTimeEmployee extends Employee{
    private double MonthySalary;
    private double hours;
    private int Days;

    FullTimeEmployee(String name,int id,double MonthySalary,double hours,int Days){
        super(name, id);
        this.MonthySalary = MonthySalary;
        this.hours = hours;
        this.Days = Days;
    }

    @Override
    public double CalculateSalary() {
        return MonthySalary;
    }

    @Override
    public void GenerateSalarySlip() {

        System.out.println("\n====💰Salary Slip(Full-Time)====");
        System.out.println("👨Employee Name : " + getName());
        System.out.println("🆔Employee ID : " + getId());
        System.out.println("💰Monthly Salary : " + MonthySalary);
        System.out.println("⌚Working hours :" + hours);
        System.out.println("🌞Works Day's : "+ Days);
        System.out.println("💷Net Salary : " + CalculateSalary());
        System.out.println("===============================");
    }
}

class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double rateparhours;

    PartTimeEmployee(String name,int id,int hoursWorked,double rateparhours){
        super(name,id);
        this.hoursWorked = hoursWorked;
        this.rateparhours = rateparhours;
    }

    @Override
    public double CalculateSalary() {
        return hoursWorked * rateparhours;
    }

    @Override
    public void GenerateSalarySlip() {
        System.out.println("\n====Salary Slip (Part-Time)====");
        System.out.println("🙎‍♂️Employee Name : " +getName());
        System.out.println("🆔Employee ID : " + getId());
        System.out.println("⌛Hours Worked : " + hoursWorked);
        System.out.println("⌚RateParHours : " + rateparhours);
        System.out.println("💷Net Salary : " + CalculateSalary());
        System.out.println("=================================");

    }
}

class PayRoll{
    private final ArrayList<Employee> employeelist; // use ArrayList because Not use database (ArrayList are flexible)
    Scanner sc = new Scanner(System.in);


    PayRoll(){
        employeelist = new ArrayList<>();  //declare the ArrayList
    }

    //Adding The Employees
     void AddEmployee(){
        System.out.println("Add Employee : ");

        System.out.println("🙎‍♂️Enter The Employee Name : ");
        String name = sc.nextLine()
                ;

        //Check duplicate ID
        System.out.print("🪪Enter The Employee ID : ");
        int id = sc.nextInt();
        for(Employee e : employeelist){
            if(e.getId() == id){
                System.out.println("Error: Employee ID already exists!");
                return;
            }
        }

        //Two Type Of Employees
        System.out.println("1 .👨Full-Time Employee 2 .🙎‍♂️part-Time Employee");
        int type = sc.nextInt();

        Employee emp = null; // when Employees Is Null
        if(type == 1){          //Full-Time Employees
            System.out.print("💷Enter The Full-Time Employee MonthlySalary : ");
            double salary = sc.nextDouble();

            System.out.print("⌛Enter The Full-Time Employee MonthlyHours : ");
            double hours = sc.nextDouble();

            System.out.print("🌞Enter The Full-Time Employee MonthlyDay's : ");
            int days = sc.nextInt();

            emp = new FullTimeEmployee(name,id,salary, hours, days);

        } else if (type == 2) {     //Part-Time Employees
            System.out.print("⌚Enter The Part-Time Employee HoursWorked : ");
            int hoursworked= sc.nextInt();

            System.out.print("⌛Enter The Part-Time Employee RateParHours : ");
            double rate = sc.nextDouble();

            emp = new PartTimeEmployee(name,id,hoursworked,rate);

        } else  {
            System.out.println("❌Invalid Type ");
            return;
        }

        //Store in ArrayList(employesslist)
        employeelist.add(emp);
        logAction("Added Employee: " + name + " | ID: " + id);
        System.out.println("✅Employee Added Successfully : ");
    }

    //Deleting The Employees
    void DeleteEmployee(){

        System.out.print("🆔Enter Employee ID : ");
        int id = sc.nextInt();

        Employee DeleteEmployee = null;

        for(Employee employee : employeelist){
            if(employee.getId() == id){
                DeleteEmployee = employee;
                System.out.println("⚠️Employee deleted successfully❗");
                break;
            }
        }
        if(DeleteEmployee != null){
            employeelist.remove((DeleteEmployee));
        }
    }

     void SearchEmployee(){
        System.out.println("🆔Enter The Employee ID : ");
        int id = sc.nextInt();

        for(Employee e : employeelist){
            if(e.getId() == id){
                System.out.println("🆗Employee Found");
                e.DisplayEmployee();
                return;
            }
        }
        System.out.println("⚠️Employee Not Found");
    }

    void ViewEmployee(){

        if(employeelist.isEmpty()){
            System.out.print("⚠️Employes Are Not Found ");
            return;
        }

        System.out.println("\n Employes Details : ");
        for(Employee e : employeelist){
            e.DisplayEmployee();
        }
    }

     void GenerateSalarySlip(){
        System.out.println("🏦Enter Employee ID for Salary Slip :");
        int id = sc.nextInt();

        for (Employee e : employeelist) {
            if(e.getId() == id){
                e.GenerateSalarySlip();
                return;
            }
        }
        System.out.println("⚠️Employee Not Found");
    }

    // to get  current Date,Time
    private void logAction(String action){
        System.out.println("[" + LocalDateTime.now() + "] " + action);
    }
}


public  class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PayRoll p = new PayRoll();
        int choice;

            do{
                System.out.println("\n Payroll System Menu ");
                System.out.println("1 . Add Employees ");
                System.out.println("2 . view Employees ");
                System.out.println("3 . Delete Employees ");
                System.out.println("4 . Search Employee ");
                System.out.println("5 . Generate The Salary Slip");
                System.out.println("6 . Exit ");
                System.out.print("Enter Your Choice : ");
                 choice = sc.nextInt();

                 switch (choice){

                     case 1 -> p.AddEmployee();
                     case 2 -> p.ViewEmployee();
                     case 3 -> p.DeleteEmployee();
                     case 4 -> p.SearchEmployee();
                     case 5 -> p.GenerateSalarySlip();
                     case 6 -> System.out.println("🙏Exiting The Employee Payroll System ☺️ Thank you 🫂");
                     default -> System.out.println("❌Invalid Choice ! try Again");
                 }
            }  while (choice != 6);
            sc.close();
        }
    }

