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

public class Procedure {
	  // Fields
    private String procedureName,procedureDate,practitionerName;
    private double charge;

    // No-arg constructor
    public Procedure() {}

    // Constructor with procedure name and date
    public Procedure(String procedureName, String procedureDate) {
        this.procedureName = procedureName;
        this.procedureDate = procedureDate;
    }

    // Constructor with all attributes
    public Procedure(String procedureName, String date,
                     String practitioner, double charge) {
        this.procedureName = procedureName;
        procedureDate = date;
        practitionerName = practitioner;
        this.charge = charge;
    }

    // Accessors and mutators
    public String getProcedureName() { 
    	return procedureName; }
    public void setProcedureName(String procedure) {
    	procedureName = procedure;
    	}

    public String getProcedureDate() { 
    	return procedureDate;
    	}
    public void setProcedureDate(String procedureDate) { 
    	this.procedureDate = procedureDate; 
    	}

    public String getPractitionerName() 
    { return practitionerName; }
    public void setPractitionerName(String practitioner) {
    	practitionerName = practitioner; 
    	}

    public double getCharge() 
    { return charge; 
    }
    public void setCharge(double charges) { 
    	charge = charges;
    	}

    // toString
    public String toString() {
        return "\tProcedure: " + procedureName +
               "\n\tProcedureDate=" + procedureDate +
               "\n\tPractitioner=" + practitionerName +
               "\n\tCharge=" + String.format("%,.2f", charge)+"\n";
    }
}
