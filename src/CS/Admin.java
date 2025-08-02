package CS;




//this is the Admin's class, we assume we don't need an Admin's details to register, Only username and password.
/*The admin registration password is jaysonvilsonmaxjohnny.
 * 
 * */
public class Admin {
	private String username;
	private String password;
	private int id;
	

	public Admin(int id, String username, String password)
	{
		this.id = id;
		this.username = username;
		this.password = password;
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

}
