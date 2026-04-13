import java.util.*;
class FCFSUSER{
public static void main(String[] args){
Scanner sc=new Scanner(System.in);
System.out.println("Enter no.of processes:");
int n=sc.nextInt();
int bt[]=new int[n];
int wt[]=new int[n];
int tat[]=new int[n];
System.out.println("Enter Burst times for each process:");
for(int i=0;i<n;i++){
System.out.println("p"+(i+1)+":");
bt[i]=sc.nextInt();
}
wt[0]=0;
for(int i=1;i<n;i++){
wt[i]=wt[i-1]+bt[i-1];
}
double totalwt=0,totalTAT=0;
System.out.println("process\tBT\tWT\tTAT");
for(int i=0;i<n;i++){
tat[i]=wt[i]+bt[i];
totalwt+=wt[i];
totalTAT+=tat[i];
System.out.println("p"+(i+1)+"\t"+bt[i]+"\t"+wt[i]+"\t"+tat[i]);
}
System.out.println("Average waiting time:"+(totalwt/n));
System.out.println("Average turnaround time:"+(totalTAT/n));
}
} 
