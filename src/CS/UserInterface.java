package CS;

import java.util.Scanner;

public class UserInterface {
	private static AdminConsole ac = new AdminConsole();
	private static UserConsole uc = new UserConsole();
	private static Scanner input = new Scanner(System.in);

	public static void main(String[] args) throws Exception {
		uc.info.checkFileExist();
		boolean exit = false;
		while (!exit) {
			ac.info.loadFile();
			uc.info.loadFile();
			uc.printMainMenu();
			String choice1, choice2, choice3;
			choice1 = input.next();
			switch (choice1) {
			case "1":
				do {
					uc.printPatientMenu();
					choice2 = input.next();
					int id = -1;

					switch (choice2) {
					case "1":
						input.nextLine();
						uc.registerPatient();
						break;
					case "2":
						id = uc.patientLogin();

						if (id >= 0 || id != -1) {

							do {
								uc.printPatientLoginMenu(id);
								choice3 = input.next();
								switch (choice3) {
								case "1":
									uc.patientShowDetail(id);
									break;
								case "2":
									uc.patientAppointmentTime(id);
									break;
								case "3":
									uc.patientShowCounsellorDetail(id);
									break;
								case "0":
									System.out.print("\t\tEXITING......");
									break;
								default:
									System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
									break;
								}
							} while (!choice3.equals("0"));
						}
						break;

					case "0":
						System.out.print("\t\tEXITING......");
						break;
						
					default:
						System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
						break;
					}

				} while (!choice2.equals("0"));
				break;

			case "2":
				do {
					uc.printCounsellorMenu();
					choice2 = input.next();
					int id = -1;
					switch (choice2) {
					case "1":
						id = uc.counsellorLogin();

						if (id >= 0) {
							do {
								uc.printCounsellorLoginMenu(id);
								choice3 = input.next();
								switch (choice3) {
								case "1":
									uc.counsellorShowDetail(id);
									break;
								case "2":
									uc.counsellorAppointmentTime(id);
									break;
								case "3":
									uc.counsellorShowPatientDetail(id);
									break;
								case "0":
									System.out.print("\t\tEXITING......");
									break;
								default:
									System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
									break;
								}

							} while (!choice3.equalsIgnoreCase("0"));
						}
						break;

					case "0":
						System.out.print("\t\tEXITING......");
						break;
					default:
						System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
						break;

					}

				} while (!choice2.equals("0"));
				break;
			case "3":
				do {
					ac.adminPage();
					choice2 = input.next();
					int id = -1;
					switch (choice2) {
					case "1":
						ac.registerAdmin();
						break;
					case "2":
						id = ac.adminLogin();

						if (id >= 0 || id != -1) {

							do {
								ac.adminLoginPage(id);
								choice3 = input.next();
								switch (choice3) {
								case "1":
									ac.addPatient();
									break;
								case "2":
									ac.addCounsellor();
									break;
								case "3":
									ac.addAdmin();
									break;
								case "4":
									ac.registerAppointment();
									break;
								case "5":
									ac.adminCheckPatientDetails();
									break;
								case "6":
									ac.adminCheckCounsellorDetails();
									break;
								case "7":
									ac.adminCheckAppointmentDetails();
									break;
								case "8":
									ac.checkAdminDetail();
									break;
								case "9":
									ac.modifyPatientDetails();
									break;
								case "10":
									ac.modifyCounsellorDetails();
									break;
								case "11":
									ac.adminModifyAppointmentTime();
									break;
								case "12":
									ac.modifyAdminDetails();
									break;
								case "13":
									ac.removePatientDetails();
									break;
								case "14":
									ac.removeCounsellorDetails();
									break;
								case "15":
									ac.removeAppointmentTime();
									break;
								case "16":
									ac.removeAdminDetails();
									break;
								case "0":
									System.out.print("\t\tEXITING......");
									break;
								default:
									System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
									break;
								}
							} while (!choice3.equals("0"));
						}
						break;

					case "0":
						System.out.print("\t\tEXITING......");
						break;
						
					default:
						System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
						break;
					}

				} while (!choice2.equals("0"));
				break;

			case "4":
				uc.FAQ();
				break;

			case "0":
				System.out.print("\t\tTHANK YOU FOR USING OUR SYSTEM! ");
				exit = true;
				break;
				
				
			default:
				System.out.print("\t\tINVALID INPUT. PLEASE TRY AGAIN.");
				break;
			}

		}
	}

}
