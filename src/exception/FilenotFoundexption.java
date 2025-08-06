package exception;

import java.io.FileReader;
import java.io.File;
import java.io.IOException;

public class FilenotFoundexption {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		File file=new File("C:\\Users\\pediv\\OneDrive\\Desktop\\text.txt");
		FileReader fr=new FileReader(file);
		int temp=0;
		while((temp=fr.read())!=-1) {
			System.out.println((char)temp);
		}

	}

}
