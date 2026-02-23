package registration;

public class Student {
    @Override
	public String toString() {
		return "Student [studentId=" + id + ", studentName=" + studentName + ", age=" + age + ", phoneNumber="
				+ phoneNumber + ", emailId=" + emailId + "]";
	}
	private int id;
    private String studentName;
    private int age;
    private String phoneNumber;
    private String emailId;
   public Student() {
   }
    public Student(int id,String studentName,int age,String phoneNumber,String emailId) {
    	this.id=id;
    	this.studentName= studentName;
    	this.age=age;
    	this.phoneNumber=phoneNumber;
    	this.emailId=emailId;
    	
    } 
    public int getId() {
    	return id;
    } 
    public void setId(int id) {
    	this.id=id;
    }
    public String getStudentName() {
    	return studentName;
    }
    public void setStudentName(String studentName) {
    	this.studentName= studentName;
    }
    public int getAge() {
    	return age;
    }
    public void setAge(int age) {
    	this.age=age;
    }

    public String getPhoneNumber() {
	     return phoneNumber;
   }
    public void setPhoneNumber(String phoneNumber) {
	     this. phoneNumber=phoneNumber;
  }
    public String getEmailId() {
	     return emailId;
  }
    public void setEmailId(String emailId) {
	     this.emailId=emailId;
       
    } 
   
   }
