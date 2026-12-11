import java.util.*;

class StringX
{
    public int CountCapital(String str)
    {
        int iCnt=0,iCount=0;

        for(iCnt=0;iCnt<str.length();iCnt++)
        {
            if(str.charAt(iCnt)>='A' && str.charAt(iCnt)<='Z')              //Short circit Evaluation
            {
                iCount++;                                                               //* & → Evaluates both operands
            }
        }
        return iCount;
    }
}

class program270
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String data=null;
        StringX strobj=new StringX();
        int iRet=0;

        System.out.println("Enter string : ");
        data=sobj.nextLine();

        iRet=strobj.CountCapital(data);
        System.out.println("Number of Capital character is :"+iRet);

    }
}