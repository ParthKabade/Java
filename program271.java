import java.util.*;

class StringX
{
    public int CountCapital(String str)
    {
        int iCnt=0,iCount=0;

        for(iCnt=0;iCnt<str.length();iCnt++)
        {
            if(str.charAt(iCnt)>='A' && str.charAt(iCnt)<='Z')              //Short circit evolution
            {
                iCount++;
            }
        }
        return iCount;
    }

    public int CountSmall(String str)
    {
        int iCntS=0,iCountS=0;

        for(iCntS=0;iCntS<str.length();iCntS++)
        {
            if(str.charAt(iCntS)>='a' && str.charAt(iCntS)<='z')              //Short circit evolution
            {
                iCountS++;
            }
        }
        return iCountS;
    }

    
}

class program271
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