
package com.pattern;

public class prg32 {
	
public static void main(String[] args) {
		
		int n=7;
		int sp=n/2,st=1;
		int val=1;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=sp;j++)
			{
				System.out.print("   ");
			}
			for(int k=1;k<=st;k++)
			{
				System.out.print(val+"  ");
			}
			
			if(i<=n/2)
			{
				sp--;
				st=st+2;
				val++;
				
			}
			else
			{
				sp++;
				st=st-2;
				val--;
				
				
				
			}
			System.out.println();
		}
	}

}
