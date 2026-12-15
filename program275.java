import java.util.*;

class StringX
{
    public int CountCapital(String str)
    {
        int iCnt=0,iCount=0;
        char Arr[]=str.toCharArray();

        for(iCnt=0;iCnt<Arr.length;iCnt++)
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

    public int CountDigits(String str)
    {
        int iCntD=0,iCountD=0;

        char Arr[]=str.toCharArray();

        for(iCntD=0;iCntD<Arr.length;iCntD++)
        {
            if(Arr[iCntD]>='0' && Arr[iCntD]<='9')             
            {
                iCountD++;
            }
        }
        return iCountD;
    }

    public int CountSpace(String str)
    {
        int iCntD=0,iCountD=0;

        char Arr[]=str.toCharArray();

        for(iCntD=0;iCntD<Arr.length;iCntD++)
        {
            if(Arr[iCntD]==' ')             
            {
                iCountD++;
            }
        }
        return iCountD;
    }

    public int CountSpecial(String str)
    {
        int iCntD=0,iCountD=0;

        char Arr[]=str.toCharArray();

        for(iCntD=0;iCntD<Arr.length;iCntD++)
        {
            if((Arr[iCntD]>='!' && Arr[iCntD]<='/')||
                (Arr[iCntD]>=':' && Arr[iCntD]<='@') ||
                (Arr[iCntD]>='[' && Arr[iCntD]<='`') ||
                (Arr[iCntD]>='{' && Arr[iCntD]<='~'))             
            {
                iCountD++;
            }
        }
        return iCountD;
    }
}

class program275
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

        iRet1=strobj.CountDigits(data);
        System.out.println("Number of Digits is :"+iRet1);

        iRet1=strobj.CountSpace(data);
        System.out.println("Number of Spaces is :"+iRet1);

        iRet1=strobj.CountSpecial(data);
        System.out.println("Number of Special character is :"+iRet1);
    }
}