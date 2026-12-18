
public class EmployeeSalary {
    public static void main(String[] args) {

        double basicPay = 30000;

        double hra = basicPay * 10 / 100;
        double da = basicPay * 15 / 100;

        double salary = basicPay + hra + da;

        System.out.println("Basic Pay = " + basicPay);
        System.out.println("HRA = " + hra);
        System.out.println("DA = " + da);
        System.out.println("Total Salary = " + salary);
    }
}
