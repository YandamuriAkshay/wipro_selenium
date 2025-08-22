package javafilehandling;

import java.io.FileWriter;
import java.io.IOException;

public class Topic3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			FileWriter writer = new FileWriter("myFile.txt");
			writer.write("Learning File Handling In Java!!!");
			writer.close();
			System.out.println("Successfully Written.....");
		} catch (IOException e) {
			// TODO: handle exception
			System.out.println("An error has Occured...");
			e.printStackTrace();
		}
	}

}
