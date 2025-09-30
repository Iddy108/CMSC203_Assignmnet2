/*
 * Class: CMSC203 
 * Instructor: Farnaz Eivazi  
 * Description: Represents a patient with personal and contact information.
 *              Provides constructors for creating a patient with just a name 
 *              or with all details.
 * Due: 09/29/2025
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming 
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Samriddhi Agrawal
 @author Samriddhi Agrawal
*/

public class Patient {
    // Fields
    private String firstName, middleName, lastName;
    private String streetAddress, city, state, zipCode;
    private String phoneNumber, emergencyContactName, emergencyContactPhone;
   
    /**
     * No-arg constructor. Creates an empty Patient object.
     */
    public Patient() {}

    /**
     * Constructor with only name fields.
     * @param firstName Patient's first name
     * @param middleName Patient's middle name
     * @param lastName Patient's last name
     */
    public Patient(String firstName, String middleName, String lastName) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
    }

    /**
     * Constructor with all patient details.
     * @param firstName Patient's first name
     * @param middleName Patient's middle name
     * @param lastName Patient's last name
     * @param streetAddress Street address
     * @param city City
     * @param state State
     * @param zipCode Zip code
     * @param phoneNumber Phone number
     * @param emergencyContactName Emergency contact name
     * @param emergencyContactPhone Emergency contact phone
     */    public Patient(String firstName, String middleName, String lastName,
                   String streetAddress, String city, String state, String zipCode,
                   String phoneNumber, String emergencyContactName, String emergencyContactPhone) {
        this.firstName = firstName;
        this.middleName = middleName;
        this.lastName = lastName;
        this.streetAddress = streetAddress;
        this.city = city;
        this.state = state;
        this.zipCode = zipCode;
        this.phoneNumber = phoneNumber;
        this.emergencyContactName = emergencyContactName;
        this.emergencyContactPhone = emergencyContactPhone;
    }

    // Accessors and mutators
     
     /** @return Patient's first name */
    public String getFirstName() { 
    	return firstName; 
    	}
    /** @param firstName Sets the patient's first name */
    public void setFirstName(String firstName) { 
    	this.firstName = firstName; 
    	}

    /** @return Patient's middle name */
    public String getMiddleName() {
    	return middleName; 
    }
    /** @param middleName Sets the patient's middle name */
    public void setMiddleName(String middleName) {
    	this.middleName = middleName; 
    	}

    /** @return Patient's last name */

    public String getLastName() { 
    	return lastName; 
    	}
    /** @param lastName Sets the patient's last name */
    public void setLastName(String lastName) { 
    	this.lastName = lastName; 
    	}

    /** @return Patient's street address */

    public String getStreetAddress() { 
    	return streetAddress; 
    	}
    /** @param streetAddress Sets the street address */
    public void setStreetAddress(String streetAddress) { 
    	this.streetAddress = streetAddress; 
    	}

    /** @return Patient's city */
    public String getCity() { 
    	return city; 
    	}
    /** @param city Sets the city */
    public void setCity(String city) {
    	this.city = city; 
    	}

    /** @return Patient's state */
    public String getState() {
    	return state; 
    	}
    /** @param state Sets the state */
    public void setState(String state) { 
    	this.state = state; 
    	}

    /** @return Patient's zip code */
    public String getZipCode() { 
    	return zipCode; }
    /** @param zipCode Sets the zip code */
    public void setZipCode(String zipCode) { 
    	this.zipCode = zipCode; 
    	}

    /** @return Patient's phone number */
    public String getPhoneNumber() {
    	return phoneNumber; 
    	}
    /** @param phoneNumber Sets the phone number */
    public void setPhoneNumber(String phoneNumber) {
    	this.phoneNumber = phoneNumber; 
    	}

    /** @return Emergency contact name */
    public String getEmergencyContactName() { 
    	return emergencyContactName; 
    	}
    /** @param emergencyContactName Sets the emergency contact name */
    public void setEmergencyContactName(String emergencyContactName) { this.emergencyContactName = emergencyContactName; }

    /** @return Emergency contact phone */
    public String getEmergencyContactPhone() 
    { return emergencyContactPhone;
    }
    /** @param emergencyContactPhone Sets the emergency contact phone */
    public void setEmergencyContactPhone(String emergencyContactPhone) 
    { this.emergencyContactPhone = emergencyContactPhone;
    }

    
    // Helper methods
    
    /** @return Full name as "First Middle Last" */
    public String buildFullName() {
        return firstName + " " + middleName + " " + lastName;
    }

    /** @return Full address as "Street City State Zip" */
    public String buildAddress() {
        return streetAddress + " " + city + " " + state + " " + zipCode;
    }

    /** @return Emergency contact info as "Name Phone" */
    public String buildEmergencyContact() {
        return emergencyContactName + " " + emergencyContactPhone;
    }

    /** 
     * @return A formatted string with all patient information
     */
    public String toString() {
        return "Patient Info:\n" +
               "  Name: " + buildFullName() + "\n" +
               "  Address: " + buildAddress() + "\n" +
               "  Phone: " + phoneNumber + "\n" +
               "  Emergency Contact: " + buildEmergencyContact()+"\n";
    }
}
