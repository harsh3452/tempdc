import java.rmi.*;
import java.rmi.server.*;
public class Add extends UnicastRemoteObject implements AddService
{
    public Add() throws RemoteException
    {
        super();
    }
    @Override
    public int sum(int n1, int n2) throws RemoteException
    {
        return n1 + n2;
    }
}
