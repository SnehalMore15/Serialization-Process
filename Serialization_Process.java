package com.SerializationProcess;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.IOException;

public class Serialization_Process {

	public static void main(String[] args) throws IOException {

		Student s = new Student(101, "Snehal", "Pune", 25000, 21, "BCS", "ABC College", 9876543210L, 'F', 85.5f,
				"snehal@gmail.com", "Mamurdi", 15, true, 450);

		FileOutputStream file = new FileOutputStream("C:/java material/studentData.txt");

		ObjectOutputStream obj = new ObjectOutputStream(file);

		obj.writeObject(s);

		System.out.println("File generated successfully...!");

		obj.close();
		file.close();
	}
}
