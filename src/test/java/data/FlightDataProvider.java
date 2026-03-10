package data;

import org.testng.annotations.DataProvider;
import utils.ExcelUtils;

public class FlightDataProvider {

@DataProvider(name="flightData")

public Object[][] getData()
{

String path = System.getProperty("user.dir")
        + "/src/test/resources/TestData.xlsx";

return ExcelUtils.getExcelData(path,"Sheet1");

}

}