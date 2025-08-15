import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;

public class Server {
	public static void main(String[] args) throws Exception {
		ServerSocket mainServer = new ServerSocket(4000); // the client port must match 4000
		Socket mainConnection = mainServer.accept();
		ObjectOutputStream mainOutput = new ObjectOutputStream(mainConnection.getOutputStream());
		ObjectInputStream mainInput = new ObjectInputStream(mainConnection.getInputStream());

		double sum = 0.0;
		
		
		while(true)
		{
			double num = (double) mainInput.readObject();
			
			if(num < 0.0)
			{
				System.out.println("Sum: " + sum);
				break;
			}
			sum = sum + num;
			
		}
		
		mainConnection.close();
	}

}
