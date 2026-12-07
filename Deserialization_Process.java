package com.SerializationProcess;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class Deserialization_Process {

	public static void main(String[] args) throws Exception {

		final String FILE_PATH = "C:/java material/studentData.txt";

		try (FileInputStream file = new FileInputStream(FILE_PATH);
				ObjectInputStream obj = new ObjectInputStream(file)) {

			Student s = (Student) obj.readObject();

			System.out.println(s.studId + " " + s.name + " " + s.city + " " + s.fees + " " + s.age + " " + s.course
					+ " " + s.college + " " + s.mobile + " " + s.gender + " " + s.percentage + " " + s.email + " "
					+ s.address + " " + s.rollNo + " " + s.isPassed + " " + s.marks);
		}
	}
}
