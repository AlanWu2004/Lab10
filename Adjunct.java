
/**
 * The Adjunct class extends from the Employee class, adding an hours worked and hourly rate.
 * @author Alan Wu, awu007@student.sdccd.edu
 * @since 12/5/2026
 * @version v1.0
 */
public class Adjunct extends Employee
{
    public double hours;
    public double hrRate;
    
    /** 
     * No arg constructor for objects of class Adjunct
     */
    public Adjunct() {
        super();
        hours = 0.0;
        hrRate = 0.0;
    }

    /** 
     * Parameterized constructor for objects of class Adjunct
     * @param name Employee's name
     * @param hireYear Year hired
     * @param idNum Employee's ID number
     * @param hours Paid hours
     * @param hrRate Hourly pay rate 
     */
    public Adjunct(String name, int hireYear, String idNum, double hours, double hrRate) 
    {
        super(name, hireYear, idNum);
        this.hours = hours;
        this.hrRate = hrRate;
    }

    /** 
     * Getter for hours
     * @return Hours worked
     */
    public double getHours() 
    {
        return hours;
    }

    /**
     * Setter for hours
     * @param hours New number of hours worked 
     */
    public void setHours(double hours) {
        this.hours = hours;
    }
    
    /** 
     * Getter for hourly rate
     * @return Hourly pay rate
     */
    public double getHrRate() 
    {
        return hrRate;
    }

    /**
     * Setter for hourly rate
     * @param hrRate New hourly pay rate
     */
    public void setHrRate(double hrRate) {
        this.hrRate = hrRate;
    }
    
    /** 
     * Computes salary based on hours * horly rate
     * @return Calculated salary 
     */
    public double getSalary() 
    {
        return hours * hrRate;
    }

    /** 
     * Returns employee information and formatted compensation details.
     * @return employee information, hours, hourly rate, and calculated salary
     */
    @Override
    public String toString() 
    {
        String output = super.toString()
                + "\nHours: " + hours
                + String.format(", Hourly Rate: $%,.2f", hrRate)
                + String.format(", Salary:  $%,.2f", getSalary());
        return output;
    }
}