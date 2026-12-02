package main;
import java.io.*;
import java.util.Random;

public class Question2 {
	public static void main(String[] args) {
		Random r = new Random();
		try(FileWriter fr = new FileWriter("array.txt")) {
			for(int i=0; i<100; i++) {
				String num = String.valueOf(r.nextInt(1,101));
				fr.write(num);
				fr.write(" ");
			}
			System.out.println("File written sucessfully");
		}catch(IOException e) {
			System.err.println("Error while writing the file: " + e.getMessage());
		}
	}
}
