public class EmployeeSalary {
    public static void main(String[] args) {

        String name = "Pallavi";
        double Salary = 25000;

        double Rent = Salary * 0.20;   // 20% HRA
        double Expenses = Salary * 0.10;    // 10% DA
        double totalSalary = Salary + Rent+ Expenses;

        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + Salary);
        System.out.println("Rent: " + Rent);
        System.out.println("Expenses: " + Expenses);
        System.out.println("Total Salary: " + totalSalary);
    }
}