package com.api.utils;

import com.api.request.model.UserCredentials;
import tools.jackson.databind.ObjectMapper;

import java.io.InputStream;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class JsonReaderUtility {

    private JsonReaderUtility(){}

    public static <T> Iterator<T> readJsonFile(String path,Class<T[]> clazz){
        InputStream is;
        ObjectMapper objectMapper=new ObjectMapper();
        T[] classArray;
        List<T> list=null;
            is=Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
            classArray=objectMapper.readValue(is, clazz);
            list= Arrays.asList(classArray);

            return list.iterator();
    }
}
