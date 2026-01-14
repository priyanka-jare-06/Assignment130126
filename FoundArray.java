package Assignment5;

import java.util.Scanner;


public class FoundArray {

	public static void main(String[] args) {
		//read the input from user
		Scanner read=new Scanner(System.in);
		System.out.print("Enter the length of array:- ");
		int num=read.nextInt();
		
		System.out.print("Enter the number you want to find:-");
		int find=read.nextInt();
		
		System.out.println("Enter the number in Array:-");
		int[] array=new int[num];
		
		//add the elements in array
		for(int i=0;i<num;i++) {
			array[i]=read.nextInt();
		}
        
		//check the condition
		for(int i=0;i<num;i++) {
			if(array[i]==find){
				System.out.println("Element Found");
			}
		  System.out.println("Element not Found");
		}
		read.close();
	}

}
