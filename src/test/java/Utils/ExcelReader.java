package Utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.WebDriver;

public class ExcelReader {



	public ExcelReader(WebDriver driver) {
		// TODO Auto-generated constructor stub
	}

//	public static HashMap<String, String> readExcel(String sheetname, int rowNumber)
//            throws EncryptedDocumentException, IOException {
//
//        HashMap<String, String> data = new HashMap<>();
//
//        FileInputStream fis = new FileInputStream("./src/test/resources/UserData.xlsx");
//        Workbook workbook = WorkbookFactory.create(fis);
//        Sheet sheet = workbook.getSheet(sheetname);
//
//        Row row = sheet.getRow(rowNumber);
//        Row header = sheet.getRow(0);   // Header row (titles)
//
//        int cellCount = header.getLastCellNum();
//
//        for (int i = 0; i < cellCount; i++) {
//            String key = header.getCell(i).getStringCellValue();  // e.g., "Name", "Email"
//           // String value=row.getCell(i).getStringCellValue();
//        	String value = getCellValueAsString(row.getCell(i)); // actual row value
//            data.put(key, value);
//        }
//
//        workbook.close();
//        fis.close();
//
//        return data;
//    }
        public static HashMap<String, String> readExcel(String filepath, String sheetName, int rowNum) throws IOException {
            HashMap<String, String> data = new HashMap<>();

            FileInputStream fis = new FileInputStream(filepath);
            Workbook wb = WorkbookFactory.create(fis);
            Sheet sheet = wb.getSheet(sheetName);

            Row row = sheet.getRow(rowNum);
            if (row == null) {
                wb.close();
                fis.close();
                throw new IllegalArgumentException("Row " + rowNum + " does not exist in sheet " + sheetName);
            }
            //checking for header
            for (int i = 0; i < row.getLastCellNum(); i++) {
                Row headerRow = sheet.getRow(0);
                if (headerRow == null) {
                    wb.close();
                    fis.close();
                    throw new IllegalStateException("Header row (row 0) is missing");
                }

                Cell headerCell = headerRow.getCell(i);
                if (headerCell == null) {
                    // skip columns without header
                    continue;
                }
                String key = sheet.getRow(0).getCell(i).getStringCellValue();  // Header
                Cell cell = row.getCell(i);

                String value = "";

                switch (cell.getCellType()) {
                    case STRING:
                        value = cell.getStringCellValue();
                        break;

                    case NUMERIC:
                        value = String.valueOf((long) cell.getNumericCellValue());  // convert numeric to string
                        break;

                    case BOOLEAN:
                        value = String.valueOf(cell.getBooleanCellValue());
                        break;

                    case FORMULA:
                        value = cell.getCellFormula();
                        break;

                    case BLANK:
                        value = "";
                        break;

                    default:
                        value = "";
                }

                data.put(key, value);
            }

            wb.close();
            fis.close();
            return data;
        }


    //	private static String getCellValueAsString(Cell cell) {
    //		// TODO Auto-generated method stub
    //		if (cell == null)
//            return "";
//
//        switch (cell.getCellType()) {
//
//        case STRING:
//            return cell.getStringCellValue().trim();
//
//        case NUMERIC:
//            if (DateUtil.isCellDateFormatted(cell)) {
//                return cell.getDateCellValue().toString();
//            } else {
//                return String.valueOf((long) cell.getNumericCellValue());
//            }
//
//        case BOOLEAN:
//            return String.valueOf(cell.getBooleanCellValue());
//
//        case FORMULA:
//            return cell.getCellFormula();
//
//        case BLANK:
//            return "";
//
//        default:
//            return "";
//        }	}

    //this code is not working for read last cell value
    public static String getLastApplicationNumber(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                return null; // Sheet doesn't exist
            }

            // Get the last row index
            int lastRowNum = sheet.getLastRowNum();
            if (lastRowNum < 0) {
                return null; // Sheet is empty
            }

            // Get the last row
            Row lastRow = sheet.getRow(lastRowNum);
            if (lastRow == null) {
                return null; // No data in last row
            }

            // Get column 1 (Application Number) from the last row
            Cell appNumberCell = lastRow.getCell(0);
            if (appNumberCell == null) {
                return null;
            }

            return appNumberCell.getStringCellValue(); // or getCellValueAsString(appNumberCell) for safer conversion

        } catch (Exception e) {
            throw new RuntimeException("Failed to read last application number", e);
        }
    }

    // Helper method (if cell type varies)
    private static String getCellValueAsString(Cell cell) {
        if (cell == null) return null;

        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue();
            case NUMERIC: return String.valueOf((long) cell.getNumericCellValue());
            default: return null;
        }
    }


    //2nd approach
//    public static String getLastApplicationNumber(String filePath, String sheetName) {
//        try (FileInputStream fis = new FileInputStream(filePath);
//             Workbook workbook = WorkbookFactory.create(fis)) {
//
//            Sheet sheet = workbook.getSheet(sheetName);
//            if (sheet == null) return null;
//
//            for (int i = sheet.getLastRowNum(); i >= 0; i--) {
//                Row row = sheet.getRow(i);
//                if (row == null) continue;
//
//                Cell cell = row.getCell(0);
//                if (cell == null) continue;
//
//                return getCellValueAsString(cell);
//            }
//            return null;
//
//        } catch (Exception e) {
//            throw new RuntimeException("Failed to read last application number", e);
//        }
//    }
//    private static String getCellValueAsString(Cell cell) {
//        switch (cell.getCellType()) {
//            case STRING:
//                return cell.getStringCellValue().trim();
//            case NUMERIC:
//                return String.valueOf((long) cell.getNumericCellValue());
//            case FORMULA:
//                return cell.getCellFormula();
//            default:
//                return null;
//        }
//    }


}
