package utilities;

import org.testng.annotations.DataProvider;

import java.io.IOException;
import java.util.List;

public class DataProviders {

    private static final String File_Path = System.getProperty("user.dir") + "/src/test/resources/testdata/testdata.xlsx";

    @DataProvider(name = "trueLoginData")
    public static Object[][] correctLoginData() throws IOException {
        return getSheetData("validLoginTest");
    }

    @DataProvider(name = "falseLoginData")
    public static Object[][] incorrectLoginData() throws IOException {
        return getSheetData("invalidLoginTest");
    }

    private static Object[][] getSheetData(String sheetName) throws IOException {
        List<String[]> sheetData = ExcelReaderUtility.getSheetData(File_Path, sheetName);

        Object[][] data = new Object[sheetData.size()][sheetData.get(0).length];
        for (int i = 0; i < sheetData.size(); i++) {
            data[i] = sheetData.get(i);
        }
        return data;
    }
}