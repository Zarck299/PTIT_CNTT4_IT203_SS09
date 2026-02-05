package Bai5;
import java.util.ArrayList;
import java.util.List;

abstract class Employee {
    protected String name;

    public Employee(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
    public abstract double calculateSalary();
}
class OfficeEmployee extends Employee {
    private double baseSalary;

    public OfficeEmployee(String name, double baseSalary) {
        super(name);
        this.baseSalary = baseSalary;
    }

    @Override
    public double calculateSalary() {
        return baseSalary;
    }
}
class ProductionEmployee extends Employee {
    private int numOfProducts;
    private double price;

    public ProductionEmployee(String name, int numOfProducts, double price) {
        super(name);
        this.numOfProducts = numOfProducts;
        this.price = price;
    }

    @Override
    public double calculateSalary() {
        return numOfProducts * price;
    }

    public int getNumOfProducts() {
        return numOfProducts;
    }

    public double getPrice() {
        return price;
    }
}
public class Main {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>();
        employees.add(new OfficeEmployee("Nguyen Van A", 10_000_000));
        employees.add(new ProductionEmployee("Tran Thi B", 300, 20_000));
        employees.add(new ProductionEmployee("Le Van C", 150, 30_000));
        double totalSalary = 0;
        System.out.println("Danh sách lương nhân viên:");
        int i = 1;
        for (Employee e : employees) {
            double salary = e.calculateSalary();
            totalSalary += salary;
            if (e instanceof OfficeEmployee) {
                System.out.println(i + ". " + e.getName() + " (Office) - Lương: " + (long) salary);
            } else if (e instanceof ProductionEmployee) {
                ProductionEmployee p = (ProductionEmployee) e;
                System.out.println(i + ". " + e.getName() + " (Production) - Lương: "
                        + (long) salary + " (" + p.getNumOfProducts()
                        + " sản phẩm * " + (long) p.getPrice() + ")");
            }
            i++;
        }
        System.out.println("\n=> TỔNG LƯƠNG CÔNG TY: " + (long) totalSalary);
    }
}