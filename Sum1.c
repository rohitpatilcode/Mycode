#include<stdio.h>

int display(int iValue)
{
	int cnt = 0, sum;
	
	sum = (iValue *(iValue+1))/2;
	//printf("%d",sum);
	return sum; //return summession
}
int main()
{
	int iValue=0;
	printf("Enter how many numbers you want to print addition\n ");
	scanf("%d",&iValue);

	int iret = display(iValue);
	printf("Addition of first %d number is %d", iValue,iret);
	return 0;
}