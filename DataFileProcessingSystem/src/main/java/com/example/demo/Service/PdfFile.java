package com.example.demo.Service;

import org.springframework.stereotype.Service;

@Service
public class PdfFile extends FileProcessTemplate{

	@Override
	public void readData() {
		System.out.println("reading data from pdf");
		
	}

}
