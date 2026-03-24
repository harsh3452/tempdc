import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;

public class Client
{
    public static void main(String args[])
    {
        try
        {
            AddService ai =
              (AddService) Naming.lookup("//localhost/Add");

            System.out.println("The Sum of 2 numbers is: " + ai.sum(10, 2));
        }
        catch(RemoteException | NotBoundException | MalformedURLException e)
        {
            System.out.println("Client error: " + e);
        }
    }
}
