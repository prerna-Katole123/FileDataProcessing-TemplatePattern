package com.example.demo.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.FileProcess;
import com.example.demo.Service.PdfFile;

@RestController
public class FileController {
	
	@Autowired
	ApplicationContext applicationContext;
	
	FileProcess fileProcess;
	
	@GetMapping("file")
	public void getFile()
	{
		fileProcess=applicationContext.getBean(PdfFile.class);
		fileProcess.getFile();
	}

}
