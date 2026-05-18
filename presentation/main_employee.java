package presentation;

import model.BonusEligible;
import model.Employee;
import model.FullTimeEmployee;
import model.PartTimeEmployee;

public class main_employee {
    static void main() {
        Employee[] employee = new Employee[2];
        employee[0] = new FullTimeEmployee(1,"Lam Tran The Hien",5000000);
        employee[1] = new PartTimeEmployee(2,"Nguyen Van Cong", 50, 25000);
        for(Employee e: employee){
            e.showInfo();
            System.out.println("Salary: " + e.calculateSalary());
            if(e instanceof BonusEligible){
                System.out.println("Bonus Eligible: " + ((BonusEligible) e).calculateBonus());
            }
        }
    }
}
