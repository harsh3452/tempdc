import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.RemoteException;

public class Server
{
    public static void main(String args[])
    {
        try
        {
            Naming.rebind("Add", new Add());
            System.out.println("Server is connected and waiting for client...");
        }
        catch(RemoteException | MalformedURLException e)
        {
            System.out.println("Server error: " + e);
        }
    }
}
