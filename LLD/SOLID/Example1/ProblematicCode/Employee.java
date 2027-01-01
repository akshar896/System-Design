package LLD.SOLID.Example1.ProblematicCode;

public class Employee {
    private int id;
    private String name;
    private String address;
    public Employee(int id,String name,String address){
        this.id=id;
        this.name=name;
        this.address=address;
    }
    public void printPerformanceReport(){
        //Code to print the performance report
        System.out.println("Performance report of employee"+name);
    }
    public double computeSalary(){
        //Code to compute salary
        return 1000.0;
    }
    public void updateEmployeeData(){
        //code to update the employee data
        System.out.println("Employee data updated successfully");
    }
    public void fetchEmployeeData(){
        //code to update the employee data
        System.out.println("Employee data fetched successfully");
    }
}

//Say if the requirement changes, we might need to update the computeSalary function

//If data storage requirement(earlier in excel file, now might have some 
// new method to store the data) changes, we might need to update the 
// updateEmployeeData function

//If the report format changes we might need to change the printPerformanceReport
//function

//Because the above class is trying to do too many things which gives too 
// many reasons to update the code present in the class.This violates the Single
//responsibility purpose

//Single Responsibility Purpose states that, there should be one and only one reson
//to change a piece of code.