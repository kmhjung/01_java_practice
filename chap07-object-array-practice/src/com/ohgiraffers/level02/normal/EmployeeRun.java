package com.ohgiraffers.level02.normal;

public class EmployeeRun {

    public static void main(String[] args) {

        Employee[] employees = new Employee[3];
        int salarySum = 0;
        int salaryAvg = 0;

        employees[0] = new Employee("직원1", 3000);
        employees[1] = new Employee("직원2", 4000);
        employees[2] = new Employee("직원3", 5000);

        for (int i = 0; i < employees.length; i++) {
            salarySum += employees[i].getSalary();
        }

        salaryAvg = salarySum / employees.length;

        System.out.println("평균 급여 : " + salaryAvg);

    }

}
