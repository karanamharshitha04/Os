import java.util.Scanner; 
class RoundRobin1{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter number of processes:");
int n=sc.nextInt();
int[]bt=new int[n];
int[]rt=new int[n];
int[]wt=new int[n];
int[]TAT=new int[n];
System.out.println("Enter burst time for each process:");
for(int i=0;i<n;i++){
  bt[i]=sc.nextInt();
  rt[i]=bt[i];
}
System.out.println("Enter Time Quantum:");
int quantum=sc.nextInt();
int time=0;
boolean done;
do{
done=true;
for(int i=0;i<n;i++){
if(rt[i]>0){
if(rt[i]>quantum){
time+=quantum;
rt[i]-=quantum;
}else{
time+=rt[i];
wt[i]=time-bt[i];
rt[i]=0;
}
}
}
}while(!done);
for(int i=0;i<n;i++){
TAT[i]=bt[i]+wt[i];
}
System.out.println("Process\tBurstTime\tWaitingTime\tTurnaroundTime");
for(int i=0;i<n;i++){
System.out.println((i+1)+"\t\t"+bt[i]+"\t\t"+wt[i]+"\t\t"+TAT[i]);
}
sc.close();
}
}


