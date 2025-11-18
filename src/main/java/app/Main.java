package app;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Employees e1 = new Employees
                ("Kasper", LocalDate.of(2000, 05, 10), "accountant", 45000);
        Employees e2 = new Employees
                ("Maria", LocalDate.of(1998, 3, 22), "HR", 38000);
        Employees e3 = new Employees
                ("Jonas", LocalDate.of(1995, 11, 5), "IT", 50000);
        Employees e4 = new Employees
                ("Amina", LocalDate.of(1992, 7, 30), "Marketing", 42000);
        Employees e5 = new Employees
                ("Ali", LocalDate.of(1989, 1, 15), "Sales", 47000);

        List<Employees> employeesList = Arrays.asList(e1, e2, e3, e4, e5);
        Optional<Employees> highestSalary = employeesList.stream()
                .max(Comparator.comparingDouble(Employees::getSalary));
        System.out.println(highestSalary);

        Map<String,Long> countByDepartment = employeesList.stream().collect(Collectors.groupingBy(Employees::getDepartment,Collectors.counting()));
        countByDepartment.forEach((dept, count) -> {
            System.out.println(dept + ": " + count);

        });

        int treshold = 46000;
      List<Employees>filteredEmployess = employeesList.stream().filter(employees -> employees.getSalary()>treshold).collect(Collectors.toList());
      filteredEmployess.forEach(employees -> System.out.println(employees.getSalary()));

         List<Employees> age =  employeesList.stream().sorted(Comparator.comparing(Employees::getBirthDate)).limit(3).collect(Collectors.toList());
          age.forEach(employees -> System.out.println(employees.getName() + " " +  employees.getBirthDate()));
    }

}