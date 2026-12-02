package main;
import java.io.*;

public class Question1 {
	public static void main(String[] args) {
		String content = "this is my pet";
		try(FileWriter fr = new FileWriter("123.txt")){
			byte[] c = content.getBytes();
			for(int i=0; i<c.length; i++) {
				fr.write(c[i]);
			}
			
			System.out.print("File written sucessfully.");
		}catch(IOException e){
			System.err.println("Error while writing the file: " + e.getMessage());
		}
		
	}
}
