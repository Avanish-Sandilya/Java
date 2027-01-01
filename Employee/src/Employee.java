
class Employee{
    private String name;
    private int employeeId;
    private double salary;

    public Employee(String name,int employeeId,double salary){
        this.name=name;
        this.employeeId=employeeId;
        this.salary=salary;
    }

    public double getAnnualSalary(){
        return salary*12;
    }

    public void displayDetails(){
        System.out.print("Employee:"+name+"\nEmployee ID:"+employeeId+"\n");
    }
}
