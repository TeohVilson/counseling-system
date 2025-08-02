package CS;

import java.util.Scanner;

public class AdminConsole {
	Scanner input = new Scanner(System.in);
	public UserInformation info = new UserInformation();

	//This is the first thing the Admin will see when they enter the System if they selected Admin Choice
	public void adminPage() {

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||           WELCOME TO THE ADMIN MENU       ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||               SELECT YOUR CHOICE           |||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                   1. REGISTER                    ||");
		System.out.println("\t\t||                   2. LOGIN                       ||");
		System.out.println("\t\t||                   0. QUIT                        ||");
		System.out.println("\t\t||                                                  ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tSELECT YOUR CHOICE: ");

	}
	
	//Admin Login, if login successful will be directed to Admin Login Menu (AdminLoginPageClass)
	
	//If unsuccessful, will be directed back to the admin menu.
	public int adminLogin() {

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||          WELCOME TO THE ADMIN LOGIN       ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tUSERNAME: ");
		String username = input.next();
		System.out.print("\t\tPASSWORD: ");
		String password = input.next();
		int idNum = -1;
		for (int i = 0; i < info.getAdminList().size(); i++) {
			if (username.equalsIgnoreCase(info.getAdminList().get(i).getUsername())
					&& password.equalsIgnoreCase(info.getAdminList().get(i).getPassword())) {
				idNum = i;

			}
		}

		if (idNum == -1) {
			System.out.println("\t\tSORRY BUT THE USERNAME OR PASSWORD IS NOT ASSOCIATED WITH ANY ACCOUNT.");

		}

		return idNum;

	}

	//Admin can do many things in this class, the selections are as below.
	public void adminLoginPage(int id) {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||      WELCOME TO THE ADMIN LOGIN MENU      ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||               SELECT YOUR CHOICE           |||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t||                 1.  REGISTER PATIENT             ||");
		System.out.println("\t\t||                 2.  REGISTER COUNSELLOR          ||");
		System.out.println("\t\t||                 3.  REGISTER ADMIN               ||");
		System.out.println("\t\t||                 4.  MAKE APPOINTMENT             ||");
		System.out.println("\t\t||                 5.  CHECK PATIENT DETAIL         ||");
		System.out.println("\t\t||                 6.  CHECK COUNSELLOR DETAIL      ||");
		System.out.println("\t\t||                 7.  CHECK APPOINTMENT LIST       ||");
		System.out.println("\t\t||                 8.  CHECK ADMIN LIST             ||");
		System.out.println("\t\t||                 9.  MODIFY PATIENT DETAIL        ||");
		System.out.println("\t\t||                 10. MODIFY COUNSELLOR DETAIL     ||");
		System.out.println("\t\t||                 11. MODIFY APPOINTMENT DETAIL    ||");
		System.out.println("\t\t||                 12. MODIFY ADMIN DETAIL          ||");
		System.out.println("\t\t||                 13. REMOVE PATIENT DETAIL        ||");
		System.out.println("\t\t||                 14. REMOVE COUNSELLOR DETAIL     ||");
		System.out.println("\t\t||                 15. REMOVE APPOINTMENT DETAIL    ||");
		System.out.println("\t\t||                 16. REMOVE ADMIN DETAIL          ||");
		System.out.println("\t\t||                                                  ||");
		System.out.println("\t\t||                 0. EXIT                          ||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.print("\t\tSELECT YOUR CHOICE: ");
	}

	//Admin can add admins to the system without the secret passcode.
	public void addAdmin() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||               ADD ADMIN MENU              ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		boolean quit = false;
		do {

			input.nextLine();
			System.out.print("\t\tADMIN USERNAME: ");
			String username = input.next();

			boolean same = false;
			for (int i = 0; i < info.getAdminList().size(); i++) {
				if (username.equalsIgnoreCase(info.getAdminList().get(i).getUsername())) {
					same = true;
					System.out.println("\t\tUSERNAME ALREADY EXIST, PLEASE TRY AGAIN. ");
					quit = true;
				}
			}
			if (!same) {
				System.out.print("\t\tADMIN PASSWORD: ");
				String password = input.next();
				info.addAdminList(username, password);
				info.saveFile();
				quit = true;
			}

		} while (!quit);
	}

