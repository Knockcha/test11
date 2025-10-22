package a01.map_properties;

import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.Properties;

public class PropertiesEx {

	public static void main(String[] args) {
		Properties p = new Properties();
		String path = PropertiesEx.class.getResource("database.properties").getPath();
		System.out.println(path);
		try {
			path = URLDecoder.decode(path, "utf-8");
		} catch (UnsupportedEncodingException e) {

		}
		
		try {
			p.load(new FileReader(path));
		} catch (IOException e) {

		}
		
		String driver = p.getProperty("driver");
		System.out.println(driver);
		
		String url = p.getProperty("url");
		System.out.println(url);
		
		String username = p.getProperty("username");
		System.out.println(username);
		
		String password = p.getProperty("password");
		System.out.println(password);
	}

}
