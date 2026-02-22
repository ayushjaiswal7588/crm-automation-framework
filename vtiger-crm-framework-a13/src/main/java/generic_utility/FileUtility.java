package generic_utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility {
	
	public String getDataFromPropertiesFile(String Key) throws IOException {
		FileInputStream fis1=new FileInputStream("./src/test/resources/commondata.properties");
		Properties pro=new Properties();
		pro.load(fis1);
		String value=pro.getProperty(Key);
	return value;	
	}
	public String getDataFromExcelFile(String sheet, int row, int cell) throws EncryptedDocumentException, IOException {
		FileInputStream fis2=new FileInputStream("./src/test/resources/Data Driven.xlsx");
		Workbook wb=WorkbookFactory.create(fis2);
		String value=wb.getSheet(sheet).getRow(row).getCell(cell).getStringCellValue();
	return value;	
	}
}
