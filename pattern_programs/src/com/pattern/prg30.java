package com.pattern;

public class prg30 {
	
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
				if(i%2==0)
				System.out.print( (char)('a' + k-1)+"  ");
				else
					System.out.print( (char)('A' + k-1)+"  ");
					
			}
			
			if(i<=n/2)
			{
				sp--;
				st=st+2;
				
			}
			else
			{
				sp++;
				st=st-2;
				
				
			}
			System.out.println();
		}
	}

}
