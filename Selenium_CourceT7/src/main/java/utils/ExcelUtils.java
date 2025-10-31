package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    private static Workbook workbook;
    private static Sheet sheet;

    /**
     * this function use for load file excel
     * @param filePath : file path
     * @param sheetName: sheet name
     * @throws IOException
     */
    public static void loadFile(String filePath, String sheetName) throws IOException {
        FileInputStream file = new FileInputStream(filePath);
        workbook = new XSSFWorkbook(file);
        sheet = workbook.getSheet(sheetName);
    }

    /**
     *
     * @param row
     * @param col
     * @return
     */
    public static String readCellData(int row, int col) {
        Cell cell = sheet.getRow(row).getCell(col);
        if (cell.getCellType() == CellType.STRING) {
            return cell.getStringCellValue();
        } else if (cell.getCellType() == CellType.NUMERIC) {
            return String.valueOf((int) cell.getNumericCellValue());
        }
        return "";
    }

    /**
     *
     * @param rowIndex
     * @return
     */
    public static int readColumnCount(int rowIndex) {
        Row row = sheet.getRow(rowIndex);
        if (row == null) {
            return 0;
        }
        return row.getPhysicalNumberOfCells();
    }

    /**
     *
     * @return
     */
    public static int readRowCount() {
        return sheet.getPhysicalNumberOfRows();
    }

    /**
     * Close excel file
     * @throws IOException
     */
    public static void closeFile() throws IOException {
        workbook.close();
    }

}