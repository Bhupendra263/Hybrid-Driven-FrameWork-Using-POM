package utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigDataProvider {
	Properties pro;
	public ConfigDataProvider() {
		try {
			File src=new File("./Configuration/config.properties");//in java File is a class
			FileInputStream fis=new FileInputStream(src);
			pro=new Properties();
			pro.load(fis);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			System.out.println("Unable to load properties file" + e.getMessage());
		}
	}
	public String getBrowser() {
		String path=pro.getProperty("Browser");
		return path;
	}
	public String getAppUrl() {
		String path=pro.getProperty("AppUrl");
		return path;
	}
}
