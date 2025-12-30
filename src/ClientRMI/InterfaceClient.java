package ClientRMI;

import ServerRMI.Interface;
import java.rmi.*;

public class InterfaceClient {
    public static void main(String[] args) {
        try {
            Interface od = (Interface) Naming.lookup("rmi://localhost/od");
            System.out.println(od.echo());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
