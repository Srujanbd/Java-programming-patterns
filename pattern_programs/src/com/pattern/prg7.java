package com.pattern;

public class prg7 {
	public static void main(String[] args) {
		
		char val='A'; 
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
//         		System.out.print(val +" ");
                System.out.print((char) (i+64)+" ");
//				val++;
			}
			val++;
			
			System.out.println();
		}
	}

}
