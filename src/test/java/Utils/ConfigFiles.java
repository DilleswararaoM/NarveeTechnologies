package Utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigFiles {
	public Properties prop;

	public ConfigFiles() throws IOException {
		
		 prop=new Properties();
		FileInputStream fis=new FileInputStream("./src/test/resources/config.properties");
		prop.load(fis);
		
	}
	public String getConfig(String key) {
		String value=prop.getProperty(key);
			return value;
	}
}
