package day41;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws Exception {

		FileInputStream file = new FileInputStream(System.getProperty("user.dir") + "\\testdata\\config.properties");
		Properties propertiesObj = new Properties();
		propertiesObj.load(file);

		String url = propertiesObj.getProperty("appurl");
		String name = propertiesObj.getProperty("username");
		String passw= propertiesObj.getProperty("password");
		String custId = propertiesObj.getProperty("customerId");
		String ordId = propertiesObj.getProperty("orderid");
		
		System.out.println(url +"|" +name+"|" + passw+"|"+custId+"|"+ordId);
		//https://demo.nopcommerce.com/|admin|admin@123|cutmer@123|order@123
		
		//getting all keys from properties file
		Set<String> keys =propertiesObj.stringPropertyNames();
//		for(String key: keys) {
//			System.out.println(key);
//		}
		
		System.out.println(keys);//[password, orderid, customerId, appurl, username]
		//Reading all the values from properties file
		Collection<Object> value= propertiesObj.values();
		System.out.println(value);
		//[admin@123, order@123, cutmer@123, https://demo.nopcommerce.com/, admin]
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}
}