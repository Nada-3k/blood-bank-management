
package bloodbank;

import java.util.Scanner;
public class BloodBankApp {
  static Scanner  input = new Scanner(System.in);
   
    public static void main(String[] args) {
     SinglyLinkedList<Donor>  donors = new SinglyLinkedList<>();
     LLQueue<Patient> patients = new LLQueue<>();
  
     fill(donors, patients);
     
     int user=0;  
  
  do{
     menu();
      System.out.print("Enter Your Choice: ");
     user=input.nextInt();  
      
  switch (user){
  
      case 1: //reg Donor
        donors.addLast(regDonor());  
          break;
  
   case 2: //reg Patient
          patients.enqueue(regPatient());
          break;
  
   case 3: // print donors
          donors.displayAllDonors();
          break;
  
   case 4: // print patient
       patients.displayAllPatients();   
          break;
  
    case 5: // find donors by blood type and city
        
        System.out.print("Enter the name of the city: "); 
        String c=input.next();
        
        System.out.print("Enter Blood Type: ");
        String b=input.next();
        
        donors.findDonorsByBloodTypeAndCity(b, c);
        
           break;       
  
   case 6:  //Process Next Patient
        patients.processNextpatient(donors);
          break;        
        
    case 7:  // Display Next Patient
        patients.displayNextPatient();
          break;   
          
    case 8: //Count Patients by Blood Type
        System.out.print("Enter The Blood Type: ");
        String bloodtype=input.next();
    int countpa= patients.countPatientsByBloodType(bloodtype);
      
        System.out.println("Patients By Blood Type "+bloodtype+" "+countpa);
          break;      
  
          
    case 9: //Remove Donor
          System.out.print("Enter The ID Of The Donor That Will Be Removed: ");
          int dd=input.nextInt();
          Donor dtodelet=donors.findDonorById(dd);
          if(dtodelet!=null){
          donors.remove(dtodelet);
          System.out.println("Donor Has Been Removed");
          }else
              System.out.println("Donor Does Not Exist");
          break;
          
    case 10: //Remove Patient
          System.out.print("Enter The ID Of The Patient That Will Be Removed: ");
          int pp=input.nextInt();
          Patient ptodelet=patients.findRequestByPatientId(pp);
          if(ptodelet!=null){
          patients.remove(ptodelet);
          System.out.println("Patient Has Been Removed");
          }else
              System.out.println("Patient Does Not Exist");  
          break;       
    
   case 11: //Count Donors by City
          System.out.print("Enter Name of City: ");
          String cityfors=input.next();
          
       System.out.println("Donors in "+cityfors+" Are: "+donors.countDonorsByCity(cityfors));      
          
          break;        
          
          
    case 12: // Count Patients by City
        
        System.out.print("Enter Name of City: ");
          String cityforP=input.next();
       int px= patients.countPByCity(cityforP);
      if(px==-1 || px==0){
          System.out.println("No Patients were found");
      }else
            System.out.println("Patients in "+cityforP+": "+px); 

          break;
          
     case 13: //Count Patients by Urgency
         System.out.print("Enter The Type Of Urgency: ");
         String cPur=input.next();
        
         System.out.println("Patients By Urgency "+cPur+" "+  patients.countPatientsByUrgency(cPur));
          break; 
          
     case 14: //Find Request by Patient ID
          System.out.print("Enter Patient ID: ");
          int idr=input.nextInt();
          
        Patient ptodele =  patients.findRequestByPatientId(idr);
          System.out.println(ptodele);
          break;      
          
          
       case 15: //Exit
           System.out.println("Thank you!");
          break;
    

          default:
                        System.out.println("Invalid option!");
  }
  
  

  }while(user!=15);
    
  
  
    }
  public static void menu(){
      System.out.println("=============================");
      System.out.println("1. Register New Donor");
      System.out.println("2. Add Patient");
      System.out.println("3. Display All Donors");
      System.out.println("4. Display All Patients");
      System.out.println("5. Find Donors by Blood Type & City");
      System.out.println("6. Process Next Patient");
      System.out.println("7. Display Next Patient");
      System.out.println("8. Count Patients by Blood Type");
      System.out.println("9. Remove Donor");
      System.out.println("10. Remove Patient");
      System.out.println("11. Count Donors by City");
      System.out.println("12. Count Patients by City");
      System.out.println("13. Count Patients by Urgency");
      System.out.println("14. Find Request by Patient ID");
      System.out.println("15. Exit");
      System.out.println("=============================");  
  } 
 
 public static Donor regDonor(){
     System.out.println("To Become A Donor!");
     
     System.out.print("Donor ID: ");
     int dId=input.nextInt();
     
     System.out.print ("Donor Name: ");
     String dName=input.next();
     
     System.out.print("Donor Blood Type: ");
     String bloodT=input.next();
     
     System.out.print("Donor City: ");
     String city=input.next();
       System.out.println("Donor Been Registered,Thank You!\n");   
Donor donor = new Donor(dId,dName,bloodT,city);    
 return donor;
 }

public static Patient regPatient(){
     System.out.println("Register Patient");
     
     System.out.print("Patient ID: ");
     int pId=input.nextInt();
     
     System.out.print ("Patient Name: ");
     String pName=input.next();
     
     System.out.print("Patient Blood Type: ");
     String bloodT=input.next();
     
     System.out.print("Patient City: ");
     String city=input.next();
     
     System.out.print("Patient Urgency Level: ");
     String urgLevel=input.next();
     
     System.out.print("Register Date: ");
     String regDate=input.next();
     System.out.println("Patient Been Registered\n");
Patient patient = new Patient(pId,pName,bloodT,city,urgLevel,regDate);    
 return patient;
 } 
 

public static void fill(SinglyLinkedList<Donor> donors, LLQueue<Patient> patients) {

    // --- Donors ---
    donors.addLast(new Donor(111, "Nada",   "A+",  "Riyadh"));
    donors.addLast(new Donor(112, "Jana",   "O-",  "Jeddah"));
    donors.addLast(new Donor(113, "Sara",   "B+",  "Dammam"));
    donors.addLast(new Donor(114, "Tala",   "AB+", "Makkah"));
    donors.addLast(new Donor(115, "Reema",  "O+",  "Madinah"));
    donors.addLast(new Donor(116, "Saad",   "A-",  "Riyadh"));
    donors.addLast(new Donor(117, "Naif",   "B-",  "Jeddah"));
    donors.addLast(new Donor(118, "Saud",   "O+",  "Hail"));

    // --- Patients  ---
    patients.enqueue(new Patient(221, "Salem",  "O+", "Riyadh",  "High",     "2025-08-19"));
    patients.enqueue(new Patient(222, "Faisal", "A+", "Jeddah",  "Critical", "2025-09-03"));
    patients.enqueue(new Patient(223, "Majid",  "B-", "Makkah",  "Medium",   "2025-10-27"));
    patients.enqueue(new Patient(224, "Nasser", "AB+", "Dammam", "Low",      "2025-12-11"));
    patients.enqueue(new Patient(225, "Sara",   "O-", "Riyadh",  "High",     "2025-07-14"));
}

}
