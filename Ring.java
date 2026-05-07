import java.util.*;

class Ring{
    
    
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        
        int[] process = new int[n];
        boolean[] active = new boolean[n];
        
        for(int i=0;i<n;i++){
            process[i]=sc.nextInt();
            active[i]=true;
        }
        System.out.println("Enter initiator: ");
        int initiator = sc.nextInt();
        
        System.out.print("Enter failed coordinator: ");
        int failed = sc.nextInt();

        for(int i=0;i<n;i++){
            if(process[i]==failed){
                active[i]=false;
            }
        }
        
        int index=-1;
        for(int i=0;i<n;i++){
            if(process[i]==initiator){
                index=i;
                break;
            }
        }
        int[] election = new int[n];
        int cnt=0;
        int i = index;
        
        do{ 
            if(active[i]){
                election[cnt++]=process[i];
            }
            i=(i+1)%n;
           
        }while(i!=index);
        
        int cordinator=election[0];
        for(int j=0;j<n;j++){
            if(election[j]>cordinator){
                cordinator=election[j];
            }
        }
        System.out.println("The new cordinator is :" + cordinator);
        
    }
}