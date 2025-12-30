package com.mashreq.payrollmanagement.util;

import java.util.*;
import java.util.stream.Collectors;

public class Example {
    public static void main(String[] args) {
        List<Employee> empList = List.of(
                new Employee(1, "A", "DEV", 50000),
                new Employee(2, "B", "TESTERS", 20000),
                new Employee(1, "C", "TESTERS", 40000),
                new Employee(1, "D", "DEV", 30000),
                new Employee(1, "E", "BA", 10000),
                new Employee(1, "F", "BA", 40000));


        ///////////////////Rough
      Map<String, Long> eCount = empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
     long tCount =  empList.stream().filter(e->e.getDepartment().equals("TESTERS")).count();
     empList.stream().filter(e->e.getDepartment().equals("TESTERS")).mapToLong(Employee::getSalary).sum();
     empList.stream().mapToLong(Employee::getSalary).sum();
     empList.stream().mapToLong(Employee::getSalary).max().getAsLong();
     empList.stream().max(Comparator.comparingDouble(Employee::getSalary)).get();
        ////////////////

        // Question 1.  Find the number of students in each department
        Map<String, Long> departmentCount =   empList.stream().collect(Collectors.groupingBy(Employee::getDepartment,Collectors.counting()));
        System.out.println("Question 1  --> " +departmentCount);
        departmentCount.forEach((k,v)->System.out.println(k + "-" + v));
        System.out.println("--------------------------------------------------");

        // Question 2. find the count of Testers in the list
        long countTesters = empList.stream().filter(e->e.getDepartment().equals("TESTERS")).count();
        System.out.println("Question 2. --> " + countTesters);
        System.out.println("--------------------------------------------------");

        // Question 3. sum of BA Salary
        long sumOfBASalary =  empList.stream().filter(e->e.getDepartment().equals("BA")).mapToLong(Employee::getSalary).sum();
        System.out.println("Question 3. --> " + sumOfBASalary);
        System.out.println("--------------------------------------------------");

        // Question 4. sum of All Salary
        long sumOfAllSalary = empList.stream().mapToLong(Employee::getSalary).sum();
        System.out.println("Question 4. --> " + sumOfAllSalary);
        System.out.println("--------------------------------------------------");

        // Question 5. Max of All Salary
        long maxSalary = empList.stream().mapToLong(Employee::getSalary).max().getAsLong();
        System.out.println("Question 5. --> " + maxSalary);
        System.out.println("--------------------------------------------------");

        // Question 6.  Find employee Name with max salary
       Employee empNameWithMaxSalary =  empList.stream().max(Comparator.comparingDouble(Employee::getSalary)).get();
       System.out.println("Question 6. --> " + empNameWithMaxSalary.getName() + "-" + empNameWithMaxSalary.getSalary());
       System.out.println("--------------------------------------------------");

        // Question 7.  sort by department in ascending order and print only department names
        System.out.println("Question 7----");
        empList.stream().sorted(Comparator.comparing(Employee::getDepartment)).map(e->e.getDepartment()).forEach(i->System.out.println(i));
        System.out.println("--------------------------------------------------");

        // Question 8.  sort by salary in ascending order
        System.out.println("Question 8----");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary)).forEach(i->System.out.println(i));
        System.out.println("--------------------------------------------------");

        // Question 9.  sort by salary in ascending order, if same salary then sort by department
        System.out.println("Question 9----");
        empList.stream().sorted(Comparator.comparing(Employee::getSalary).thenComparing(Employee::getDepartment)).forEach(System.out::println);
        System.out.println("--------------------------------------------------");

        // Question 10.  find the name who has max salary
        String name =  empList.stream().max(Comparator.comparing(Employee::getSalary)).get().getName();
        System.out.println("Question 10----" + name);
        System.out.println("--------------------------------------------------");

        ////////////////////////////////////////////////////////////////////////////////
        // Print values of a Map
       /* Map<String, String> map = new HashMap<>();
        map.put("A", "ABC");
        map.put("B", "BCD");
        map.put("C", "CDE");
        for(Map.Entry<String, String> entry : map.entrySet()){
            System.out.println(entry.getKey() + "::" + entry.getValue());
        }
        map.forEach((k,v)->System.out.println(k + "-"+ v));*/
    }

}
