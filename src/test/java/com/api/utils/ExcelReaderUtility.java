package com.api.utils;

import com.api.dataproviders.bean.UserBean;
import com.api.request.model.UserCredentials;
import com.poiji.bind.Poiji;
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

    public static <T> Iterator<T> readExcel(String path,String sheetName,Class<T> clazz ){

        InputStream is=Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        XSSFWorkbook xssfWorkbook;
        XSSFSheet xssfSheet=null;
        if (is != null) {
            try {
                xssfWorkbook = new XSSFWorkbook(is);
                xssfSheet = xssfWorkbook.getSheet(sheetName);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        List<T> list= Poiji.fromExcel(xssfSheet, clazz);
        return list.iterator();
    }
}
