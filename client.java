import java.rmi.*;
import java.rmi.server.*;


public class client {
    
    public static void main(String[] args){
    try{
        MyRemote obj = (MyRemote) Naming.lookup("rmi://localhost/Myservice");
        String response = obj.sayHello("Alice");
        System.out.println("Response from server:" + response);
    }
    catch(Exception e){
        System.out.println(e);
    }
}
}
