package Utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;

public class WriteExcel {

    public static void writeData(
            String filePath,
            String sheetName,
           // int rowNum,
            int colNum,
            String value) {

        Workbook workbook;
        Sheet sheet;

        try {
            File file = new File(filePath);

            if (file.exists()) {
                FileInputStream fis = new FileInputStream(file);
                workbook = WorkbookFactory.create(fis);
                fis.close();
            } else {
                workbook = new XSSFWorkbook();
            }

            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                sheet = workbook.createSheet(sheetName);
            }

//            for(int i=rowNum;i>=rowNum+1;i++) {
//
//            }
            int nextRowNum = sheet.getLastRowNum() + 1;
            Row row =sheet.createRow(nextRowNum);
//            if (row == null) {
//                row = sheet.createRow(rowNum);
//            }

            Cell cell = row.getCell(colNum);
            if (cell == null) {
                cell = row.createCell(colNum);
            }

            cell.setCellValue(value);

            FileOutputStream fos = new FileOutputStream(filePath);
            workbook.write(fos);
            fos.close();
            workbook.close();

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to write data into Excel");
        }
    }
}
