import java.time.*;

public class MobileMoneyRegistration extends CombinedRegistration {
    
    int RegistrationID;
    String CustomerName;
    String NationalID;
    String PhoneNumber;
    String Address;
    LocalDate DateOfBirth;
    String EmailAddress;
    public int getRegistrationID() {
        return RegistrationID;
    }
    public void setRegistrationID(int registrationID) {
        RegistrationID = registrationID;
    }
    public String getCustomerName() {
        return CustomerName;
    }
    public void setCustomerName(String customerName) {
        CustomerName = customerName;
    }
    public String getNationalID() {
        return NationalID;
    }
    public void setNationalID(String nationalID) {
        NationalID = nationalID;
    }
    public String getPhoneNumber() {
        return PhoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }
    public String getAddress() {
        return Address;
    }
    public void setAddress(String address) {
        Address = address;
    }
    public LocalDate getDateOfBirth() {
        return DateOfBirth;
    }
    public void setDateOfBirth(LocalDate dateOfBirth) {
        DateOfBirth = dateOfBirth;
    }
    public String getEmailAddress() {
        return EmailAddress;
    }
    public void setEmailAddress(String emailAddress) {
        EmailAddress = emailAddress;
    }

    




}
