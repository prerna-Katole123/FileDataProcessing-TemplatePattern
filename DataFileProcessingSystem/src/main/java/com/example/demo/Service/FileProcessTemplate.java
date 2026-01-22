package com.example.demo.Service;

public abstract class FileProcessTemplate implements FileProcess {

	@Override
	public void openFile() {
		System.out.println("file opened");
		
	}

	@Override
	public void processData() {
		System.out.println("processing data");
	}

	@Override
	public void closeFile() {
		System.out.println("closed file");
		
	}

	@Override
	public void getFile() {
	openFile();
	readData();
	processData();
	closeFile();
		
	}

}
