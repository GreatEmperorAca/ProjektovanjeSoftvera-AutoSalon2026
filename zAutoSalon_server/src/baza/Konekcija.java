/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 *
 * @author Proba
 */
public class Konekcija {
    private static Konekcija instance;
    private static Connection konekcija;
     String url;
            String user;
            String pass;

    public void setUrl(String url) {
        this.url = url;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public void setPass(String pass) {
        this.pass = pass;
    }
            
            

    public static Konekcija getInstance() {
        if (instance == null) {
            instance = new Konekcija();
        }
        return instance;
    }

    private Konekcija() {
        try {

            Properties props = new Properties();

            // direktna putanja u stringu
            
            String windowsPath = "C:\\Users\\Proba\\Documents\\NetBeansProjects\\zAutoSalon_server\\configuration\\config.properties";
            
            // ucitavanje propertija
            try (FileInputStream fis = new FileInputStream(windowsPath)) {
                props.load(fis);
            } catch (FileNotFoundException ex) {
                System.getLogger(Konekcija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            } catch (IOException ex) {
                System.getLogger(Konekcija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }

            //drugi unos su default vrednosti ako ne uspe da nadje konfiguraciju
            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String pass = props.getProperty("db.pass");
            System.out.println(url);
            System.out.println(user);
            System.out.println(pass);
            konekcija = DriverManager.getConnection(url, user, pass);
            konekcija.setAutoCommit(false);

        } catch (SQLException ex) {
            System.out.println("GRESKA: "+ex);
        }
    }

    public Connection getKonekcija() {
        return konekcija;
    }

}
