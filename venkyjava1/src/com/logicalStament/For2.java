package com.logicalStament;
// Alphabets serial and reverse
//0 - 100 serial and reverse
//0-50 even numbers and odd numbers
public class For2 {
	static void alphabets() {
		for(char c='A';c<'z';c++) {
			System.out.print(c);
			//ABCDEFGHIJKLMNOPQRSTUVWXYZ[\]^_`abcdefghijklmnopqrstuvwxy
		}
	}
	
	
	
	static void number() {
		for(int i=1;i<100;i++) {
			System.out.print(i);
			//123456789101112131415161718192021222324252627282930313233343536373839404142434445464748495051525354555657585960616263646566676869707172737475767778798081828384858687888990919293949596979899
		}
	}
	
		static void alphabets1() {
			for(char c='A';c<'z';c--) {
				System.out.print(c);
				//A@?>=<;:9876543210/.-,+*)('&%$#"! 
				//
				//
			}
		}
		
		static void number1() {
			for(int i=100;i>0;i--) {
				System.out.print(i);
				//100999897969594939291908988878685848382818079787776757473727170696867666564636261605958575655545352515049484746454443424140393837363534333231302928272625242322212019181716151413121110987654321
			}
		}
		static void number2() {
			for(byte i=1;i<130;i++) {
				System.out.println(i+" ");//1 2 3 4 5 6 7 8 9 10 11 12 13 14 15 16 17 18 19 20 21 22 23 24 25 26 27 28 29 30 31 32 33 34 35 36 37 38 39 40 41 42 43 44 45 46 47 48 49 50 51 52 53 54 55 56 57 58 59 60 61 62 63 64 65 66 67 68 69 70 71 72 73 74 75 76 77 78 79 80 81 82 83 84 85 86 87 88 89 90 91 92 93 94 95 96 97 98 99 100 101 102 103 104 105 106 107 108 109 110 111 112 113 114 115 116 117 118 119 120 121 122 123 124 125 126 127 -128 -127 -126 -125    over flow
			}
}
		static void even () {
			int ce=0;
			int co=0;
			for(int i=0;i<50;i++) {
				
				if(i!=0 && i%2==0) {
					System.out.println(i+" Even");
					ce++;
				}
				else {
					System.out.println(i+" Odd");
					co++;
				}
				
			}
			System.out.println("Even Count:"+ce);
			System.out.println("Odd Count:"+co);
		}
		

	public static void main(String[] args) {
//		alphabets();//alphbets upto A(capital to small)Z
//		System.out.println();
//		number();//number will come 1 to 100
//		System.out.println();
//		alphabets1();//reverse will come alphbetes
//		System.out.println();
//		number1();
//		System.out.println();
//		number2();//stack over flow
//		System.out.println();
		even();
		}
		
		}

	


