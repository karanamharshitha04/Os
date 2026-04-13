import java.util.Scanner;
public class MVT{
public static void main(String[] args){
int totalMemory,noOfProcess;
int processSize;
Scanner sc=new Scanner(System.in);
System.out.println("Enter total Memory Available:");
totalMemory=sc.nextInt();
System.out.println("Enter no of processes:");
noOfProcess=sc.nextInt();
for(int i=1;i<=noOfProcess;i++){
System.out.println("Enter memory requird for process"+i+":");
processSize=sc.nextInt();
if(processSize<=totalMemory){
System.out.println("process"+i+"is allocated memory");
totalMemory=totalMemory-processSize;
System.out.println("Remaining Memory:"+totalMemory);
}else
{
System.out.println("process"+i+"cannot be allocated memory");
}
}
sc.close();
}
}
