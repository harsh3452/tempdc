import java.io.*;
public class BullyAlgo
{
int cood,ch,crash;
int prc[];
public void election(int n) throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("\nThe Coordinator has Crashes! ");
int flag=1;
while(flag==1)
{
crash=0;
for(int i=0;i<n;i++)
if(prc[i]==0)
crash++;
if(crash==n)
{
System.out.println("\n *** All Processes Are Crashed ***");
break;
}
else
{
System.out.print("\nEnter the Initiator : ");
int init=Integer.parseInt(br.readLine());
if((init<1) || (init>n) || (prc[init-1]==0))
{
System.out.println("\n Invalid Initiator........");
continue;
}
for(int i=init-1;i<n;i++)
{
if(prc[i]==0)
{
System.out.println("Process "+(i+1)+" is Dead.");
}
else
{
System.out.println("Process "+(i+1)+" is In.");
}
}
for(int i=n-1;i>=0;i--)
{
if(prc[i]==1)
{
cood=(i+1);
System.out.println("\n *** New Coordinator is "+cood+" ***");
flag=0;
break;
}
}
}
}
}
public void Bully() throws IOException
{
BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
System.out.println("\nEnter the number of Processes: ");
int n=Integer.parseInt(br.readLine());
prc = new int[n];
crash=0;
for(int i=0;i<n;i++)
prc[i]=1;
cood=n;
do
{
System.out.println("\n\t1. Crash a Process \n\t2. Recover a Process \n\t3. Display new Coordinator \n\t4. Exit ");
ch=Integer.parseInt(br.readLine());
switch(ch)
{
case 1: System.out.print("\nEnter a Process to crash: ");
int cp=Integer.parseInt(br.readLine());
if((cp>n) || (cp<1))
{
System.out.println("\nInvalid Process! Enter a valid Process...");
}
else if((prc[cp-1]==1) && (cood!=cp))
{
prc[cp-1]=0;
System.out.println("\nProcess "+cp+" has been Crashed");
}
else if((prc[cp-1]==1) && (cood==cp))
{
prc[cp-1]=0;
election(n);
}
else
{
System.out.println("\nInvalid Process! Enter a valid Process...");
}
break;
case 2: System.out.println("\nCrashed Processes are: \n");
for(int i=0;i<n;i++)
{
if(prc[i]==0)
System.out.println(i+1);
crash++;
}
System.out.print("\nEnter the Process you want to recover: ");
int rp = Integer.parseInt(br.readLine());
if((rp<1) || (rp>n))
{
System.out.println("\nInvalid Process! Enter a valid ID...");
}
else if((prc[rp-1]==0)&&(rp>cood))
{
prc[rp-1]=1;
System.out.println("\nProcess "+rp+" has recovered.");
cood=rp;
System.out.println("\nProcess "+rp+" Is the New Coordinator.");
}
else if(crash==n)
{
prc[rp-1]=1;
cood=rp;
System.out.println("\nProcess "+rp+" Is the New Coordinator.");
crash--;
}
else if((prc[rp-1]==0)&&(rp<cood))
{
prc[rp-1]=1;
System.out.println("\nProcess "+rp+" has recovered.");
}
else
{
System.out.println("\nProcess "+rp+" is not a Crashed Process.");
}
break;
case 3: System.out.println("\nCurrent Coordinator is: "+cood);
break;
case 4: System.exit(0);
break;
default: System.out.println("\nInvalid Entry...");
break;
}
}while(ch!=4);
}
public static void main(String args[]) throws IOException
{
BullyAlgo ob=new BullyAlgo();
ob.Bully();
}
}
