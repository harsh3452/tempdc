import java.io.*;
import java.net.*;

public class server
{
	public static void main(String args[])
	{
		System.out.println("\n #### INTERPROCESS COMMUNICATION ####\n");
		System.out.println("\n #### Server Process Started ####\n");
		System.out.println("\n # Server is Ready and waiting to receive data from Client process on port "+1200);
		try (ServerSocket ss = new ServerSocket(1200);
			 Socket clientSocket = ss.accept();
			 DataOutputStream dos = new DataOutputStream(clientSocket.getOutputStream());
			 DataInputStream dis = new DataInputStream(clientSocket.getInputStream()))
		{
			System.out.println("\n # Client is connected with IP address "+clientSocket.getInetAddress()+" and Port Number "+clientSocket.getPort());
			int a=dis.readInt();
			System.out.println("\n Server Received");
			System.out.println("\n Number 1 ====> "+a);
			int b=dis.readInt();
			System.out.println("\n Number 2 ====> "+b);
			int c=a+b;
			dos.writeInt(c);
			System.out.println("\n Server Process has executed requested process and sent result "+c+" to the Client \n");
			System.out.println("\n Server Process Exiting .............");
		}
		catch(IOException e)
		{
			System.err.println("I/O error: "+e.getMessage());
		}
	}
}
