import java.rmi.*;


public interface MyRemote extends Remote{
    String sayHello(String name) throws RemoteException;
}