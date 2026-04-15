package com.Exception;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

///Java.io(is package)--->in that 1.File,2.FileReader,3.BufferedReader----this Are clasess from java.io package

public class Task3 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main started");
		File f = new File("C:\\Users\\marri\\OneDrive\\New folder\\venky.txt");
		f.createNewFile();
		System.out.println("file created");
		FileReader fr = new FileReader(f);
		BufferedReader b = new BufferedReader(fr);
		String l = "";
		while ((l = b.readLine()) != null) {
			Thread.sleep(1000);
			System.out.print(l);
		}

	}
	

}
