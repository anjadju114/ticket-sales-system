/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

/**
 *
 * @author Administrator
 */
public class Configuration{
     private Properties properties;

    public Configuration() {
        properties = new Properties();
    }

    public void ucitaj() throws IOException {
        FileInputStream in = new FileInputStream("config.properties");
        properties.load(in);
        in.close();
    }

    public void sacuvaj() throws IOException {
        FileOutputStream out = new FileOutputStream("config.properties");
        properties.store(out, null);
        out.close();
    }

    public void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }
}
