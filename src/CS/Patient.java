package CS;

public class Patient extends Person
{
	private String sickness;
	private String preferredTypeOfCounsellor;
	private String status;
	
	public Patient(int id, String name,  int age, String gender, int phoneNumber,String address, 
    		String username, String password, String sickness, String preferredTypeOfCounsellor, String status)
	{
		super(id,name, age, gender, phoneNumber,address, username, password);
		this.sickness = sickness;
		this.preferredTypeOfCounsellor = preferredTypeOfCounsellor;
		this.status = status;
	}
	
	public void setSickness(String sickness)
	{
		this.sickness = sickness;
	}
	
	public String getSickness()
	{
		return sickness;
	}
	
	public void setPreferredTypeOfCounsellor(String preferredTypeOfCounsellor) {
		this.preferredTypeOfCounsellor = preferredTypeOfCounsellor;
	}
	
	public String getPreferredTypeOfCounsellor() {
		return preferredTypeOfCounsellor;
	}
	
	public void setStatus(String status)
	{
		this.status = status;
	}
	
	public String getStatus()
	{
		return status;
	}

}
