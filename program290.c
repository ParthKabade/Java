#include<stdio.h>

void ReverseDisplay(char *str)
{
    printf("%s\n",str);
}

int main()
{
    char Arr[50]={'\0'};

    printf("Enter string:\n");
    scanf("%[^'\n']s",Arr);
    /*
    %=Tells scanf() that a conversion specifier follows.

    [ ] (Scanset)=The square brackets create a scanset.
    It tells scanf():
    “Keep reading characters as long as they match the rule inside the brackets.”

    ^=Inside a scanset, ^ means NOT.

    '\n' is the newline character, produced when you press Enter.

    Read every character except newline (\n).
    */

    ReverseDisplay(Arr);

    return 0;
}