import java.util.*;

class program265
{
    public static void main(String A[])
    {
        Scanner sobj=new Scanner(System.in);
        String Arr=null;

        System.out.println("Enter String :");
        Arr=sobj.nextLine();

        
        System.out.println("Length of string is :"+Arr.length());//for string .length is function

        char str[]=Arr.toCharArray();       //method that converts a string into a character array (char[]).
        int i=0;

        for(i=0;i<str.length;i++)//for ANY type of Array .length is Method
        {
            System.out.println(str[i]);
        }

    }
}