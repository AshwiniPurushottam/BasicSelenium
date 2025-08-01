package partC;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class CommonData_DDT {

	public static void main(String[] args) throws Throwable {
		// step:1 creating object of fileinputstream
		FileInputStream fis = new FileInputStream("./src/test/resources/file1.properties");
		// create object of file type
		Properties pObj = new Properties();
		// load the file
		pObj.load(fis);

		// read the data using getProperty
		String BROWSER = pObj.getProperty("browser");
		String URL = pObj.getProperty("url");
		String USERNAME = pObj.getProperty("username");
		String PASSWORD = pObj.getProperty("password");
		System.out.println(
				"Browser is " + BROWSER + " url is " + URL + " Username is " + USERNAME + " password is " + PASSWORD);
	}

}
