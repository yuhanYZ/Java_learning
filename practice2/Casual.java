package practice2;
class Casual extends Employee {
    private double hourlyRate;
    private double hours;

    public Casual(double hourlyRate, double hours) {
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    @Override
    public double earning() {
        return hourlyRate * hours;
    }
}
