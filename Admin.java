public class Admin extends Employee {
    private String skills;
    private double salary;

    public Admin(int number,String name,String address,String skills, double salary){
        super(number,name,address);
        this.skills = skills;
        this.salary = salary;
    }
    @Override
    public String toString(){
        return super.toString() +
        "\nSkills: "+ skills +
        "\nSalary: "+ salary;
    }
}
