import java.util.*;

class Bullyalgorithm{
    
    static int n;
    static int[] processes;
    static boolean[] active; 
    static int coordinator;
    
    static void election(int initiator){
        
        boolean higherexists=false;
        
        for(int i=initiator+1;i<n;i++){
            if(active[i]){
                higherexists=true;
                System.out.println("The initiator process sends Election request to : " + 
                (processes[i]));
            }
        }
        if(!higherexists){
            coordinator = processes[initiator];
            System.out.println("The Coordinator becomes: " + processes[initiator]);
            
        }
        else{
            for(int i=initiator+1;i<n;i++){
                if(active[i]){
                    election(i);
            }
        }
        
    }
    
}

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter number of processes: ");
		n=sc.nextInt();
		
		processes = new int[n];
		active = new boolean[n];
		
		System.out.println("Enter process ID's: ");
		for(int i=0;i<n;i++){
		    processes[i] = sc.nextInt();
		    active[i]=true;
		}
		System.out.println("Current coordinator is : " + processes[n-1]);
		
		System.out.println("Coordinator fails : " + processes[n-1]);
		active[n - 1] = false;
		
		System.out.println("Enter Next Coordinator initiator : ");
		
		int initiator = sc.nextInt();
		
		election(initiator);
		
		System.out.println("Final Coordinator is : " + coordinator);
		
	}
}
