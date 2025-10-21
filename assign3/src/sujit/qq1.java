package sujit;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class qq1 {
	@SuppressWarnings("resource")
	public static void main(String []args) {
		try {
			
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter the file name: ");
		String str =sc.nextLine();
		File ff=new File(str);
		if(!ff.exists()) {
			throw new FileNotFoundException();
		}
		sc=new Scanner(ff);
		System.out.println("Content of sample.txt: ");
		while(sc.hasNext()) {
			System.out.print(sc.nextLine());
		}
		sc.close();
		
	}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
	
}

