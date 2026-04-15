package com.arrays;

//Bubble Sort:Comparing Adjecentelements and swap the elements based on the values
public class BubbleSort {

	public static void main(String[] args) {
		int[] arr = { 20, 40, 30, 60, 50, 5, 10 };
		int temp = 0;
		System.out.println(arr.length);
		for (int i = 0; i <= arr.length - 1; i++) { // --->Iteration for loop(7-1=6)--->0,1,2,3,4,5,6
			for (int j = 0; j < arr.length - 1 - i; j++) { // check values
				if (arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}

			}
		}
		for (int a : arr) {
			System.out.print(a + " ");
		}

	}

}
//20 40  -> ok
//40 30  -> swap
//20 30 40 60 50 5 10
//
//60 50  -> swap
//20 30 40 50 60 5 10
//
//60 5 -> swap
//20 30 40 50 5 60 10
//
//60 10 -> swap
//20 30 40 50 5 10 60
