package CS;

import java.io.BufferedReader;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class UserInformation {
	// We open an arrayList for each Class to objects to the arrayList.
	private ArrayList<Patient> patientList = new ArrayList<Patient>();
	private ArrayList<Counsellor> counsellorList = new ArrayList<Counsellor>();
	private ArrayList<Admin> adminList = new ArrayList<Admin>();
	private ArrayList<Appointment> appointmentList = new ArrayList<Appointment>();
	private File patientFile = new File("patient.txt");
	private File counsellorFile = new File("counsellor.txt");
	private File adminFile = new File("admin.txt");
	private File appointmentFile = new File("appointment.txt");

	public ArrayList<Patient> getPatientList() {
		return patientList;
	}

	public void setPatientList(ArrayList<Patient> p) {
		patientList = p;
	}

	public ArrayList<Counsellor> getCounsellorList() {
		return counsellorList;
	}

	public void setCounsellorList(ArrayList<Counsellor> c) {
		counsellorList = c;
	}

	public ArrayList<Admin> getAdminList() {
		return adminList;
	}

	public void setAdminList(ArrayList<Admin> a) {
		adminList = a;
	}

	public ArrayList<Appointment> getAppointmentList() {
		return appointmentList;
	}

	public void setAppointmentList(ArrayList<Appointment> ap) {
		appointmentList = ap;
	}

	// The add method is to add objects from the specific class to the arrayList if
	// called.
	public void addPatientList(String name, int age, String gender, int phoneNumber, String address, String username,
			String password, String sickness, String preferredTypeOfCounsellor, String status) {
		int id = patientList.size() + 1;
		Patient patient = new Patient(id, name, age, gender, phoneNumber, address, username, password, sickness,
				preferredTypeOfCounsellor, status);
		patientList.add(patient);
	}

	public void addCounsellorList(String name, int age, String gender, int phoneNumber, String address, String username,
			String password, String expertise, String qualification, String levelOfExpertise) {
		int id = counsellorList.size() + 1;
		Counsellor counsellor = new Counsellor(id, name, age, gender, phoneNumber, address, username, password,
				expertise, qualification, levelOfExpertise);
		counsellorList.add(counsellor);
	}

	public void addAdminList(String username, String password) {
		int id = adminList.size() + 1;
		Admin admin = new Admin(id, username, password);
		adminList.add(admin);
	}

	public void addAppointmentList(String date, String mode, String counsellor, String patient, String time) {
		int id = appointmentList.size() + 1;
		Appointment appointment = new Appointment(id, date, mode, counsellor, patient, time);
		appointmentList.add(appointment);
	}

	// to check if the file exists, if not, it will create a new file.
	public void checkFileExist() throws Exception {
		if (!patientFile.exists()) {
			patientFile.createNewFile();
		} else
			;
		if (!counsellorFile.exists()) {
			counsellorFile.createNewFile();
		} else
			;
		if (!adminFile.exists()) {
			adminFile.createNewFile();
		} else
			;
		if (!appointmentFile.exists()) {
			appointmentFile.createNewFile();
		} else
			;
	}

	/*
	 * the loadFile method is when the main (User Interface class) opens, it will
	 * load the text file and add all details from the text file into the ArrayList.
	 * 
	 */
	public void loadFile() throws Exception {
		String line;
		BufferedReader patientReader = new BufferedReader(new FileReader(patientFile));
		BufferedReader counsellorReader = new BufferedReader(new FileReader(counsellorFile));
		BufferedReader adminReader = new BufferedReader(new FileReader(adminFile));
		BufferedReader appointmentReader = new BufferedReader(new FileReader(appointmentFile));
		patientList.clear();
		patientList.clear();
		adminList.clear();
		appointmentList.clear();

		while ((line = patientReader.readLine()) != null) {
			String[] parts = line.split("/");
			int id = Integer.parseInt(parts[0].trim());
			String pName = parts[1];
			int pAge = Integer.parseInt(parts[2].trim());
			String pGender = parts[3];
			int pPhoneNum = Integer.parseInt(parts[4].trim());
			String pAddress = parts[5];
			String pUsername = parts[6];
			String pPassword = parts[7];
			String sickness = parts[8];
			String preferredType = parts[9];
			String status = parts[10];
			Patient p = new Patient(id, pName, pAge, pGender, pPhoneNum, pAddress, pUsername, pPassword, sickness,
					preferredType, status);
			patientList.add(p);

		}
		while ((line = counsellorReader.readLine()) != null) {
			String[] parts = line.split("/");
			int id = Integer.parseInt(parts[0].trim());
			String cName = parts[1];
			int cAge = Integer.parseInt(parts[2].trim());
			String cGender = parts[3];
			int cPhoneNum = Integer.parseInt(parts[4].trim());
			String cAddress = parts[5];
			String cUsername = parts[6];
			String cPassword = parts[7];
			String expertise = parts[8];
			String qualification = parts[9];
			String levelOfExpertise = parts[10];
			Counsellor c = new Counsellor(id, cName, cAge, cGender, cPhoneNum, cAddress, cUsername, cPassword,
					expertise, qualification, levelOfExpertise);
			counsellorList.add(c);
		}

		while ((line = adminReader.readLine()) != null) {
			String[] parts = line.split("/");
			int id = Integer.parseInt(parts[0].trim());
			String aUsername = parts[1];
			String aPassword = parts[2];
			Admin a = new Admin(id, aUsername, aPassword);
			adminList.add(a);
		}

		while ((line = appointmentReader.readLine()) != null) {
			String[] parts = line.split("/");
			int id = Integer.parseInt(parts[0].trim());
			String date = parts[1];
			String mode = parts[2];
			String patient = parts[3];
			String counsellor = parts[4];
			String time = parts[5];
			Appointment ap = new Appointment(id, date, mode, counsellor, patient, time);
			appointmentList.add(ap);
		}
		patientReader.close();
		counsellorReader.close();
		adminReader.close();
		appointmentReader.close();
	}

	// To save file, when an object is added to an arrayList, this method will be
	// called to save the arrayList into the file.
	public void saveFile() {
		try (FileWriter patientWriter = new FileWriter(patientFile, false);
				FileWriter counsellorWriter = new FileWriter(counsellorFile, false);
				FileWriter adminWriter = new FileWriter(adminFile, false);
				FileWriter appointmentWriter = new FileWriter(appointmentFile, false);) {

			for (int i = 0; i < patientList.size(); i++) {
				int id = patientList.get(i).getID();
				String pName = patientList.get(i).getName();
				int pAge = patientList.get(i).getAge();
				String pGender = patientList.get(i).getGender();
				int pPhoneNum = patientList.get(i).getPhoneNumber();
				String pAddress = patientList.get(i).getAddress();
				String pUsername = patientList.get(i).getUsername();
				String pPassword = patientList.get(i).getPassword();
				String sickness = patientList.get(i).getSickness();
				String preferredType = patientList.get(i).getPreferredTypeOfCounsellor();
				String status = patientList.get(i).getStatus();
				String save = String.format("%d/%s/%d/%s/%d/%s/%s/%s/%s/%s/%s\n", id, pName, pAge, pGender, pPhoneNum,
						pAddress, pUsername, pPassword, sickness, preferredType, status);
				patientWriter.write(save);
			}

			for (int i = 0; i < counsellorList.size(); i++) {
				int id = counsellorList.get(i).getID();
				String cName = counsellorList.get(i).getName();
				int cAge = counsellorList.get(i).getAge();
				String cGender = counsellorList.get(i).getGender();
				int cPhoneNum = counsellorList.get(i).getPhoneNumber();
				String cAddress = counsellorList.get(i).getAddress();
				String cUsername = counsellorList.get(i).getUsername();
				String cPassword = counsellorList.get(i).getPassword();
				String expertise = counsellorList.get(i).getExpertise();
				String qualification = counsellorList.get(i).getQualification();
				String levelOfExpertise = counsellorList.get(i).getLevelOfExpertise();
				String save = String.format("%d/%s/%d/%s/%d/%s/%s/%s/%s/%s/%s\n", id, cName, cAge, cGender, cPhoneNum,
						cAddress, cUsername, cPassword, expertise, qualification, levelOfExpertise);
				counsellorWriter.write(save);
			}
			
			for (int i = 0; i < adminList.size(); i++) {
				int id = adminList.get(i).getID();
				String aUsername = adminList.get(i).getUsername();
				String aPassword = adminList.get(i).getPassword();
				String save = String.format("%d/%s/%s\n", id, aUsername, aPassword);
				adminWriter.write(save);
			}
			
			
			for (int i = 0; i < appointmentList.size(); i++) {
				int id = appointmentList.get(i).getID();
				String date = appointmentList.get(i).getDate();
				String mode = appointmentList.get(i).getMode();
				String patient = appointmentList.get(i).getPatient();
				String counsellor = appointmentList.get(i).getCounsellor();
				String time = appointmentList.get(i).getTime();
				String save = String.format("%d/%s/%s/%s/%s/%s\n", id, date, mode, patient, counsellor, time);
				appointmentWriter.write(save);
			}

		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
