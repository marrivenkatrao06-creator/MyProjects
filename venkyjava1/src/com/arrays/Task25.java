package com.arrays;

public class Task25 {

	public static void main(String[] args) {
		int num = 21312313;
	    do {
	    	int digit=num%10;
	    	num=num/10;
	    	
	    	for(int i=2;i<digit;i++) {
	    		if(digit % i==0) {
	    			break;
	    		}
	    		System.out.println();
	    		int digit11=num%100;
    	        num=num/100;
	    		for(int j=2;j<digit11;j++ ) {
	    			if(digit11%i==0) {
	    				break;
	    			}
	    			
	    		}
	    		System.out.print(digit11+" ");
	    		
	    		System.out.println(digit+" ");
	    	}
	    }while(num!=0);
	    
	}

	
}
