package ServerRMI;
import java.rmi.*;
import java.rmi.server.*;
public class InterfaceImpl extends UnicastRemoteObject implements Interface {
    public InterfaceImpl() throws RemoteException{}
    public String echo() throws RemoteException{
        return "Bonjour du server";
    }

}
