
package bloodbank;


public class Donor implements PersonInfo{
 private int donorId;
    private String donorName;
    private String bloodType;
    private String city;

    public Donor(int donorId, String donorName, String bloodType, String city) {
        this.donorId = donorId;
        this.donorName = donorName;
        this.bloodType = bloodType;
        this.city = city;
    }

    public int getDonorId() {
        return donorId;
    }

    public void setDonorId(int donorId) {
        this.donorId = donorId;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public String getBloodType() {
        return bloodType;
    }

    public void setBloodType(String bloodType) {
        this.bloodType = bloodType;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Donor{" + "donorId=" + donorId + ", donorName=" + donorName + ", bloodType=" + bloodType + ", city=" + city + '}';
    }
    
    
   @Override
    public String getInfo() {
        return "Donor{" + "donorId=" + donorId + ", donorName=" + donorName + ", bloodType=" + bloodType + ", city=" + city + '}';
    }
   
    
}
