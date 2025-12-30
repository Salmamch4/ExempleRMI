package ServerRMI;
import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class InterfaceAppiServer {
    public static void main(String[] args) throws RemoteException {
       try {
           //lancer l'annuaire
           LocateRegistry.createRegistry(1099);

           //create OD
           InterfaceImpl od = new InterfaceImpl();

           //enregistrement de l'OD dans RMI
           Naming.rebind("rmi://localhost/od",od);
       }
       catch (Exception e){
           e.printStackTrace();
       }
    }
}
