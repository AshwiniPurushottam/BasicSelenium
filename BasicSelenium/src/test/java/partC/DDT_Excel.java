package partC;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class DDT_Excel {

	public static void main(String[] args) throws Throwable {
		//step :1 creating object of FileInputStream
		FileInputStream fis = new FileInputStream("./src/test/resources/fbdata.xlsx");
		//creating object of workbookfactory toopen the file in readable format
		Workbook wb = WorkbookFactory.create(fis);
		// step 3 sheet the control of sheet
		Sheet  sh =  wb.getSheet("Sheet1");
		//step 4 get the contro1 of Row
		Row row = sh.getRow(1);
		//step5 get the cell control
		Cell cell = row.getCell(1);
		//step 6 get the value from the cell
		String browser = cell.getStringCellValue();
		System.out.println("browser is "+browser);
		//step 7 close the workbook
		wb.close();
		sh.getRow(1).getCell(2).getStringCellValue();
		
		
		
	}

}
