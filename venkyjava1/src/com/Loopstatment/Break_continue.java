package com.Loopstatment;

public class Break_continue {

	public static void main(String[] args) {
		for(int i=0;i<10;i++) {
			System.out.println("hello"+i);
			if(i==5) {
				break;
			}
		}
			for(int j=0;j<10;j++) {
				if(j==5) {
				continue;
				}System.out.println("Good"+j);
			}
		}

	}


