import java.util.*;

class StringX
{
   public String toUpperX(String str)
   {
    int iCnt=0;
    char Arr[]=str.toCharArray();

    for(iCnt=0;iCnt<Arr.length;iCnt++)
    {
        Arr[iCnt]=(char)(Arr[iCnt]-32);     //The issue is that you’re subtracting 32 from every character in the string:
    }

    return new String(Arr);
   }
}

class program285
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