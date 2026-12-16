import java.util.*;
import Marvellous.StringX;


class program277
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String data=null;
        StringX strobj=new StringX(); //ERROR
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