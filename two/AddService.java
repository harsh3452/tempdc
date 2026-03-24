import java.rmi.Remote;
import java.rmi.RemoteException;

public interface AddService extends Remote
{
    int sum(int a, int b) throws RemoteException;
}