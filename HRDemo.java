
/**
 * The HRDemo class acts as the driver to tests the other classes Person, Employee, FullTime, & Adjunct.
 * @author Alan Wu, awu007@student.sdccd.edu
 * @since 12/5/2026
 * @version v1.0
 */
public class HRDemo
{
    public static void main(String[] args) 
    {
        FullTime fred = new FullTime("Flinstone, Fred", 2013, "BR-1", 75000.1234);
        Adjunct barney = new Adjunct("Rubble, Barney", 2014, "BR-2", 320, 60.55);
        
        FullTime wilma = new FullTime();
        wilma.setName("Flintstone, Wilma");
        wilma.setIdNum("BR-3");
        wilma.setHireYear(2016);
        wilma.setSalary(78123.2468);

        Employee betty = new Employee("Rubble, Betty", 2020, "BR-4");
        FullTime wilma2 = new FullTime("Slate, Wilma", 2016, "BR-3", 78123.2468);

        Person[] staff = {fred, barney, wilma, betty, wilma2};
        for (int i = 0; i < staff.length; i++) {
            System.out.println("\nEmployee" + (i + 1));
            System.out.println(staff[i]);
        }

        System.out.println("\nwilma and wilma2 are the same person: " + wilma.equals(wilma2));

        wilma.setName("Slate, Wilma");
        Person[] staff2 = {fred, barney, wilma, betty};
        for (int i = 0; i < staff2.length; i++) {
            System.out.println("\nEmployee" + (i + 1));
            System.out.println(staff2[i]);
        }
    }
}