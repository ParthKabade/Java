import java.util.*;

class StringX
{
   public String toUpperX(String str)
   {
    int iCnt=0;
    char Arr[]=str.toCharArray();

    for(iCnt=0;iCnt<Arr.length;iCnt++)
    {
        Arr[iCnt]=Arr[iCnt]-32;         //32 is int and Arr is char must take care of typecasting will eroor
    }

    return new String(Arr);
   }
}

class program281
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String data=null;
        StringX strobj=new StringX();
        String sRet=null;

        System.out.println("Enter string : ");
        data = sobj.nextLine();

        sRet=strobj.toUpperX(data);

        System.out.println(sRet);
    }
}