import java.util.Scanner;
public class MFT{
public static void main(String[] args){
int totalMemory,blockSize,noOfBlocks,noOfProcess;
int processSize;
Scanner sc=new Scanner(System.in);
System.out.println("Enter total Memory:");
totalMemory=sc.nextInt();
System.out.println("Enter Block size:");
blockSize=sc.nextInt();
noOfBlocks=totalMemory/blockSize;
System.out.println("Total no of Blocks:"+noOfBlocks);
System.out.println("Enter no of processes:");
noOfProcess=sc.nextInt();
for(int i=1;i<=noOfProcess;i++){
System.out.println("Enter memory requird for process"+i+":");
processSize=sc.nextInt();
if(processSize<=blockSize && noOfBlocks>0){
System.out.println("process"+i+"is allocated memory");
noOfBlocks--;
}else
{
System.out.println("process"+i+"cannot be allocated memory");
}
}
sc.close();
}
}

