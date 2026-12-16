import java.util.*;

class StringX
{
   public String Update(String str)
   {
    int iCnt=0;
    char Arr[]=str.toCharArray();

    for(iCnt=0;iCnt<Arr.length;iCnt++)
    {
        if(Arr[iCnt]=='A' || Arr[iCnt]=='a')
        {
            Arr[iCnt]='_';
        }
    }
    String ret=new String(Arr);

    return ret;
   }
}

class program278
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String data=null;
        StringX strobj=new StringX();
        String sRet=null;

        System.out.println("Enter string : ");
        data = sobj.nextLine();

        sRet=strobj.Update(data);

        System.out.println(sRet);


        
    }
}