
/**
 * The Person class acts as the baseline, being a person w/ a name.
 * @author Alan Wu, awu007@student.sdccd.edu
 * @since 12/5/2026
 * @version v1.0
 */
public class Person
{
    private String name;
    public static final int CURRENT_YEAR = 2026;

    /**
     * Default constructor w/out a given name
     */
    public Person()
    {
        name = ("No name yet");
    }
    
    /**
     * Creates a person w/ a given name.
     * @param name initial name
     */
    public Person(String name) {
        this.name = name;
    }

    /** 
     * Setter for name
     * @param name Sets name of person
     */
    public void setName(String name) {
        this.name = name;
    }

    /** 
     * Getter for name
     * @return The person's name
     */
    public String getName() {
        return name;
    }

    /** 
     * Person toString
     * @return Name in formatted form
     */
    @Override
    public String toString() {
        String output = "Name: " + name;
        return output;
    }
}