package in.sp.jsp;

public class Address {
	private int a_id;
	   private String state;
	   private String district;
	   private String village;
	   public void setAId(int a_id) {
		   this.a_id=a_id;
	}
	public int getAId() {
		   return a_id;
	}
	public void setState(String state) {
		  this.state=state;
	}
	public String getState() {
		  return state;
	}
	public void setDistrict(String district) {
		   this.district=district;
	}
	public String getDistrict() {
		   return district;
	}
	public void setVillage(String village) {
		   this.village=village;
	}
	public String getVillage() {
		  return village;
	}
}
