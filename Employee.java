
/**
 * The Employee class represends an extension of a person, identified by ID number.
 * @author Alan Wu, awu007@student.sdccd.edu
 * @since 12/5/2026
 * @version v1.0
 */
public class Employee extends Person
{
    private int hireYear;
    private String idNum;

    /**
     * No arg constructor for objects of class Employee
     */
    public Employee()
    {
        super();
        hireYear = 0;
        idNum = "Onboarding";
    }
    
    /** 
     * Parameterized constructor for objects of class Employee
     * @param name Name of person
     * @param hireYear Year employee was hired
     * @param idNum Employee ID number
     */
    public Employee(String name, int hireYear, String idNum)
    {
        super(name);
        this.hireYear = hireYear;
        this.idNum = idNum;
    }

    /**
     * Overrides equal method to determine if 2 employes are the same based on matching idNums
     * @param o Argument passed in to see if it matches idNum
     * @return boolean true if idNums match
     */
    public boolean equals (Object o)
    {
        boolean isEqual = false;
        if (o != null && getClass()==o.getClass()){
            Employee copy = (Employee)o;
            if (idNum.equalsIgnoreCase(copy.idNum))
            isEqual = true;
        }
        return isEqual;
    }
    
    /** 
     * Number of service years based on hireYear
     * @return Difference between CURRENT_YEAR and hireYear 
     */
    public int getServiceYears() 
    {
        return CURRENT_YEAR - hireYear;
    }
    
    /** 
     * Getter for hireYear
     * @return The year hired
     */
    public int getHireYear()
    {
        return hireYear;
    }

    /** 
     * Setter for hireYear
     * @param hireYear the new hire year 
     */
    public void setHireYear(int hireYear) 
    {
        this.hireYear = hireYear;
    }

    /** 
     * Getter for idNum
     * @return Employee's idNum
     */
    public String getIdNum()
    {
        return idNum;
    }

    /** 
     * Setter for idNum
     * @param idNum the new idNum
     */
    public void setIdNum(String idNum) 
    {
        this.idNum = idNum;
    }
    
    /** 
     * Overrides toString to print out Employee
     * @return Employee's name, ID, hire year, & service years 
     */
    @Override
    public String toString() {
        String output = super.toString()
        + "\nID Number: " + idNum
        + "\nYear Hired: " + hireYear
        + ", Years Of Service: " + getServiceYears();
        return output;
    }
}