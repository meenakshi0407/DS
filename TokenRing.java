import java.util.*;

public class TokenRing
{
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	    
	    System.out.println("Enter number of processes");
	    int n = sc.nextInt();
	    
	    System.out.println("The processes are : ");
	    for(int i=0;i<n;i++){
	        System.out.print(i);
	    }
		int token=0;
		int choice=0;
		
		do{
		    System.out.println("Enter the sender : ");
		    int sender = sc.nextInt();
		    
		    System.out.println("Enter the Reciever : ");
		    int reciever = sc.nextInt();
		    
		    System.out.println("Enter the data to be sent : ");
		    int data = sc.nextInt();
		    
		    System.out.println("The Token is passed from: ");
		    for(int i=0;i<sender;i++){
		        
		        System.out.println(i + "-> ");
		    }
		    System.out.println(sender);
		    
		    for(int i=sender;i!=reciever;i=(i+1)%n){
		        System.out.println("The" + data + "is forwarded to: "+(i+1));
		    }
		    
		}while(choice!=1);
	}
}
