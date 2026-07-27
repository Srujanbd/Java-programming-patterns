package com.pattern;

public class prg38 {
	public static void main(String[] args) {
		
		int n=7;
		int r=4;
		for(int i=1;i<=r;i++)
		{
			int st=i;
			int sp=n-2*st;
			
			for(int j=1;j<=st;j++)
			{
				System.out.print("* ");
			}
			
			for(int j=1;j<=sp;j++)
			{
				System.out.print("  ");
			}
			for(int j=1;j<=st;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}

}
