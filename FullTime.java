
/**
 * The FullTime class extends from the Employee class, adding an annual salary.
 * @author Alan Wu, awu007@student.sdccd.edu
 * @since 12/5/2026
 * @version v1.0
 */
public class FullTime extends Employee
{
    private double salary;
    
    /** 
     * No arg constructor for objects of class FullTime
     */
    public FullTime() 
    {
        super();
        salary = 0.0;
    }

    /** 
     * Parameterized constructor for objects of class FullTime
     * @param name Employee's name
     * @param hireYear Year hired
     * @param idNum Employee's ID number
     * @param salary Annual salary 
     */
    public FullTime(String name, int hireYear, String idNum, double salary) 
    {
        super(name, hireYear, idNum);
        this.salary = salary;
    }

    /** 
     * Getter for salary
     * @return Annual salary 
     */
    public double getSalary() 
    {
        return salary;
    }

    /**
     * Setter for salary
     * @param salary New annual salary 
     */
    public void setSalary(double salary) {
        this.salary = salary;
    }

    /** 
     * Overrides toString to print out FullTime
     * @return Employee information and formatted salary 
     */
    @Override
    public String toString() {
        String output = super.toString() + String.format("\nSalary: $%,.2f", salary);
        return output;
    }
}