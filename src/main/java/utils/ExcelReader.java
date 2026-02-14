package utils;


import java.io.FileInputStream;


import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelReader {

    public static String getCellData(String sheetName, int row, int col) {
        String value = "";
        try {
            FileInputStream fis = new FileInputStream("C:\\Users\\Pawani.Gupta\\eclipse-workspace\\zfinal_project\\src\\test\\resources\\testdata.xlsx");

            XSSFWorkbook workbook = new XSSFWorkbook(fis);
            XSSFSheet sheet = workbook.getSheet(sheetName);
            if(sheet.getRow(row)!= null && sheet.getRow(row).getCell(col)!= null) {

                DataFormatter formatter = new DataFormatter();
                value = formatter.formatCellValue(sheet.getRow(row).getCell(col));

            }
            workbook.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return value;
    }
}
