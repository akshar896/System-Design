package LLD.SOLID.Example1.BetterCode;
//This class follows SRP
public class Employee {
    private int id;
    private String name;
    private String address;
    public Employee(int id,String name,String address){
        this.id=id;
        this.name=name;
        this.address=address;
    }
    public int getEmployeeId(){
        return id;
    }
    public String getEmployeeName(){
        return name;
    }
    public String getEmployeeAddress(){
        return address;
    }
    public void setEmployeeName(String name){
        this.name=name;
    }
    public void setEmployeeAddress(String address){
        this.address=address;
    }
}
//this class is now only resposible for basic employee data creation
//and fetching

//we have segregated the classes in a way such that there is one core 
//responsibility every class has,hence there is only reason to change 
//logic in a class. 
