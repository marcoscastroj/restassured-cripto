package com.unifacisa.rest.utils;

import java.io.FileInputStream;
import java.util.Properties;

public class Manipulation {
    private Manipulation() {}

    public static Properties getProp(){
        Properties prop = new Properties();
        try{
            String caminhoDoArquivo = System.getProperty("properties.path");


            if (caminhoDoArquivo == null) {
                caminhoDoArquivo = "src/main/resources/credentials-teste.properties";
            }


            FileInputStream file = new FileInputStream(caminhoDoArquivo);
            prop.load(file);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return prop;
    }
}
