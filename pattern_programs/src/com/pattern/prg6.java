package com.pattern;

public class prg6 {
	public static void main(String[] args) {
		
		int val=1;
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.printf("%4d",val++);//%4d is used to give space between number in output like the 3d represent 3 digit space
				
			}
			
			System.out.println();
		}
	}

}
