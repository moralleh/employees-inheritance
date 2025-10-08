package application;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import entities.Employee;
import entities.OutsourcedEmployee;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        List <Employee> employees = new ArrayList<>();

        System.out.print("Enter the number of employees: ");
        int n = sc.nextInt();
        sc.nextLine();
        String opcao;
        
        for(int i=1; i<=n; i++){
            System.out.print("\n==================================");
            System.out.printf("\nEmployee #%d", i);
            
            do{
                System.out.print("\nOutsourced (y/n)? ");
                opcao = sc.nextLine();
            } while(!opcao.equalsIgnoreCase("n") && !opcao.equalsIgnoreCase("y"));

            System.out.print("Name: ");
            String name = sc.nextLine();
            System.out.print("Hours: ");
            Integer hours = sc.nextInt();
            System.out.print("Value per hour: ");
            Double valuePerHour = sc.nextDouble();
            sc.nextLine();

            if(opcao.equalsIgnoreCase("y")){
                System.out.print("Additional change: ");
                Double addtionalChange = sc.nextDouble();
                sc.nextLine();
                Employee empOut = new OutsourcedEmployee(name,hours,valuePerHour,addtionalChange);
                employees.add(empOut);
            }else{
                Employee emp = new Employee(name,hours,valuePerHour);
                employees.add(emp);
            }
            System.out.print("==================================\n");
        }

        System.out.println("\n\nPayments");
        for (Employee employee : employees) {
            System.out.println(employee);
        }
        sc.close();
    }
}
