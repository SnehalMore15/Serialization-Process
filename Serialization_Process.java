package com.SerializationProcess;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class Serialization_Process {

	public static void main(String[] args) throws Exception {

		Student s = new Student(101, "Snehal", "Pune", 25000, 21, "BCS", "ABC College", 9876543210L, 'F', 85.5f,
				"sneha@gmail.com", "Mamurdi", 15, true, 450);

		final String FILE_PATH = "C:/java material/studentData.txt";

		try (FileOutputStream file = new FileOutputStream(FILE_PATH);
				ObjectOutputStream obj = new ObjectOutputStream(file)) {

			obj.writeObject(s);

			System.out.println("File generated successfully...!");
		}
	}
}
