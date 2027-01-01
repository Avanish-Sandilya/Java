//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
ArrayList<Employee> employees=new ArrayList<>();
employees.add(new Employee("Alice",101,60000));
employees.add(new Employee("Mike",102,70000));
employees.add(new Employee("John",103,80000));

HashMap<Integer,Double> salaries = new HashMap<>();

employees.forEach(employee -> salaries.put(employee.getEmployeeId(),employee.getAnnualSalary()));

HashSet<String> depts = new HashSet<>();
depts.add("Engineering");
depts.add("Engineering");
depts.add("Sales");
depts.add("Management");

employees.forEach(employee -> System.out.println(employee.getName()+" : "+employee.getSalary()));

    System.out.println(depts.contains("Engineering"));

    for(Map.Entry<Integer,Double>entry:salaries.entrySet()){
        System.out.println(entry.getKey()+" : "+entry.getValue());
    }

}
