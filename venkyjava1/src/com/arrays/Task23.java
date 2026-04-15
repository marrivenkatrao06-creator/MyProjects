package com.arrays;

public class Task23 {
	static void easy() {
		int sum=0;
		int arr[]= { 12, 132, 1, 34, 57 };
		for(int i=0;i<arr.length;i++) {
			int n=arr[i];
		while(n!=0) {
			int r=n%10;
			sum=sum+r;
			n=n/10;
			
		}
		String last=" "+arr[i]+sum;
		arr[i]=Integer.parseInt(last);
		}
		for(int j=0;j<arr.length;j++) {
			System.out.println(arr[j]+" ");
		}
		
		
	}

	public static void main(String[] args) {
		easy();//this is high priority
		int r;
	int A[] = { 12, 132, 1, 34, 57 }; //------->{123 1326 11 347 5712 }
	
	for (int i = 0; i < A.length; i++) {
			int sum = 0;
			int f = A[i];
			while (f > 0) {
				r = f % 10;
				f = f / 10;
				sum = sum + r;
			}
			if(sum<10) {
			A[i]=A[i]*10+sum;
			}
			if(sum>=10&&sum<100) {
				A[i]=A[i]*100+sum;
			}
		}
		for(int i=0;i<A.length;i++) {
		System.out.print(A[i]+" ");    
		}
	}

}
