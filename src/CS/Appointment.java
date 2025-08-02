package CS;



public class Appointment 
{
	private String date;
	private String mode;
	private String counsellor;
	private String patient;
    private String time;
    private int id;
    
    Appointment (int id, String date, String mode, String counsellor, String patient, String time)
    {
    	this.id = id;
    	this.date = date;
    	this.mode = mode;
    	this.counsellor = counsellor;
    	this.patient = patient;
    	this.time = time;
    	
    }
    
    public int getID()
    {
    	return id;
    }
    
    public void setID(int id)
    {
    	this.id = id;
    }
    
    public String getDate() {
    	return date;
    }
    
    public void setDate(String date) {
    	this.date = date;
    }
    
    public String getMode() {
    	return mode;
    }
    
    public void setMode(String mode) {
    	this.mode = mode;
    }
    
    public String getCounsellor() {
    	return counsellor;
    }
    
    public void setCounsellor(String counsellor) {
    	this.counsellor = counsellor;
    }
    
    public String getPatient() {
    	return patient;
    }
    
    public void setPatient(String patient) {
    	this.patient = patient;
    }
    
    public String getTime() {
    	return time;
    }
    
    public void setTime(String time) {
    	this.time = time;
    }

}