	/*Admin can register to the system if the secret passcode is correct (jaysonvilsonmaxjohnny), 
	if not will be redirected to admin menu.
	*/
	public void registerAdmin() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||             ADMIN REGISTRATION            ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		boolean quit = false;
		do {

			System.out.print("\t\tADMIN USERNAME: ");
			String username = input.next();

			boolean same = false;
			for (int i = 0; i < info.getAdminList().size(); i++) {
				if (username.equalsIgnoreCase(info.getAdminList().get(i).getUsername())) {
					same = true;
					System.out.println("\t\tUSERNAME ALREADY EXIST, PLEASE TRY AGAIN. ");
					quit = true;
				}
			}
			if (!same) {
				System.out.print("\t\tADMIN PASSWORD: ");
				String password = input.next();
				input.nextLine();
				// The secret code is a combination of all Members of the project.
				String secretCode = "jaysonvilsonmaxjohnny";
				System.out.print("\t\tTHE SECRET CODE: ");
				String inputSecretCode = input.nextLine();
				if (inputSecretCode.equalsIgnoreCase(secretCode)) {
					info.addAdminList(username, password);
					info.saveFile();
					System.out.print("\t\tSUCCESSFULLY REGISTERED! ");
					quit = true;
				} else {
					System.out.println("\t\tSORRY, BUT THE CODE IS INVALID.");
					quit = true;
				}
			}

		} while (!quit);
	}

	//Admin can add Patient to the system.
	public void addPatient() {
		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||              ADD PATIENT MENU             ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		boolean quit = false;
		do {

			input.nextLine();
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
			System.out.print("\t\tPATIENT STATUS: ");
			String status = input.nextLine();
			System.out.print("\t\tPATIENT USERNAME: ");
			String username = input.nextLine();

			boolean same = false;
			for (int i = 0; i < info.getPatientList().size(); i++) {
				if (username.equalsIgnoreCase(info.getPatientList().get(i).getUsername())) {
					same = true;
					System.out.println("\t\tUSERNAME ALREADY EXIST, PLEASE TRY AGAIN. ");
					quit = true;
				}
			}
			if (!same) {
				System.out.print("\t\tPATIENT PASSWORD: ");
				String password = input.next();
				info.addPatientList(name, age, gender, phoneNumber, address, username, password, sickness,
						preferredType, status);
				info.saveFile();
				quit = true;
			}

		} while (!quit);

	}

	//Counsellors do not have the ability to register, admins can only help them be added to the system.
	public void addCounsellor() {
		boolean quit = false;
		do {

			input.nextLine();
			System.out.print("\t\tCOUNSELLOR NAME: ");
			String name = input.nextLine();
			System.out.print("\t\tCOUNSELLOR AGE: ");
			int age = Integer.parseInt(input.nextLine()); 
			System.out.print("\t\tCOUNSELLOR GENDER: ");
			String gender = input.nextLine();
			System.out.print("\t\tCOUNSELLOR PHONE NUMNER: ");
			int phoneNumber = Integer.parseInt(input.nextLine()); 
			System.out.print("\t\tCOUNSELLOR ADDRESS: ");
			String address = input.nextLine();
			System.out.print("\t\tCOUNSELLOR EXPERTISE (FAMILY COUNSELLING, DEPRESSION, ETC): ");
			String expertise = input.nextLine();
			System.out.print("\t\tCOUNSELLOR QUALIFICATION (MASTER OF SCIENCE IN FAMILY COUNSELLING IN UTAR): ");
			String qualification = input.nextLine();
			System.out.print(
					"\t\tCOUNSELLOR LEVEL OF EXPERTISE (Fundamental Awareness, Novice, Intermediate, Advanced, Expert) : ");
			String levelOfExpertise = input.nextLine();
			System.out.print("\t\tCOUNSELLOR USERNAME: ");
			String username = input.nextLine();

			boolean same = false;
			for (int i = 0; i < info.getCounsellorList().size(); i++) {
				if (username.equalsIgnoreCase(info.getCounsellorList().get(i).getUsername())) {
					same = true;
					System.out.println("\t\tUSERNAME ALREADY EXIST, PLEASE TRY AGAIN. ");
					quit = true;
				}
			}
			if (!same) {
				System.out.print("\t\tCOUNSELLOR PASSWORD: ");
				String password = input.next();
				info.addCounsellorList(name, age, gender, phoneNumber, address, username, password, expertise,
						qualification, levelOfExpertise);
				info.saveFile();
				quit = true;
			}

		} while (!quit);

	}

	/*Patients and Counsellors do not have the ability to register an appointment by themselves, they need the Admin to
	 * help the register for an appointment.
	 */
	public void registerAppointment() {

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||        REGISTER APPOINTMENT MENU          ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		boolean patientExist = false;
		boolean counsellorExist = false;
		boolean timeClash = false;
		boolean sameDate = false;
		System.out.print("\t\tPLEASE ENTER THE DATE FOR THE APPOINTMENT (EXAMPLE: X-X-XXXX): ");
		String date = input.next();
		for (int i = 0; i < info.getAppointmentList().size(); i++) {
			if (date.equalsIgnoreCase(info.getAppointmentList().get(i).getDate())) {
				sameDate = true;
			}
		}
		System.out.print("\t\tPLEASE ENTER THE MODE FOR THE APPOINTMENT (ONLINE OR PHYSICAL): ");
		String mode = input.next();
		System.out.print("\t\tPLEASE ENTER THE PATIENT USERNAME FOR THE APPOINTMENT: ");
		String patient = input.next();
		for (int i = 0; i < info.getPatientList().size(); i++) {
			if (patient.equalsIgnoreCase(info.getPatientList().get(i).getUsername())) {
				patientExist = true;
			}
		}

		System.out.print("\t\tPLEASE ENTER THE COUNSELLOR USERNAME FOR THE APPOINTMENT: ");
		input.nextLine();
		String counsellor = input.next();
		for (int i = 0; i < info.getCounsellorList().size(); i++) {
			if (counsellor.equalsIgnoreCase(info.getCounsellorList().get(i).getUsername())) {
				counsellorExist = true;
			}
		}
		System.out.print("PLEASE ENTER THE TIME FOR THE APPOINTMENT (IN HOURS) (EXAMPLE: 12pm-12pm): ");
		String time = input.next();
		for (int i = 0; i < info.getAppointmentList().size(); i++) {
			if (time.equalsIgnoreCase(info.getAppointmentList().get(i).getTime())) {
				timeClash = true;
			}
		}

		if (!patientExist || !counsellorExist || timeClash && sameDate) {
			System.out.print("THIS SLOT IS INVALID, PLEASE TRY AGAIN.");
		} else {
			info.addAppointmentList(date, mode, counsellor, patient, time);
			info.saveFile();
		}
	}

	//Admin can remove patients from the system.
	public void removePatientDetails()

	{

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||          REMOVE PATIENT DETAIL            ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");

		boolean exit = false;

		while (!exit)

		{
			System.out.println(" ");

			System.out.println("\t\tPLEASE ENTER THE USERNAME: ");

			String storeUsername = input.next();

			int storeID = -1;

			for (int i = 0; i < info.getPatientList().size(); i++)

			{

				if (storeUsername.equalsIgnoreCase(info.getPatientList().get(i).getUsername()))

				{

					storeID = i;
					break;

				}

			}

			if (storeID != -1)

			{

				info.getPatientList().remove(storeID);
				info.saveFile();
				System.out.println("\t\tSUCCESSFULLY REMOVED!");
				exit = true;
			} else {
				System.out.println("\t\tINVALID USERNAME ENTERED. PLEASE TRY AGAIN!");
			}
		}
	}
	//Admin can modify patient details from the system.
	public void modifyPatientDetails()

	{

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||          MODIFY PATIENT DETAIL            ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");

		boolean exit = false;

		boolean found = false;

		String decision;

		do {
			System.out.println("\t\tENTER USERNAME: ");
			String user = input.next();

			for (int i = 0; i < info.getPatientList().size(); i++) {
				if (user.equalsIgnoreCase(info.getPatientList().get(i).getUsername())) {
					found = true;

					do {
						System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.println("\t\t|||||             MODIFY PATIENT MENU           ||||||");
						System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||                  1. NAME                         ||");
						System.out.println("\t\t||                  2. AGE                          ||");
						System.out.println("\t\t||                  3. GENDER                       ||");
						System.out.println("\t\t||                  4. PHONE NUMBER                 ||");
						System.out.println("\t\t||                  5. ADDRESS                      ||");
						System.out.println("\t\t||                  6. SICKNESS                     ||");
						System.out.println("\t\t||                  7. PREFERRED TYPE OF COUNSELLOR ||");
						System.out.println("\t\t||                  8. STATUS                       ||");
						System.out.println("\t\t||                  9. USERNAME                     ||");
						System.out.println("\t\t||                  10.PASSWORD                     ||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||                  0. BACK                         ||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.print("\t\tSELECT YOUR CHOICE: ");

						decision = input.next();
						switch (decision) {

						case "1":
							input.nextLine();
							System.out.print("\t\tENTER NEW NAME: ");
							String newName = input.nextLine();
							info.getPatientList().get(i).setName(newName);
							break;
						case "2":
							System.out.print("\t\tENTER NEW AGE: ");
							int newAge = input.nextInt();
							info.getPatientList().get(i).setAge(newAge);
							break;
						case "3":
							input.nextLine();
							System.out.print("\t\tENTER NEW GENDER: ");
							String newGender = input.next();
							info.getPatientList().get(i).setGender(newGender);
							break;
						case "4":
							System.out.print("\t\tENTER NEW PHONE NUMBER: ");
							int newTelNum = input.nextInt();
							info.getPatientList().get(i).setPhoneNumber(newTelNum);
							break;
						case "5":
							input.nextLine();
							System.out.print("\t\tENTER NEW ADDRESS: ");
							String newAddr = input.nextLine();
							info.getPatientList().get(i).setAddress(newAddr);
							break;

						case "6":
							input.nextLine();
							System.out.print("\t\tENTER NEW SICKNESS: ");
							String newSickness = input.nextLine();
							info.getPatientList().get(i).setSickness(newSickness);
							break;
						case "7":
							input.nextLine();
							System.out.print("\t\tENTER NEW PREFERRED TYPE OF COUNSELLOR: ");
							String newPreTypeCounsellor = input.nextLine();
							info.getPatientList().get(i).setPreferredTypeOfCounsellor(newPreTypeCounsellor);
							break;
						case "8":
							input.nextLine();
							System.out.print("\t\tENTER NEW STATUS: ");
							String newStatus = input.nextLine();
							info.getPatientList().get(i).setStatus(newStatus);
							break;
						case "9":
							input.nextLine();
							boolean out = false;
							String newUsername = null;
							while (!out) {
								System.out.print("\t\tENTER NEW USERNAME: ");
								newUsername = input.nextLine();
								for (int j = i; j < info.getPatientList().size(); j++) {
									if (newUsername.equalsIgnoreCase(info.getPatientList().get(j).getUsername())) {
										System.out.println("\t\tUSERNAME USED. PLEASE TRY AGAIN.");
										out = true;
									} else {
										info.getPatientList().get(i).setUsername(newUsername);
										out = true;
									}
								}
							}
							break;
						case "10":
							input.nextLine();
							System.out.print("\t\tENTER NEW PASSWORD: ");
							String newPass = input.nextLine();
							info.getPatientList().get(i).setPassword(newPass);
							break;
						case "0":
							System.out.println("\t\tEXITING...........");
							break;
						default:
							System.out.println("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
							break;
						}
						info.saveFile();

					} while (!decision.equals("0"));

				}

			}

			if (!found) {
				System.out.println("\t\tINVALID USERNAME.");
				exit = true;
			} else {
				exit = true;
			}

		} while (!exit);

	}

	//Admin can check patient details from the system. Can choose one or all.
	public void adminCheckPatientDetails() {
		String choice;
		boolean found = false;
		System.out.println("\t\t1. CHECK ONE PATIENT");
		System.out.println("\t\t2. CHECK ALL PATIENT");
		System.out.print("\t\tSELECT YOUR CHOICE: ");
		choice = input.next();
		switch (choice) {
		case "1":
			System.out.print("\t\tENTER PATIENT USERNAME: ");
			String user = input.next();

			for (int i = 0; i < info.getPatientList().size(); i++) {
				if (user.equalsIgnoreCase(info.getPatientList().get(i).getUsername())) {
					found = true;
					System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
					System.out.println("\t\t||                    PATIENT DETAIL FOR PATIENT ID "
							+ info.getPatientList().get(i).getID() + "              ||");
					System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
					System.out.println("\t\t  PATIENT NAME: " + info.getPatientList().get(i).getName());
					System.out.println("\t\t  PATIENT AGE: " + info.getPatientList().get(i).getAddress());
					System.out.println("\t\t  PATIENT GENDER: " + info.getPatientList().get(i).getGender());
					System.out.println("\t\t  PATIENT PHONE NUMBER: " + info.getPatientList().get(i).getPhoneNumber());
					System.out.println("\t\t  PATIENT ADDRESS: " + info.getPatientList().get(i).getAddress());
					System.out.println("\t\t  PATIENT PREFERRED TYPE OF COUNSELLOR: "
							+ info.getPatientList().get(i).getPreferredTypeOfCounsellor());
					System.out.println("\t\t  PATIENT SICKNESS: " + info.getPatientList().get(i).getSickness());
					System.out.println("\t\t  PATIENT STATUS: " + info.getPatientList().get(i).getStatus());
					System.out.println("\t\t  PATIENT USERNAME: " + info.getPatientList().get(i).getUsername());
					System.out.println("\t\t  PATIENT PASSWORD: " + info.getPatientList().get(i).getPassword());
					System.out.println("\t\t                            ");
					System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");

					break;
				}

			}

			if (!found) {
				System.out.println("\t\tPATIENT NOT FOUND.");
			}

			break;
		case "2":
			for (int i = 0; i < info.getPatientList().size(); i++) {
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
				System.out.println("\t\t||                    PATIENT DETAIL FOR PATIENT ID "
						+ info.getPatientList().get(i).getID() + "              ||");
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
				System.out.println("\t\t  PATIENT NAME: " + info.getPatientList().get(i).getName());
				System.out.println("\t\t  PATIENT AGE: " + info.getPatientList().get(i).getAddress());
				System.out.println("\t\t  PATIENT GENDER: " + info.getPatientList().get(i).getGender());
				System.out.println("\t\t  PATIENT PHONE NUMBER: " + info.getPatientList().get(i).getPhoneNumber());
				System.out.println("\t\t  PATIENT ADDRESS: " + info.getPatientList().get(i).getAddress());
				System.out.println("\t\t  PATIENT PREFERRED TYPE OF COUNSELLOR: "
						+ info.getPatientList().get(i).getPreferredTypeOfCounsellor());
				System.out.println("\t\t  PATIENT SICKNESS: " + info.getPatientList().get(i).getSickness());
				System.out.println("\t\t  PATIENT STATUS: " + info.getPatientList().get(i).getStatus());
				System.out.println("\t\t  PATIENT USERNAME: " + info.getPatientList().get(i).getUsername());
				System.out.println("\t\t  PATIENT PASSWORD: " + info.getPatientList().get(i).getPassword());
				System.out.println("\t\t                            ");
				System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			}

			break;

		default:
			System.out.println("\t\tINVALID INPUT");

		}
	}
	//Admin can check Counsellors details from the system. Can choose one or all.
	public void adminCheckCounsellorDetails() {

		String choice;
		boolean found = false;
		System.out.println("\t\t1. CHECK ONE COUNSELLOR");
		System.out.println("\t\t2. CHECK ALL COUNSELLOR");
		System.out.print("\t\tSELECT YOUR CHOICE: ");
		choice = input.next();
		switch (choice) {
		case "1":
			System.out.print("\t\tENTER COUNSELLOR USERNAME: ");
			String user = input.next();

			for (int i = 0; i < info.getCounsellorList().size(); i++) {
				if (user.equalsIgnoreCase(info.getCounsellorList().get(i).getUsername())) {
					found = true;

					System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
					System.out.println("\t\t||                    COUNSELLOR DETAIL FOR COUNSELLOR ID "
							+ info.getCounsellorList().get(i).getID() + "              ||");
					System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
					System.out.println("\t\t  COUNSELLOR NAME: " + info.getCounsellorList().get(i).getName());
					System.out.println("\t\t  COUNSELLOR AGE: " + info.getCounsellorList().get(i).getAge());
					System.out.println("\t\t  COUNSELLOR GENDER: " + info.getCounsellorList().get(i).getGender());
					System.out.println(
							"\t\t  COUNSELLOR PHONE NUMBER: " + info.getCounsellorList().get(i).getPhoneNumber());
					System.out.println("\t\t  COUNSELLOR ADDRESS: " + info.getCounsellorList().get(i).getAddress());
					System.out.println("\t\t  COUNSELLOR EXPERTISE: " + info.getCounsellorList().get(i).getExpertise());
					System.out.println(
							"\t\t  COUNSELLOR QUALIFICATIOM: " + info.getCounsellorList().get(i).getQualification());
					System.out.println("\t\t  COUNSELLOR LEVEL OF EXPERTISE: "
							+ info.getCounsellorList().get(i).getLevelOfExpertise());
					System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getCounsellorList().get(i).getUsername());
					System.out.println("\t\t  COUNSELLOR PASSWORD: " + info.getCounsellorList().get(i).getPassword());
					System.out.println("\t\t                            ");
					System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
					break;
				}

			}

			if (!found) {
				System.out.println("\t\tCOUNSELLOR NOT FOUND.");
			}

			break;
		case "2":
			for (int i = 0; i < info.getCounsellorList().size(); i++) {
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
				System.out.println("\t\t||                    COUNSELLOR DETAIL FOR COUNSELLOR ID "
						+ info.getCounsellorList().get(i).getID() + "              ||");
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
				System.out.println("\t\t  COUNSELLOR NAME: " + info.getCounsellorList().get(i).getName());
				System.out.println("\t\t  COUNSELLOR AGE: " + info.getCounsellorList().get(i).getAge());
				System.out.println("\t\t  COUNSELLOR GENDER: " + info.getCounsellorList().get(i).getGender());
				System.out
						.println("\t\t  COUNSELLOR PHONE NUMBER: " + info.getCounsellorList().get(i).getPhoneNumber());
				System.out.println("\t\t  COUNSELLOR ADDRESS: " + info.getCounsellorList().get(i).getAddress());
				System.out.println("\t\t  COUNSELLOR EXPERTISE: " + info.getCounsellorList().get(i).getExpertise());
				System.out.println(
						"\t\t  COUNSELLOR QUALIFICATIOM: " + info.getCounsellorList().get(i).getQualification());
				System.out.println("\t\t  COUNSELLOR LEVEL OF EXPERTISE: "
						+ info.getCounsellorList().get(i).getLevelOfExpertise());
				System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getCounsellorList().get(i).getUsername());
				System.out.println("\t\t  COUNSELLOR PASSWORD: " + info.getCounsellorList().get(i).getPassword());
				System.out.println("\t\t                            ");
				System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			}

			break;

		default:
			System.out.println("\t\tINVALID INPUT");

		}
	}

	//Admin can check Appointment details from the system. Can choose one or all.
	public void adminCheckAppointmentDetails() {
		String choice;
		boolean found = false;
		System.out.println("\t\t1. CHECK ONE APPOINTMENT");
		System.out.println("\t\t2. CHECK ALL APPOINTMENTS");
		System.out.print("\t\tSELECT YOUR CHOICE: ");
		choice = input.next();
		switch (choice) {
		case "1":
			System.out.print("\t\tENTER APPOINTMENT ID: ");
			int id = input.nextInt();

			for (int i = 0; i < info.getAppointmentList().size(); i++) {
				if (id == info.getAppointmentList().get(i).getID()) {
					found = true;

					System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
					System.out.println("\t\t||                           APPOINTMENT ID "
							+ info.getAppointmentList().get(i).getID() + "                      ||");
					System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
					System.out.println("\t\t  DATE: " + info.getAppointmentList().get(i).getDate());
					System.out.println("\t\t  MODE OF CONSULTATION: " + info.getAppointmentList().get(i).getMode());
					System.out.println("\t\t  PATIENT USERNAME: " + info.getAppointmentList().get(i).getPatient());
					System.out
							.println("\t\t  COUNSELLOR USERNAME: " + info.getAppointmentList().get(i).getCounsellor());
					System.out.println("\t\t  TIME: " + info.getAppointmentList().get(i).getTime());
					System.out.println("                                                                          ");
					System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
					break;
				}
				
			}

			if (!found) {
				System.out.println("\t\tAPPOINTMENT NOT FOUND.");
			}

			break;
		case "2":
			for (int i = 0; i < info.getAppointmentList().size(); i++) {
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
				System.out.println("\t\t||                           APPOINTMENT ID "
						+ info.getAppointmentList().get(i).getID() + "                      ||");
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
				System.out.println("\t\t  DATE: " + info.getAppointmentList().get(i).getDate());
				System.out.println("\t\t  MODE OF CONSULTATION: " + info.getAppointmentList().get(i).getMode());
				System.out.println("\t\t  PATIENT USERNAME: " + info.getAppointmentList().get(i).getPatient());
				System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getAppointmentList().get(i).getCounsellor());
				System.out.println("\t\t  TIME: " + info.getAppointmentList().get(i).getTime());
				System.out.println("                                                                          ");
				System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			}

			break;

		default:
			System.out.println("\t\tINVALID INPUT");
		}
	}

	//Admin can check Admin details from the system. Can choose one or all.
	public void checkAdminDetail() {
		
		String choice;
		boolean found = false;
		System.out.println("\t\t1. CHECK ONE ADMIN");
		System.out.println("\t\t2. CHECK ALL ADMIN");
		System.out.print("\t\tSELECT YOUR CHOICE: ");
		choice = input.next();
		switch(choice)
		{
		case "1":
			System.out.print("\t\tENTER COUNSELLOR USERNAME: ");
			String user = input.next();
			
			for (int i = 0; i < info.getAdminList().size(); i++) {
				if (user.equalsIgnoreCase(info.getAdminList().get(i).getUsername())) {
					found = true;
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
				System.out.println("\t\t||                    ADMIN DETAIL FOR ADMIN ID "
						+ info.getAdminList().get(i).getID() + "                  ||");
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
				System.out.println("\t\t  ADMIN USERNAME: " + info.getAdminList().get(i).getUsername());
				System.out.println("\t\t  ADMIN PASSWORD: " + info.getAdminList().get(i).getPassword());
				System.out.println("\t\t                            ");
				System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
				break;
				}
			}
			
			if (!found) {
				System.out.println("\t\tADMIN NOT FOUND.");
			}
			break;
		
		case "2":
		for (int i = 0; i < info.getAdminList().size(); i++) {
			System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
			System.out.println("\t\t||                    ADMIN DETAIL FOR ADMIN ID "
					+ info.getAdminList().get(i).getID() + "                  ||");
			System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			System.out.println("\t\t  ADMIN USERNAME: " + info.getAdminList().get(i).getUsername());
			System.out.println("\t\t  ADMIN PASSWORD: " + info.getAdminList().get(i).getPassword());
			System.out.println("\t\t                            ");
			System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
		}
		break;
		
		default:
			System.out.println("\t\tINVALID INPUT");
		}
	}
	
	//Admin can remove Counsellors from the system.

	public void removeCounsellorDetails()

	{

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||          REMOVE COUNSELLOR DETAIL         ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");

		boolean exit = false;

		while (!exit)

		{
			System.out.println(" ");

			System.out.print("\t\tPLEASE ENTER THE USERNAME: ");

			String storeUsername = input.next();

			int storeID = -1;

			for (int i = 0; i < info.getCounsellorList().size(); i++)

			{

				if (storeUsername.equalsIgnoreCase(info.getCounsellorList().get(i).getUsername()))

				{

					storeID = i;
					break;

				}

			}

			if (storeID != -1)

			{

				info.getCounsellorList().remove(storeID);
				info.saveFile();
				System.out.println("\t\tSUCCESSFULLY REMOVED!");
				exit = true;

			} else {

				System.out.println("\t\tINVALID USERNAME ENTERED. PLEASE TRY AGAIN!");
				exit = true;

			}

		}

	}

	//Admin can modify Counsellor details from the system. 
	public void modifyCounsellorDetails()

	{

		boolean exit = false;

		boolean found = false;

		String decision;

		do {
			System.out.print("ENTER USERNAME: ");
			String user = input.next();

			for (int i = 0; i < info.getCounsellorList().size(); i++) {
				if (user.equalsIgnoreCase(info.getCounsellorList().get(i).getUsername())) {
					found = true;

					do {
						System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.println("\t\t|||||            MODIFY COUNSELLOR MENU         ||||||");
						System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||                  1. NAME                         ||");
						System.out.println("\t\t||                  2. AGE                          ||");
						System.out.println("\t\t||                  3. GENDER                       ||");
						System.out.println("\t\t||                  4. PHONE NUMBER                 ||");
						System.out.println("\t\t||                  5. ADDRESS                      ||");
						System.out.println("\t\t||                  6. EXPERTISE                    ||");
						System.out.println("\t\t||                  7. QUALIFICATION                ||");
						System.out.println("\t\t||                  8. LEVEL OF EXPERTISE           ||");
						System.out.println("\t\t||                  9. USERNAME                     ||");
						System.out.println("\t\t||                  10.PASSWORD                     ||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||                  0. BACK                         ||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.print("\t\tSELECT YOUR CHOICE");

						decision = input.next();
						switch (decision) {

						case "1":
							input.nextLine();
							System.out.print("\t\tENTER NEW NAME: ");
							String newName = input.nextLine();
							info.getCounsellorList().get(i).setName(newName);
							break;
						case "2":
							System.out.print("\t\tENTER NEW AGE: ");
							int newAge = input.nextInt();
							info.getCounsellorList().get(i).setAge(newAge);
							break;
						case "3":
							input.nextLine();
							System.out.print("\t\tENTER NEW GENDER: ");
							String newGender = input.next();
							info.getCounsellorList().get(i).setGender(newGender);
							break;
						case "4":
							System.out.print("\t\tENTER NEW PHONE NUMBER: ");
							int newTelNum = input.nextInt();
							info.getCounsellorList().get(i).setPhoneNumber(newTelNum);
							break;
						case "5":
							input.nextLine();
							System.out.print("\t\tENTER NEW ADDRESS: ");
							String newAddr = input.nextLine();
							info.getCounsellorList().get(i).setAddress(newAddr);
							break;
						case "6":
							input.nextLine();
							System.out.print("\t\tENTER NEW EXPERTISE: ");
							String newExpertise = input.nextLine();
							info.getCounsellorList().get(i).setExpertise(newExpertise);
							break;
						case "7":
							input.nextLine();
							System.out.print("\t\tENTER NEW QUALIFICATION: ");
							String newQualification = input.nextLine();
							info.getCounsellorList().get(i).setQualification(newQualification);
							break;
						case "8":
							input.nextLine();
							System.out.print("\t\tENTER NEW ADDRESS: ");
							String newLOE = input.nextLine();
							info.getCounsellorList().get(i).setLevelOfExpertise(newLOE);
							break;

						case "9":
							input.nextLine();
							boolean out = false;
							String newUsername = null;
							while (!out) {
								System.out.print("\t\tENTER NEW USERNAME: ");
								newUsername = input.nextLine();
								for (int j = i; j < info.getCounsellorList().size(); j++) {
									if (newUsername.equalsIgnoreCase(info.getCounsellorList().get(j).getUsername())) {
										System.out.println("\t\tUSERNAME USED. PLEASE TRY AGAIN.");
										out = true;
									} else {
										info.getCounsellorList().get(i).setUsername(newUsername);
										out = true;
									}
								}
							}
							break;
						case "10":
							input.nextLine();
							System.out.println("\t\tENTER NEW PASSWORD: ");
							String newPass = input.nextLine();
							info.getCounsellorList().get(i).setPassword(newPass);
							break;
						case "0":
							System.out.println("\t\tEXITING...........");
							break;

						default:
							System.out.println("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
							break;
						}

						info.saveFile();

					} while (!decision.equalsIgnoreCase("0"));
				}

			}

			if (!found) {
				System.out.println("\t\tINVALID USERNAME.");
				exit = true;
			} else {
				exit = true;
			}

		} while (!exit);

	}

	//Admin can remove Admin details from the system. 
	public void removeAdminDetails()

	{

		System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
		System.out.println("\t\t|||||            REMOVE ADMIN DETAIL            ||||||");
		System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");

		boolean exit = false;

		while (!exit)

		{
			System.out.println(" ");

			System.out.print("\t\tPLEASE ENTER THE USERNAME: ");

			String storeUsername = input.next();

			int storeID = -1;

			for (int i = 0; i < info.getAdminList().size(); i++)

			{

				if (storeUsername.equalsIgnoreCase(info.getAdminList().get(i).getUsername()))

				{

					storeID = i;
					break;

				}

			}

			if (storeID != -1)

			{

				info.getAdminList().remove(storeID);
				info.saveFile();
				System.out.println("\t\tSUCCESSFULLY REMOVED!");
				exit = true;

			} else {

				System.out.println("\t\tINVALID USERNAME ENTERED. PLEASE TRY AGAIN!");
				exit = true;

			}

		}

	}
	
	//Admin can remove Admin from the system. 

	public void modifyAdminDetails()

	{

		boolean exit = false;

		boolean found = false;

		String decision;

		do {
			System.out.println("ENTER USERNAME: ");
			String user = input.next();

			for (int i = 0; i < info.getAdminList().size(); i++) {
				if (user.equalsIgnoreCase(info.getAdminList().get(i).getUsername())) {
					found = true;

					do {
						System.out.println("\n\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.println("\t\t|||||            MODIFY COUNSELLOR MENU         ||||||");
						System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||                  1. USERNAME                     ||");
						System.out.println("\t\t||                  2. PASSWORD                     ||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||                  0. BACK                         ||");
						System.out.println("\t\t||                                                  ||");
						System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||");
						System.out.print("\t\tSELECT YOUR CHOICE: ");

						decision = input.next();
						switch (decision) {

						case "1":
							input.nextLine();
							boolean out = false;
							String newUsername = null;
							while (!out) {
								System.out.print("\t\tENTER NEW USERNAME: ");
								newUsername = input.next();
								for (int j = i; j < info.getAdminList().size(); j++) {
									if (newUsername.equalsIgnoreCase(info.getAdminList().get(j).getUsername())) {
										System.out.println("\t\tUSERNAME USED. PLEASE TRY AGAIN.");
										out = true;
									} else {
										info.getAdminList().get(i).setUsername(newUsername);
										out = true;
									}
								}
							}
							break;
						case "2":
							input.nextLine();
							System.out.println("\t\tENTER NEW PASSWORD: ");
							String newPass = input.next();
							info.getAdminList().get(i).setPassword(newPass);
							break;
						case "0":
							System.out.println("\t\tEXITING...........");
							break;

						default:
							System.out.println("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
							break;
						}

						info.saveFile();

					} while (!decision.equalsIgnoreCase("0"));
				}

			}

			if (!found) {
				System.out.println("\t\tINVALID USERNAME.");
				exit = true;
			} else {
				exit = true;
			}

		} while (!exit);

	}
	
	//Admin can check modify appointment details in the system.

	public void adminModifyAppointmentTime() {
		int appointmentID = -1;
		boolean exist = false;
		for (int i = 0; i < info.getAppointmentList().size(); i++) {
			System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
			System.out.println("\t\t||                           APPOINTMENT ID "
					+ info.getCounsellorList().get(i).getID() + "                      ||");
			System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			System.out.println("\t\t  DATE: " + info.getAppointmentList().get(i).getDate());
			System.out.println("\t\t  MODE OF CONSULTATION: " + info.getAppointmentList().get(i).getMode());
			System.out.println("\t\t  PATIENT USERNAME: " + info.getAppointmentList().get(i).getPatient());
			System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getAppointmentList().get(i).getCounsellor());
			System.out.println("\t\t  TIME: " + info.getAppointmentList().get(i).getTime());
			System.out.println("                                                                          ");
			System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
		}
		System.out.print("\t\tPLEASE ENTER THE ID OF THE APPOINTMENT YOU DESIRE TO CHANGE: ");

		boolean patientExist = false;
		boolean counsellorExist = false;
		boolean timeClash = false;
		boolean sameDate = false;

		appointmentID = input.nextInt();

		for (int i = 0; i < info.getAppointmentList().size(); i++) {
			if (appointmentID == info.getAppointmentList().get(i).getID()) {

				exist = true;
				System.out.print("\t\tPLEASE ENTER NEW DATE (EXAMPLE: X-XX-XXXX): ");
				String newDate = input.next();
				for (int j = 0; j < info.getAppointmentList().size(); j++) {
					if (newDate.equalsIgnoreCase(info.getAppointmentList().get(j).getDate())) {
						sameDate = true;
					}
				}
				System.out.print("\t\tPLEASE ENTER NEW MODE OF CONSULTATION (ONLINE OR PHYSICAL): ");
				String newMode = input.next();
				System.out.print("PLEASE ENTER NEW PATIENT: ");
				String newPatient = input.next();
				for (int j = 0; j < info.getPatientList().size(); j++) {
					if (newPatient.equalsIgnoreCase(info.getPatientList().get(j).getUsername())) {
						patientExist = true;
					}
				}
				System.out.print("\t\tPLEASE ENTER NEW COUNSELLOR: ");
				String newCounsellor = input.next();
				for (int j = 0; j < info.getCounsellorList().size(); j++) {
					if (newCounsellor.equalsIgnoreCase(info.getCounsellorList().get(j).getUsername())) {
						counsellorExist = true;
					}
				}
				System.out.print("\t\tPLEASE ENTER NEW TIME (EXAMPLE: 12pm-12pm): ");
				String newTime = input.next();
				for (int j = 0; j < info.getAppointmentList().size(); j++) {
					if (newTime.equalsIgnoreCase(info.getAppointmentList().get(j).getTime())) {
						timeClash = true;
					}
				}

				if (!patientExist || !counsellorExist || timeClash && sameDate) {
					System.out.println("\t\tTHE TIME SLOT THAT YOU TRIED TO CHANGE HAS ISSUES.");
				} else {
					info.getAppointmentList().get(i).setDate(newDate);
					info.getAppointmentList().get(i).setMode(newMode);
					info.getAppointmentList().get(i).setPatient(newPatient);
					info.getAppointmentList().get(i).setCounsellor(newCounsellor);
					info.getAppointmentList().get(i).setTime(newTime);
					info.saveFile();
				}

				break;

			}

		}

		if (!exist) {
			System.out.println("\t\tINVALID USERNAME.");
		}

	}

	//Admin can remove appointment details from the system.
	public void removeAppointmentTime() {
		boolean exit = false;

		while (!exit) {
			for (int i = 0; i < info.getAppointmentList().size(); i++) {
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||");
				System.out.println("\t\t||                           APPOINTMENT ID "
						+ info.getCounsellorList().get(i).getID() + "                      ||");
				System.out.println("\t\t|||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
				System.out.println("\t\t  DATE: " + info.getAppointmentList().get(i).getDate());
				System.out.println("\t\t  MODE OF CONSULTATION: " + info.getAppointmentList().get(i).getMode());
				System.out.println("\t\t  PATIENT USERNAME: " + info.getAppointmentList().get(i).getPatient());
				System.out.println("\t\t  COUNSELLOR USERNAME: " + info.getAppointmentList().get(i).getCounsellor());
				System.out.println("\t\t  TIME: " + info.getAppointmentList().get(i).getTime());
				System.out.println("                                                                          ");
				System.out.println("\t\t||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||||\n");
			}
			System.out.print("\t\tPLEASE ENTER THE ID OF THE APPOINTMENT YOU DESIRE TO REMOVE: ");
			int storeID = input.nextInt();
			for (int i = 0; i < info.getPatientList().size(); i++) {
				if (storeID == info.getAppointmentList().get(i).getID()) {
					storeID = i;
					break;
				}
			}
			if (storeID != -1) {
				info.getAppointmentList().remove(storeID);
				info.saveFile();
				exit = true;
			} else {
				System.out.println("\t\tINVALID ID ENTERED. PLEASE TRY AGAIN!");
			}
		}
	}

}