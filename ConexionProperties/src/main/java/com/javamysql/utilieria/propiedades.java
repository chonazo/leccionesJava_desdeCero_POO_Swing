
package com.javamysql.utilieria;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class propiedades {
    
    public Properties cargarArchivoProperties() throws FileNotFoundException, IOException{
        Properties propiedades = new Properties();
        InputStream archivo=new FileInputStream("C:\\Users\\varios.SALEMMA\\Documents\\NetBeansProjects\\ConexionProperties\\src\\main\\resources\\conexionBD.properties");
        propiedades.load(archivo);
        return propiedades;
        
    }
}
