package com.pattern;

public class prg34 {
	public static void main(String[] args) {
		
		int n=7;
		int sp=0,st=n;
		for(int i=1;i<=n;i++)
		{
			for(int j=1;j<=sp;j++)
			{
				System.out.print("  ");
			}
			for(int k=1;k<=st;k++)
			{
				if(i%2==0)
				System.out.print((char) ('A'+k-1)+" ");
				else
					System.out.print((char) ('a'+k-1)+" ");
			}
			System.out.println();
			
			if(i<n/2+1)
			{
				sp++;
				st-=2;
			}
			else
			{
				sp--;
				st+=2;
			}
		}
	}

}
