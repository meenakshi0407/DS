import java.rmi.*;
import java.rmi.server.*;

public class Server{

    public static void main(String[] args){

        try{
            MyRemote response = new MyRemoteImpl();
            Naming.rebind("rmi://localhost/Myservice", response);
            System.out.println("Server is ready......");
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}