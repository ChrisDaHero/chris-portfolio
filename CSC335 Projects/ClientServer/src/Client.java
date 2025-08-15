import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.Scanner;

public class Client {
	public static void main(String[] args) throws Exception {
		Socket server = new Socket("localhost", 4000);
		ObjectOutputStream mainOutput = new ObjectOutputStream(server.getOutputStream());
		ObjectInputStream mainInput = new ObjectInputStream(server.getInputStream());
		
		Scanner coolScanner = new Scanner(System.in);
		while(true) {
			System.out.print("Enter a number or -1 to quit ");
			double num = coolScanner.nextDouble();
			if(num < 0)
			{
				mainOutput.writeObject(num);
				break;	
			}
			mainOutput.writeObject(num);
		}
		
		
		server.close(); // closes it 
	
	}
}
