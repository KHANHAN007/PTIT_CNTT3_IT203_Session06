public class Employee {
    private String id;
    private String name;
    private double salary;

    // Constructor không tham số
    public Employee() {
        this.id = "Null";
        this.name = "Null";
        this.salary = 0;
    }

    // Constructor có mã và tên
    public Employee(String id, String name) {
        this.id = id;
        this.name = name;
        this.salary = 0;
    }

    // 3️Constructor đầy đủ mã, tên, lương
    public Employee(String id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public void displayInfo() {
        System.out.println("Mã NV: " + id);
        System.out.println("Tên NV: " + name);
        System.out.println("Lương: " + salary);
        System.out.println("------------------");
    }

    static void main() {
        Employee e1 = new Employee();
        Employee e2 = new Employee("E01", "Nguyễn An");
        Employee e3 = new Employee("E02", "Trần Bình", 15000000);
        e1.displayInfo();
        e2.displayInfo();
        e3.displayInfo();
    }
}
