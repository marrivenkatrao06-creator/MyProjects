package com.stringhandling;

public class Task2 {
//	Write a java program to find the count ,vowels and consonants in a string 
//	Input : Festival
//	Output: words count: 8
//	              Vowels: eia
//	              Consonants: FSTVL

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String name="festival";
		int count=-1 ;
		String vowel="";
		String cons="";
		
		for(int i=0;i<name.length();i++) {
			count++;
		}
		for(int j=0;j<name.length();j++) {
			 char ele=name.charAt(j);
			if (ele == 'a' || ele == 'e' || ele == 'i' || ele == 'o' || ele == 'u')  {
				vowel=ele+vowel;
				}
			else {
				cons=cons+ele;
				
			}
		}
		System.out.println("vowels:"+vowel);
		System.out.println("consonts:"+cons);
		System.out.println("count:"+count);
		

	}

}
