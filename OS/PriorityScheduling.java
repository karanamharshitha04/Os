import java.util.Scanner; 
class Process{
int id,burstTime,priority;
}
public class PriorityScheduling1{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter number of processes:");
int n=sc.nextInt();
Process[]p=new Process[n];
for(int i=0;i<n;i++){
p[i]=new Process();
p[i].id=i+1;
System.out.println("Enter BurstTime for process"+(i+1)+"i");
p[i].burstTime=sc.nextInt();
System.out.println("Enter priority for process"+(i+1)+"i");
p[i].priority=sc.nextInt();
}
for(int i=0;i<n-1;i++){
for(int j=i+1;j<n;j++){
of(p[i].priority>p[j].priority){
process temp=p[i];
p[i]=p[j];
p[j]=temp;
}
}
}
int[] waitingTime=newInt[n];
int[] turnaroundTime=newInt[n];
waitingTime[0]=0;
for(int i=1;i<n;i++){
waitingTime[i]=p[i-1].burstTime+waitingTime[i-1];
}
for(int i=0;i<n;i++){
turnaroundTime[i]=waitingTime[i]+p[i].burstTime;
}
System.out.println("\nProcess\tPriority\tBurstTme\tWaitingTime\tTurnaroundTime");
for(int i=0;i<n;i++){
System.out.println(p[i].id+"\t\t"+p[i].priority+"\t\t"+p[i].burstTime+"\t\t"+waitingTime[i]+"\t\t"+turnaroundTime[i]);
}
sc.close();
}
}






