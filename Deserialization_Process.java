package com.SerializationProcess;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Deserialization_Process {

	public static void main(String[] args) throws IOException, ClassNotFoundException {

		FileInputStream file = new FileInputStream("C:/java material/studData.txt");

		ObjectInputStream obj = new ObjectInputStream(file);

		Student s = (Student) obj.readObject();

		System.out.println(s.studId + " " + s.name + " " + s.city + " " + s.fees + " " + s.age + " " + s.course + " "
				+ s.college + " " + s.mobile + " " + s.gender + " " + s.percentage + " " + s.email + " " + s.address
				+ " " + s.rollNo + " " + s.isPassed + " " + s.marks);

		obj.close();
		file.close();
	}
}
