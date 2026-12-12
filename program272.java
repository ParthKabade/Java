import java.util.*;

class StringX
{
    public int CountCapital(String str)
    {
        int iCnt=0,iCount=0;
        char Arr[]=str.toCharArray();

        for(iCnt=0;iCnt<Arr.length;iCnt++)//once again this is .length method for array
        {
            if(Arr[iCnt]>='A' && Arr[iCnt]<='Z') 
            {
                iCount++;
            }             
        }
        return iCount;
    }
        


    public int CountSmall(String str)
    {
        int iCntS=0,iCountS=0;

        char Arr[]=str.toCharArray();

        for(iCntS=0;iCntS<Arr.length;iCntS++)
        {
            if(Arr[iCntS]>='a' && Arr[iCntS]<='z')             
            {
                iCountS++;
            }
        }
        return iCountS;
    }
}

class program272
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String data=null;
        StringX strobj=new StringX();
        int iRet=0,iRet1=0;

        System.out.println("Enter string : ");
        data=sobj.nextLine();

        iRet=strobj.CountCapital(data);
        System.out.println("Number of Capital character is :"+iRet);

        iRet1=strobj.CountSmall(data);
        System.out.println("Number of Small character is :"+iRet1);
    }
}