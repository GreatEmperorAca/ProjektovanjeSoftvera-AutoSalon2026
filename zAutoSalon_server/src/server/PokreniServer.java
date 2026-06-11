/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import baza.Konekcija;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import kontroler.Kontroler;

/**
 *
 * @author Proba
 */
public class PokreniServer extends Thread {
    private ServerSocket serverskiSoket;
    private boolean kraj = false;
    private int PORT;
 

    public int getPORT() {
        return PORT;
    }

    public void setPORT(int PORT) {
        this.PORT = PORT;
    }

   
    
    
    @Override
    public void run() {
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

           
            String portString = props.getProperty("server.port");
            try {
                PORT = Integer.parseInt(portString);
            } catch (NumberFormatException e) {
                Logger.getLogger(PokreniServer.class.getName()).log(Level.WARNING, "Nevalidan port u config fajlu, koristi se default 9000", e);
                PORT = 9000;
            }
        
        try {
            serverskiSoket = new ServerSocket(PORT);
            System.out.println("Server pokrenut!");
            
            while (!kraj) {                
                Socket s = serverskiSoket.accept();
                System.out.println("Klijent povezan!");
                
                ObradaKlijentskihZahteva nit = new ObradaKlijentskihZahteva(s);
                //kontroler.Kontroler.getInstance().getSveKonekcije().add(nit);
                nit.start();
            }
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public void ugasiServer(){
        kraj = true;
        
        try {
             Kontroler.getInstance().odjaviSvePrijavljene();
            if (serverskiSoket != null && !serverskiSoket.isClosed()) {
                serverskiSoket.close();
            }
            kontroler.Kontroler.getInstance().ocistiKonekcije();
             System.out.println("Server je ugasen");
        } catch (IOException ex) {
            Logger.getLogger(PokreniServer.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
}
