package com.api.utils;

import com.api.request.model.UserCredentials;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class ExcelReaderUtility {

    private ExcelReaderUtility(){}

    public static Iterator<UserCredentials> readExcel(String path){

        InputStream is=Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        XSSFWorkbook xssfWorkbook;
        XSSFSheet xssfSheet=null;
        if (is != null) {
            try {
                xssfWorkbook = new XSSFWorkbook(is);
                xssfSheet = xssfWorkbook.getSheet("LoginTestData");
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
            XSSFRow myRow;
            XSSFRow headerRow;
            XSSFCell myCell;

            headerRow=xssfSheet.getRow(0);

            int usernameIndex=-1;
            int passwordIndex=-1;

            for(Cell cell:headerRow){
                if(cell.getStringCellValue().trim().equalsIgnoreCase("username"))
                    usernameIndex= cell.getColumnIndex();
                if(cell.getStringCellValue().trim().equalsIgnoreCase("password"))
                    passwordIndex= cell.getColumnIndex();
            }

            int lastRow=xssfSheet.getLastRowNum();
            XSSFRow rowData;
            UserCredentials userCredentials;
            List<UserCredentials> list=new ArrayList<UserCredentials>();
            for(int i=1;i<=lastRow;i++){
                rowData=xssfSheet.getRow(i);
                userCredentials=new UserCredentials(rowData.getCell(usernameIndex).toString(),
                        rowData.getCell(passwordIndex).toString());
                list.add(userCredentials);
            }

        return list.iterator();
    }
}
