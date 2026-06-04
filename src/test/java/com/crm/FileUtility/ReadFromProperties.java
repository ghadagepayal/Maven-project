package com.crm.FileUtility;

import java.io.File;
import java.io.FileInputStream;

import java.io.IOException;
import java.util.Properties;

class ReadFromProperties {
	public static String singleData(String key) throws IOException {
		Properties prop=new Properties();
		Filepath path=new FilePath();
		FileInputStream fis=new FileInputStream(path.getConPath());
		prop.load(fis);
		String data=prop.getProperty(key);
		return data;
		
		
	}

}
