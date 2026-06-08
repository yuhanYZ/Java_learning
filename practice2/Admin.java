package practice2;
class Admin extends Employee {
    private double salary;

    public Admin(double salary) {
        this.salary = salary;
    }

    @Override
    public double earning() {
        return salary;
    }
}