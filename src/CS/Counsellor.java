package CS;

public class Counsellor extends Person{
	
	private String expertise;
	private String qualification;
	private String levelOfExpertise;
	
	public Counsellor(int id, String name,  int age, String gender, int phoneNumber,String address, 
    		String username, String password, String expertise, String qualification, String levelOfExpertise)
	{
		super(id,name, age, gender, phoneNumber,address,username, password);
		this.expertise = expertise;
		this.qualification = qualification;
		this.levelOfExpertise = levelOfExpertise;
	}
	
	
	public void setExpertise(String expertise)
	{
		this.expertise = expertise;
	}
	
	public String getExpertise()
	{
		return expertise;
	}
	
	public void setQualification(String qualification)
	{
		this.qualification = qualification;
	}
	
	public String getQualification()
	{
		return qualification;
	}
	
	public void setLevelOfExpertise(String levelOfExpertise)
	{
		this.levelOfExpertise = levelOfExpertise;
	}
	
	public String getLevelOfExpertise()
	{
		return levelOfExpertise;
	}

}

