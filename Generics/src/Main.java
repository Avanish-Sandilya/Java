import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Main{
    static void main() {
        List<Employee> employees = new ArrayList<>();

        employees.add(new Employee("Alice", 101, 60000, "Engineering"));
        employees.add(new Employee("Mike", 102, 85000, "Engineering"));
        employees.add(new Employee("John", 103, 75000, "Sales"));
        employees.add(new Employee("Sarah", 104, 95000, "Management"));
        employees.add(new Employee("David", 105, 50000, "Sales"));

//        Predicate<Employee> checkSalary = employee->employee.getSalary()>70000;
//
//        List<Employee> salary_above_seventy = employees.stream().filter(checkSalary).toList();
//
//        salary_above_seventy.forEach(employee -> System.out.println(employee.getName()+" : "+employee.getSalary()));
//        System.out.println("-----------------");
//
//        Function<Employee,String> names = employee -> employee.getName().toUpperCase();
//        List<String> employee_names = employees.stream().map(names).toList();
//        employee_names.forEach(System.out::println);
//        System.out.println("---------------------");
//        Consumer<Employee> allEmployees = employee -> System.out.println(employee.getName()+" : "+employee.getDepartment());
//        System.out.println("-----------------");
//
//        Supplier<Employee> new_employee=()->new Employee("Rahul",106,65000,"Engineering");
//
//        var newEmployee=new_employee.get();
//
//        employees.forEach(employee -> {
//            if(checkSalary.test(employee)){
//                allEmployees.accept(employee);
//            }
//        });

//        List<String> upperCaseNames=employees.stream().map(employee -> employee.getName().toUpperCase()).toList();
//        upperCaseNames.forEach(System.out::println);
//        System.out.println("------------");
//        List<Employee> salesEmployee=employees.stream().filter(employee -> employee.getDepartment().equals("Sales")).toList();
//        salesEmployee.forEach(employee -> System.out.println(employee.getName()));
//        System.out.println("-------------");
//        List<Employee> highest_paid = employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(1).toList();
//        Optional<Employee> employee_highest = employees.stream().max(Comparator.comparingDouble(Employee::getSalary));
//        System.out.println(highest_paid.getFirst().getName());
//        System.out.println("--------------");
//        OptionalDouble average_salary=employees.stream().mapToDouble(Employee::getSalary).average();
//        System.out.println(average_salary);
//        System.out.println("---------------");
//        List<String> distinct_depts=employees.stream().map(Employee::getDepartment).sorted().distinct().toList();
//        distinct_depts.forEach(System.out::println);
//        System.out.println("---------------");
//        List<String> two_highest_paid =employees.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).limit(2).map(Employee::getName).toList();
//        two_highest_paid.forEach(System.out::println);

        Map<String,List<Employee>> employeesByDept=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment));
//        for (Map.Entry<String,List<Employee>>entry:employeesByDept.entrySet()){
//            System.out.print(entry.getKey()+"->"+entry.getValue().stream().map(Employee::getName).toList());
//            System.out.println("");
//        }
        employeesByDept.forEach((key,value)-> System.out.println(key+"->"+value.stream().map(Employee::getName).toList()));

        System.out.println("---------------");

        Map<String,Long> countByDept=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
        countByDept.forEach((key,value)-> System.out.println(key+"->"+value));

        System.out.println("---------------");

        Map<String,Double> averageSalaryByDepartment=employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.averagingDouble(Employee::getSalary)));
        averageSalaryByDepartment.forEach((key,value)-> System.out.println(key+"->"+value));

        System.out.println("---------------");

        Map<String,Double> salaryTotalByDepartment = employees.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.summingDouble(Employee::getSalary)));
        salaryTotalByDepartment.forEach((key,value)-> System.out.println(key+"->"+value));

        System.out.println("----------------");

        Map<Integer,String> collectedById = employees.stream().collect(Collectors.toMap(Employee::getEmployeeId,Employee::getName,(existing
                ,replacement)->existing,TreeMap::new));
        collectedById.forEach((key,value)-> System.out.println(key+"->"+value));

        System.out.println("----------------");

        Map<Integer,Double> salaryAndId = employees.stream().collect(Collectors.toMap(Employee::getEmployeeId,Employee::getSalary));
        salaryAndId.forEach((Key,value)-> System.out.println(Key+"->"+value));

        System.out.println("----------------");

        Map<String,String> treeMap=employees.stream().collect(Collectors.
                toMap(emp->String.valueOf(emp.getEmployeeId()),Employee::getName,(existing,replacement)->existing,TreeMap::new));
        treeMap.forEach((key,value)-> System.out.println(key+"->"+value));

        System.out.println("-----------------");

        Optional<Employee> optionalEmployee = employees.stream().filter(employee -> employee.getEmployeeId()==103).findFirst();

        optionalEmployee.ifPresent(employee -> System.out.println(employee.getName()));

        String name=optionalEmployee.map(Employee::getName).orElseGet(()->"Employee not found");
        System.out.println(name);

        Optional<Employee> employeeById=employees.stream().filter(employee -> employee.getEmployeeId()==101).findFirst();
        String nameOfEmployee = employeeById.map(Employee::getName).orElseThrow(()->new RuntimeException("Employee not found"));

        Employee checkSalary=employeeById.filter(employee -> employee.getSalary()>70000).orElseThrow(()->new RuntimeException("Not found"));
    }

    public static Employee getEmployeeById(int id,List<Employee>employees){
        if (id<=0){
            throw new IllegalArgumentException("Id cant be 0 or less");
        }

        return employees.stream().filter(employee1 ->
                employee1.getEmployeeId()==id).findFirst().orElseThrow(()->new EmployeeNotFoundException("Employee not found"));

    }
}