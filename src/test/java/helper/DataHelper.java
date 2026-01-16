package helper;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.FileInputStream;
import java.io.IOException;
public class DataHelper {
    public static void main(String[] args) throws IOException {
            try {
                FileInputStream fis = new FileInputStream("src/test/java/helper/data.xlsx");
                Workbook workbook = new XSSFWorkbook(fis);
                Sheet sheet = workbook.getSheetAt(0);
                for (Row row : sheet) {
                    Cell username = row.getCell(0);
                    Cell password = row.getCell(1);
                    System.out.println("Username: " + username + ", Password: " + password);
                }
                workbook.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

