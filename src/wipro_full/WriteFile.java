package wipro_full;
import java.io.FileWriter;
import java.io.IOException;
public class WriteFile {
	public static void main(String[] args) {
		try(FileWriter fw = new FileWriter("Student.txt")){
			fw.write("Raja is learning Java\n");
			fw.write("Day 1: Interface done");
			System.out.println("File Written Successfully");
		} catch(IOException e) {
			System.out.println("Error:" + e.getMessage());
		} 
	}
}
