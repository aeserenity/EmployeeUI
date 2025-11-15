public abstract class Employee {
    private String firstName;
    private String lastName;
    private int age;
    private String department;

    public Employee() { }

    public Employee(String firstName, String lastName, int age, String department) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.department = department;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public abstract double calculatePay();

    public void displayInformation() {
        System.out.println(this);
    }

    @Override
    public abstract String toString();
}

class FullTimeEmployee extends Employee {
    private double salary = 50000.0;

    public FullTimeEmployee() { super(); }

    public FullTimeEmployee(String firstName, String lastName, int age, String department) {
        super(firstName, lastName, age, department);
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    @Override
    public double calculatePay() { return salary; }

    @Override
    public String toString() {
        return String.format("Full-time: %s %s, age %d, dept: %s, salary=%.2f",
                getFirstName(), getLastName(), getAge(), getDepartment(), salary);
    }
}

class PartTimeEmployee extends Employee {
    private double hoursWorked;
    private double ratePerHour;

    public PartTimeEmployee() { super(); }

    public PartTimeEmployee(String firstName, String lastName, int age, String department,
                            double hoursWorked, double ratePerHour) {
        super(firstName, lastName, age, department);
        this.hoursWorked = hoursWorked;
        this.ratePerHour = ratePerHour;
    }

    public double getHoursWorked() { return hoursWorked; }
    public void setHoursWorked(double hoursWorked) { this.hoursWorked = hoursWorked; }

    public double getRatePerHour() { return ratePerHour; }
    public void setRatePerHour(double ratePerHour) { this.ratePerHour = ratePerHour; }

    @Override
    public double calculatePay() { return hoursWorked * ratePerHour; }

    @Override
    public String toString() {
        return String.format("Part-time: %s %s, age %d, dept: %s, hours=%.2f, rate=%.2f, pay=%.2f",
                getFirstName(), getLastName(), getAge(), getDepartment(), hoursWorked, ratePerHour, calculatePay());
    }
}

