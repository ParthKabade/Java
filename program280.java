package Marvellous;

public class StringX
{
    public int CountCapital(String str)
    {
        int iCnt=0,iCount=0;
        char Arr[]=str.toCharArray();

        for(iCnt=0;iCnt<Arr.length;iCnt++)
        {
            if(Arr[iCnt]>='A' && Arr[iCnt]<='Z')              
                iCount++;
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