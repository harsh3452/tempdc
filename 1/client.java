import java.io.*;
import java.net.*;

public class client
{
	public static void main(String args[])
	{
		System.out.println("\n #### INTERPROCESS COMMUNICATION ####\n");
		try (Socket s = new Socket("localhost",1200);
			 DataOutputStream dos = new DataOutputStream(s.getOutputStream());
			 DataInputStream dis = new DataInputStream(s.getInputStream());
			 InputStreamReader isr = new InputStreamReader(System.in);
			 BufferedReader br = new BufferedReader(isr))
		{
			System.out.println("\n #### Client Process Started ####\n");
			System.out.print("\n Please Enter the First value to pass them to Server Process : ");
			int a=Integer.parseInt(br.readLine());
			dos.writeInt(+a);
			System.out.print("\n Please Enter the Second value to pass them to Server Process : ");
			int b=Integer.parseInt(br.readLine());
			dos.writeInt(+b);
			System.out.println("\n First Value ====> "+a);
			System.out.println("\n Second Value ====> "+b);
			int result=dis.readInt();
			System.out.println("\n Client Process has Receive result from Server \n");
			System.out.println("\n The Addition of "+a+" and "+b+" is "+result);
		}
		catch(IOException | NumberFormatException e)
		{
			System.err.println("Client error: "+e.getMessage());
		}
	}
}
