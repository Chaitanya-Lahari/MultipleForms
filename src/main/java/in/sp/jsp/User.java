package in.sp.jsp;

public class User {


	    private StudentInformation student;
	    private Education education;
	    private Address address;

	    // ---- Student ----
	    public StudentInformation getStudent() {
	        return student;
	    }

	    public void setStudent(StudentInformation student) {
	        this.student = student;
	    }

	    // ---- Education ----
	    public Education getEducation() {
	        return education;
	    }

	    public void setEducation(Education education) {
	        this.education = education;
	    }

	    // ---- Address ----
	    public Address getAddress() {
	        return address;
	    }

	    public void setAddress(Address address) {
	        this.address = address;
	    }
	}


