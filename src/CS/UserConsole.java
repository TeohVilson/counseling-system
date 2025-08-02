package CS;

import java.util.ArrayList;
import java.util.Scanner;

public class UserConsole {
	private Scanner input = new Scanner(System.in);
	public UserInformation info = new UserInformation();

	//The first thing the user sees when they enter the system.
	public void printMainMenu() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||||        WELCOME TO THE MAIN MENU      ||||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||||             SELECT YOUR CHOICE     ||||||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||                          1. PATIENT                      ||");
		System.out.println("\t\t||                          2. COUNSELLOR                   ||");
		System.out.println("\t\t||                          3. ADMIN                        ||");
		System.out.println("\t\t||                          4. FAQ                          ||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||                          0. QUIT                         ||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tPLEASE SELECT YOUR CHOICE: ");
	}

	//The page that patient sees when they select patient option.
	public void printPatientMenu() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||||||||        WELCOME TO THE PATIENT MENU     |||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||||             SELECT YOUR CHOICE     |||||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||                          1. REGISTER                     ||");
		System.out.println("\t\t||                          2. LOGIN                        ||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||                          0. QUIT                         ||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tPLEASE SELECT YOUR CHOICE: ");
	}

	//The page that Counsellor sees when they select Counsellor option.
	public void printCounsellorMenu() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||        WELCOME TO THE COUNSELLOR MENU     ||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||||             SELECT YOUR CHOICE     |||||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||                          1. LOGIN                        ||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||                          0. QUIT                         ||");
		System.out.println("\t\t||                                                          ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tPLEASE SELECT YOUR CHOICE: ");
	}
	
	//Patient can register themselves with this method.
	public void registerPatient() {
		boolean quit = false;
		do {

			System.out.print("\t\tPATIENT NAME: ");
			String name = input.nextLine();
			System.out.print("\t\tPATIENT AGE: ");
			int age = Integer.parseInt(input.nextLine()); 
			System.out.print("\t\tPATIENT GENDER: ");
			String gender = input.nextLine();
			System.out.print("\t\tPATIENT PHONE NUMBER: ");
			int phoneNumber = Integer.parseInt(input.nextLine()); 
			System.out.print("\t\tPATIENT ADDRESS: ");
			String address = input.nextLine();
			System.out.print("\t\tPATIENT SICKNESS: ");
			String sickness = input.nextLine();
			System.out.print("\t\tPATIENT PREFERRED TYPE OF COUNSELLOR (DEPRESSION, ANXIETY, ETC): ");
			String preferredType = input.nextLine();
			System.out.print("\t\tPATIENT STATUS (IN PROGRESS AND COMPLETED): ");
			String status = input.nextLine();
			System.out.print("\t\tPATIENT USERNAME: ");
			String username = input.nextLine();

			boolean same = false;
			for (int i = 0; i < info.getPatientList().size(); i++) {
				if (username.equalsIgnoreCase(info.getPatientList().get(i).getUsername())) {
					same = true;
					System.out.println("\t\tUSERNAME ALREADY EXISTS, PLEASE TRY AGAIN LATER. ");
					quit = true;
				}
			}
			if (!same) {
				System.out.print("\t\tPATIENT PASSWORD: ");
				String password = input.next();
				input.nextLine();
				info.addPatientList(name, age, gender, phoneNumber, address, username, password, sickness,
						preferredType, status);
				info.saveFile();
				quit = true;
			}

		} while (!quit);

	}

	//Patient Login, if successful, it will direct to the patient login menu.
	public int patientLogin() {
		System.out.println("\n\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||        WELCOME TO THE PATIENT LOGIN        ||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		
		
		System.out.print("\t\tUSERNAME: ");
		String username = input.next();
		System.out.print("\t\tPASSWORD: ");
		String password = input.next();
		int idNum = -1;
		for (int i = 0; i < info.getPatientList().size(); i++) {
			if (username.equalsIgnoreCase(info.getPatientList().get(i).getUsername())
					&& password.equalsIgnoreCase(info.getPatientList().get(i).getPassword())) {
				idNum = i;

			}

		}

		if (idNum == -1) {
			System.out.println("\t\tSORRY BUT THE USERNAME OR PASSWORD IS NOT ASSOCIATED WITH ANY ACCOUNT.");

		}
		return idNum;
	}

	//Counsellor Login, if successful, it will direct to the counsellor login menu.
	public int counsellorLogin() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||        WELCOME TO THE COUNSELLOR LOGIN        ||||||||||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tUSERNAME: ");
		String username = input.next();
		System.out.print("\t\tPASSWORD: ");
		String password = input.next();
		int idNum = -1;
		for (int i = 0; i < info.getCounsellorList().size(); i++) {
			if (username.equalsIgnoreCase(info.getCounsellorList().get(i).getUsername())
					&& password.equalsIgnoreCase(info.getCounsellorList().get(i).getPassword())) {
				idNum = i;

			}

		}

		if (idNum == -1) {
			System.out.println("\t\tSORRY BUT THE USERNAME OR PASSWORD IS NOT ASSOCIATED WITH ANY ACCOUNT.");

		}
		return idNum;
	}

	//The page will be shown to successful login Patient
	public void printPatientLoginMenu(int id) {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||        WELCOME TO THE PATIENT MAIN MENU     ||||||||||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||||||           SELECT YOUR CHOICE       ||||||||||||||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                                                             ||");
		System.out.println("\t\t||                          1. CHECK PROFILE                   ||");
		System.out.println("\t\t||                          2. CHECK APPOINTMENT               ||");
		System.out.println("\t\t||                          3. CHECK COUNSELLOR PROFILE        ||");
		System.out.println("\t\t||                                                             ||");
		System.out.println("\t\t||                          0. QUIT                            ||");
		System.out.println("\t\t||                                                             ||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tPLEASE SELECT YOUR CHOICE: ");
	}
	
	//The page will be shown to successful login Counsellor
	public void printCounsellorLoginMenu(int id) {
		System.out.println("\n\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||||||        WELCOME TO THE COUNSELLOR MAIN MENU     ||||||||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||||||||||             SELECT YOUR CHOICE     ||||||||||||||||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                                                             ||");
		System.out.println("\t\t||                          1. CHECK PROFILE                   ||");
		System.out.println("\t\t||                          2. CHECK APPOINTMENT               ||");
		System.out.println("\t\t||                          3. CHECK PATIENT PROFILE           ||");
		System.out.println("\t\t||                                                             ||");
		System.out.println("\t\t||                          0. QUIT                            ||");
		System.out.println("\t\t||                                                             ||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tPLEASE SELECT YOUR CHOICE: ");
	}

	//Logged in patient can see appointment details (But only for the ones that they are booked in)
	public void patientAppointmentTime(int id) {
		System.out.println("\n\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                     PATIENT APPOINTMENT TIME                  ||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t                                                                   ");
		for (int i = 0; i < info.getAppointmentList().size(); i++) {
			if (info.getPatientList().get(id).getUsername()
					.equalsIgnoreCase(info.getAppointmentList().get(i).getPatient())) {

				System.out.println("\t\t  DATE: " + info.getAppointmentList().get(i).getDate());
				System.out.println("\t\t  MODE OF COUNSULTATION: " + info.getAppointmentList().get(i).getMode());
				System.out.println("\t\t  PATIENT USERNAME: " + info.getAppointmentList().get(i).getPatient());
				System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getAppointmentList().get(i).getCounsellor());
				System.out.println("\t\t  TIME: " + info.getAppointmentList().get(i).getTime());
				System.out.println("\t\t                                                                   ");
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			}

		}
	}
	//Logged in Counsellor can see appointment details (But only for the ones that they are booked in)
	public void counsellorAppointmentTime(int id) {
		
		System.out.println("\n\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                  COUNSELLOR APPOINTMENT TIME                     ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t                                                                   ");

		for (int i = 0; i < info.getAppointmentList().size(); i++) {
			if (info.getCounsellorList().get(id).getUsername()
					.equalsIgnoreCase(info.getAppointmentList().get(i).getCounsellor())) {

				System.out.println("\t\t  DATE: " + info.getAppointmentList().get(i).getDate());
				System.out.println("\t\t  MODE OF CONSULTATION: " + info.getAppointmentList().get(i).getMode());
				System.out.println("\t\t  PATIENT USERNAME: " + info.getAppointmentList().get(i).getPatient());
				System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getAppointmentList().get(i).getCounsellor());
				System.out.println("\t\t  TIME: " + info.getAppointmentList().get(i).getTime());
				System.out.println("\t\t                                                                   ");
				System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			}

		}
	}
	//Logged in patient can see counsellor details (But only for the ones that have appointment with them)
	public void patientShowCounsellorDetail(int id) {
	    ArrayList<String> processedCounsellors = new ArrayList<>();
	    String patientUsername = info.getPatientList().get(id).getUsername();

	    for (int i = 0; i < info.getAppointmentList().size(); i++) {
	        if (patientUsername.equalsIgnoreCase(info.getAppointmentList().get(i).getPatient())) {
	            String counsellorUsername = info.getAppointmentList().get(i).getCounsellor();

	            for (int j = 0; j < info.getCounsellorList().size(); j++) {
	                if (counsellorUsername.equalsIgnoreCase(info.getCounsellorList().get(j).getUsername())) {

	                    if (processedCounsellors.contains(counsellorUsername)) {
	                        break;
	                    } else {
	                    	System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
	                    	System.out.println("\t\t||                       COUNSELLOR NUMBER " + (j+1) + "                       ||");
	                    	System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
	                        System.out.println("\t\tCOUNSELLOR NAME: " + info.getCounsellorList().get(j).getName());
	                        System.out.println("\t\tCOUNSELLOR USERNAME: " + info.getCounsellorList().get(j).getUsername());
	                        System.out.println("\t\tCOUNSELLOR EXPERTISE: " + info.getCounsellorList().get(j).getExpertise());
	                        System.out.println("\t\tCOUNSELLOR QUALIFICATION: " + info.getCounsellorList().get(j).getQualification());
	                        System.out.println("\t\tCOUNSELLOR LEVEL OF EXPERTISE: " + info.getCounsellorList().get(j).getLevelOfExpertise());
	                        System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
	                        processedCounsellors.add(counsellorUsername);
	                        break;
	                    }
	                }
	            }
	        }
	    }
	}
	//Logged in counsellor can see patient details (But only for the ones that have appointment with them)
	public void counsellorShowPatientDetail(int id) {
	    ArrayList<String> processedPatients = new ArrayList<>();
	    String counsellorUsername = info.getCounsellorList().get(id).getUsername();

	    for (int i = 0; i < info.getAppointmentList().size(); i++) {
	        if (counsellorUsername.equalsIgnoreCase(info.getAppointmentList().get(i).getCounsellor())) {
	            String patientUsername = info.getAppointmentList().get(i).getPatient();

	            for (int j = 0; j < info.getPatientList().size(); j++) {
	                if (patientUsername.equalsIgnoreCase(info.getPatientList().get(j).getUsername())) {

	                    if (processedPatients.contains(patientUsername)) {
	                        break;
	                    } else {
	                    	System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
	                    	System.out.println("\t\t||                          PATIENT NUMBER " + (j+1) + "                       ||");
	                    	System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
	                        System.out.println("\t\t  PATIENT NAME: " + info.getPatientList().get(j).getName());
	                        System.out.println("\t\t  PATIENT USERNAME: " + info.getPatientList().get(j).getUsername());
	                        System.out.println("\t\t  PATIENT SICKNESS: " + info.getPatientList().get(j).getSickness());
	                        System.out.println("\t\t  PATIENT STATUS: " + info.getPatientList().get(j).getStatus());
	                        System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
	                        processedPatients.add(patientUsername);
	                        break;
	                    }
	                }
	            }
	        }
	    }
	}
	
	//Logged in patient can see their own details
	public void patientShowDetail(int id)
	{
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                    PATIENT DETAIL FOR PATIENT ID " + info.getPatientList().get(id).getID() + "              ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
		System.out.println("\t\t  PATIENT NAME: " + info.getPatientList().get(id).getName());
		System.out.println("\t\t  PATIENT AGE: " + info.getPatientList().get(id).getAddress());
		System.out.println("\t\t  PATIENT GENDER: " + info.getPatientList().get(id).getGender());
		System.out.println("\t\t  PATIENT PHONE NUMBER: " + info.getPatientList().get(id).getPhoneNumber());
		System.out.println("\t\t  PATIENT ADDRESS: " + info.getPatientList().get(id).getAddress());
		System.out.println("\t\t  PATIENT PREFERRED TYPE OF COUNSELLOR: " + info.getPatientList().get(id).getPreferredTypeOfCounsellor());
		System.out.println("\t\t  PATIENT SICKNESS: " + info.getPatientList().get(id).getSickness());
		System.out.println("\t\t  PATIENT STATUS: " + info.getPatientList().get(id).getStatus());
		System.out.println("\t\t  PATIENT USERNAME: " + info.getPatientList().get(id).getUsername());
		System.out.println("\t\t  PATIENT PASSWORD: " + info.getPatientList().get(id).getPassword());
		System.out.println("\t\t                            ");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
		
	}
	
	//Logged in counsellor can see their own details
	public void counsellorShowDetail(int id)
	{
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                    COUNSELLOR DETAIL FOR COUNSELLOR ID " + info.getCounsellorList().get(id).getID() + "              ||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
		System.out.println("\t\t  COUNSELLOR NAME: " + info.getCounsellorList().get(id).getName());
		System.out.println("\t\t  COUNSELLOR AGE: " + info.getCounsellorList().get(id).getAddress());
		System.out.println("\t\t  COUNSELLOR GENDER: " + info.getCounsellorList().get(id).getGender());
		System.out.println("\t\t  COUNSELLOR PHONE NUMBER: " + info.getCounsellorList().get(id).getPhoneNumber());
		System.out.println("\t\t  COUNSELLOR ADDRESS: " + info.getCounsellorList().get(id).getAddress());
		System.out.println("\t\t  COUNSELLOR EXPERTISE: " + info.getCounsellorList().get(id).getExpertise());
		System.out.println("\t\t  COUNSELLOR QUALIFICATIOM: " + info.getCounsellorList().get(id).getQualification());
		System.out.println("\t\t  COUNSELLOR LEVEL OF EXPERTISE: " + info.getCounsellorList().get(id).getLevelOfExpertise());
		System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getCounsellorList().get(id).getUsername());
		System.out.println("\t\t  COUNSELLOR PASSWORD: " + info.getCounsellorList().get(id).getPassword());
		System.out.println("\t\t                            ");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
		
	}
	
	//Information for all Users to see, but will be removed for an actual system.
	public void FAQ()
	{
		System.out.println("\n\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                                      F A Q                                          ||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|| This system Counsellor registration has to be done by Admin.                        ||");
		System.out.println("\t\t|| This system admin registration has a secret passcode.                               ||");
		System.out.println("\t\t||(HINT: NAME OF MEMBERS OF THE PROJECT, please refer to documentation in Admin Class).||");
		System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
	}
	


}
