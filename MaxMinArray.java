package Assignment5;

import java.util.Scanner;

public class MaxMinArray {

	public static void main(String[] args) {
		
		Scanner read=new Scanner(System.in);
		
		System.out.print("Enter the length of array:-");
		int num=read.nextInt();
		
		System.out.println("Enter the number in Array:-");
		int[] array=new int[num];
		
		int max=array[0];
		int min=array[0];
		
		//acessing the values in array
		for(int i=0;i<num;i++) {
			array[i]=read.nextInt();
		}
		
		//finding the max and min number
		for(int j=0;j<array.length;j++) {
			if(array[j]>max) {
				max=array[j];
			}
			if(array[j]<min) {
				min=array[j];
			}
		}
		System.out.println("Maximum number of array is:- "+max);
		System.out.println("Minimum number of array is:- "+min);
		int diff=max-min;
		System.out.println("Difference between Max & Min is:- "+diff);
		read.close();
	}

}
