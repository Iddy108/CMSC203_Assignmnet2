/*
 * Class: CMSC203 
 * Instructor: Farnaz Eivazi  
 * Description: (Give a brief description for each Class)
 * Due: 09/29/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Samriddhi Agrawal
*/
import java.util.Scanner;

public class PatientDriverApp {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String first, middle, last, street, city, state, zip;
        String phone, emergencyName, emergencyPhone;
        
        // Get patient info
        System.out.println("Enter Patient First Name: ");
        first = input.nextLine();
        System.out.println("Enter Patient Middle Name: ");
        middle = input.nextLine();
        System.out.println("Enter Patient Last Name: ");
        last = input.nextLine();
        System.out.println("Enter Street Address: ");
        street = input.nextLine();
        System.out.println("Enter City: ");
        city = input.nextLine();
        System.out.println("Enter State: ");
        state = input.nextLine();
        System.out.println("Enter Zip Code: ");
        zip = input.nextLine();
        System.out.println("Enter Phone Number (###-###-####): ");
        phone = input.nextLine();
        System.out.println("Enter Emergency Contact Name: ");
        emergencyName = input.nextLine();
        System.out.println("Enter Emergency Contact Phone: ");
        emergencyPhone = input.nextLine();

        // Patient object
        Patient patient = new Patient(first, middle, last, street, city, state, zip, phone, emergencyName, emergencyPhone);

        // three procedures (different constructors)
        Procedure p1 = new Procedure();  // no-arg, then set values
        p1.setProcedureName("Physical Exam");
        p1.setProcedureDate("07/20/2019");
        p1.setPractitionerName("Dr. Irvine");
        p1.setCharge(3250.00);

        Procedure p2 = new Procedure("X-ray", "07/20/2019"); // constructor with 2 params
        p2.setPractitionerName("Dr. Jamison");
        p2.setCharge(5500.43);

        Procedure p3 = new Procedure("Blood Test", "07/20/2019", "Dr. Smith", 1400.75); // all params

        // Display patient info
        displayPatient(patient);

        // Display procedures
        displayProcedure(p1);
        displayProcedure(p2);
        displayProcedure(p3);

        // Calculate total
        double total = calculateTotalCharges(p1, p2, p3);
        System.out.println("Total Charges: $" + String.format("%,.2f", total));

        System.out.println("Student Name: Samriddhi Agrawal");
        System.out.println("MC#: M21192650");
        System.out.println("Due Date: 09/29/2025");

        input.close();
    }

    // Display methods
    public static void displayPatient(Patient p) {
        System.out.println("\n" + p.toString());
    }

    public static void displayProcedure(Procedure proc) {
        System.out.println(proc.toString());
    }

    // Total charges
    public static double calculateTotalCharges(Procedure p1, Procedure p2, Procedure p3) {
        return p1.getCharge() + p2.getCharge() + p3.getCharge();
    }
    
}
