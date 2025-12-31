import Utilis.ExcelReader;
import org.testng.annotations.Test;

public class BillPayTest extends BaseTest {
    @Test
    public void billPayTestCase(){
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("mesterTester20", "123456789Omar");
        BillPayPage billPayPage = new BillPayPage(driver);
        for (int i = 1; i <= 23; i++) {
            billPayPage.payBill(
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 0),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 1),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 2),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 3),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 4),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 5),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 6),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 7),
                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 8)
//                    ExcelReader.getExcelFileData("BillPayData", "Sheet1", i, 9)
            );
        }

        /*billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 3, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 4, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 5, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 6, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 7, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 8, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 9, 9)

        );

        billPayPage.payBill(
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 0),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 1),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 2),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 3),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 4),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 5),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 6),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 7),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 8),
                ExcelReader.getExcelFileData("BillPayData", "Sheet1", 10, 9)

        );*/
    }

}
