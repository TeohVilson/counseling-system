package CS;

public class Person 
{
	private String username;
	private String password;
	private String name;
	private String address;
	private int age;
	private int phoneNumber;
	private int id;
	private String gender;

    public Person(int id, String name,  int age, String gender, int phoneNumber,String address, 
    		String username, String password) {
    	this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phoneNumber = phoneNumber;
        this.address = address;
        this.username = username;
        this.password = password;
    }
    
    public String getGender()
    {
    	return gender;
    }
    
    public void setGender(String gender)
    {
    	this.gender = gender;
    }
    
    public int getID()
    {
    	return id;
    }
    
    public void setID(int id)
    {
    	this.id = id;
    }

   
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public String getAddress() {
        return address;
    }

   
    public void setAddress(String address) {
        this.address = address;
    }
    
    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


}
