import java.rmi.server.*;
import java.rmi.*;

public class MyRemoteImpl extends UnicastRemoteObject implements MyRemote{

    public MyRemoteImpl() throws RemoteException{
        super();
    }

    public String sayHello(String name) throws RemoteException{
        
        System.out.println("Server Says Hello to " + name + "|" + Thread.currentThread().getName());
        return "Hello, " + name + "!";
    }
}