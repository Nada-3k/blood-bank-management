
package bloodbank;


public class Patient implements PersonInfo{
 
    private int patientId;
    private String patientName;
    private String bloodType;
    private String urgencyLevel;
    private String requestDate;
private String city;

    public Patient(int patientId, String patientName,String bloodType, String city, String urgencyLevel, String requestDate ) {
        this.patientId = patientId;
        this.patientName = patientName;
    this.bloodType = bloodType;
    this.city = city; 
        this.urgencyLevel = urgencyLevel;
        this.requestDate = requestDate;
       
    }
    
    

    public int getPatientId() {
        return patientId;
    }

    public void setPatientId(int patientId) {
        this.patientId = patientId;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getUrgencyLevel() {
        return urgencyLevel;
    }

    public void setUrgencyLevel(String urgencyLevel) {
        this.urgencyLevel = urgencyLevel;
    }

    public String getRequestDate() {
        return requestDate;
    }

    public void setRequestDate(String requestDate) {
        this.requestDate = requestDate;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Patient{" + "patientId=" + patientId + ", patientName=" + patientName + ", bloodType=" + bloodType + ", urgencyLevel=" + urgencyLevel + ", requestDate=" + requestDate + ", city=" + city + '}';
    }



     @Override
    public String getInfo() {
    return "Patient{" + "patientId=" + patientId + ", patientName=" + patientName + ", bloodType=" + bloodType + ", urgencyLevel=" + urgencyLevel + ", requestDate=" + requestDate + ", city=" + city + '}';
    }
    
    
    
}
