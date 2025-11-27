package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	//DataProvider1
	
	@DataProvider(name = "LoginData")
	public String [][] getData() throws IOException{
		
		String path = ".\\testData\\OpencartLoginData.xlsx";
		
		ExcelUtils xlutil = new ExcelUtils(path);
		
		int totalrows = xlutil.getrowcount("Sheet1");
		int totalcols = xlutil.getcellcount("Sheet1", 1);
		
		String logindata[][] = new String[totalrows][totalcols]; //created two dimension array same as given data
		
		for(int i = 1; i<totalrows; i++) {
			
			for(int j = 0; j<=totalcols; j++) {
				
				logindata[i-1][j] = xlutil.getcellData("Sheet",i , j);
			}
		}
		return logindata;  //return two dimension array
	}

}
