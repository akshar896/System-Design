package LLD.SOLID.Example1.BetterCode;

public class EmployeePerformanceReportGenerator {
    public void printPerformanceReport(Employee e){
        System.out.println("Performance report of employee :"+e.getEmployeeName());
    }
}
//this class is only responsible for printing performance report
