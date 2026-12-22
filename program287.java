import java.util.*;

class StringX
{
    public String toUpperX(String str)
   {
    int iCnt=0;
    char Arr[]=str.toCharArray();

    for(iCnt=0;iCnt<Arr.length;iCnt++)
    {
        if(Arr[iCnt]>='a' && Arr[iCnt]<='z')
        {
            Arr[iCnt]=(char)(Arr[iCnt]-32);
        }
    }
    return new String(Arr);
   }

   public String toLowerX(String str)
   {
    int iCnt=0;
    char Arr[]=str.toCharArray();

    for(iCnt=0;iCnt<Arr.length;iCnt++)
    {
        if(Arr[iCnt]>='A' && Arr[iCnt]<='Z')
        {
            Arr[iCnt]=(char)(Arr[iCnt]+32);
        }
    }
    return new String(Arr);
   }
}

class program287
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String data=null;
        StringX strobj=new StringX();
        String sRet=null;

        System.out.println("Enter string : ");
        data = sobj.nextLine();

        sRet=strobj.toLowerX(data);
        System.out.println(sRet);

        sRet=strobj.toUpperX(data);
        System.out.println(sRet);

    }
}