/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontroler;

import baza.DBBroker;
import baza.DBKupac;
import domen.DomainObject;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;
import model.Prodavac;
import model.Racun;
import model.StavkaRacuna;
import operacije.DodajSO;
import operacije.racuni.IzmeniRacunSO;
import operacije.IzmeniSO;
import operacije.kupci.UbaciKupcaSO;
import operacije.racuni.UbaciRacunSO;
import operacije.prodavci.LoginProdavacSO;
import operacije.kupci.ObrisiKupcaSO;
import operacije.prodavci.ObrisiProdavcaSO;
import operacije.ObrisiSO;
import operacije.VratiJednogSO;
import operacije.kupci.VratiKupcaFizickoLiceSO;
import operacije.kupci.VratiKupcaPravnoLiceSO;
import operacije.VratiSveSO;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author Proba
 */
public class Kontroler {
    private static Kontroler instance;
    private List<ObradaKlijentskihZahteva> sveKonekcije;
    private List<ObradaKlijentskihZahteva> sviProdavci;
    private List<ObradaKlijentskihZahteva> sviKupci;
    private List<Prodavac> ulogovani;
    private DBBroker dbb;
   
    public static Kontroler getInstance() {
    if(instance==null){
        instance = new Kontroler();
    }
        
        return instance;
    }
    
    

    public Kontroler() {
    dbb=new DBBroker();
   
    sveKonekcije = new ArrayList<>();
    sviKupci= new ArrayList<>();
    sviProdavci=new ArrayList<>();
    ulogovani = new ArrayList<>();
    }

    public List<Prodavac> getUlogovani() {
        return ulogovani;
    }

    public void setUlogovani(List<Prodavac> ulogovani) {
        this.ulogovani = ulogovani;
    }
    
    

    public List<ObradaKlijentskihZahteva> getSveKonekcije() {
        return sveKonekcije;
    }

    public void setSveKonekcije(List<ObradaKlijentskihZahteva> sveKonekcije) {
        this.sveKonekcije = sveKonekcije;
    }

    public List<ObradaKlijentskihZahteva> getSviProdavci() {
        return sviProdavci;
    }

    public void setSviProdavci(List<ObradaKlijentskihZahteva> sviProdavci) {
        this.sviProdavci = sviProdavci;
    }

    public List<ObradaKlijentskihZahteva> getSviKupci() {
        return sviKupci;
    }

    public void setSviKupci(List<ObradaKlijentskihZahteva> sviKupci) {
        this.sviKupci = sviKupci;
    }
    
    
    
      public Prodavac loginProdavca(Prodavac prodavac) {
        try {
            Prodavac p = (Prodavac) new LoginProdavacSO().execute(prodavac);
            ulogovani.add(p);
            System.out.println(p);
            System.out.println(ulogovani);
            return p;
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;

    }

    public int dodajKupca(Kupac k) {
        try {
            int kupacId = (int) new UbaciKupcaSO().execute(k);
            return kupacId;
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return -1;
    }
    
     public boolean obrisiKupca(Kupac k) {
        try {
            return (boolean) new ObrisiKupcaSO().execute(k);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

     public <T extends DomainObject<T>> List<T> vratiSve(T object) {
        try {
            return (List<T>) new VratiSveSO<T>().execute(object);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return new ArrayList<T>();
    }
     
     public <T extends DomainObject<T>> T vratiJednog(T object) {
        try {
            return (T) new VratiJednogSO<T>().execute(object);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public FizickoLice vratiJednogKupcaFizickoLice(Kupac kupac) {
         try {
            return (FizickoLice) new VratiKupcaFizickoLiceSO().execute(kupac);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    public PravnoLice vratiJednogKupcaPravnoLice(Kupac kupac) {
        try {
            return (PravnoLice) new VratiKupcaPravnoLiceSO().execute(kupac);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

      public <T extends DomainObject<T>> boolean dodaj(T object) {
        try {
            return (boolean) new DodajSO<T>().execute(object);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }
    public <T extends DomainObject<T>> boolean izmeni(T object) {
        try {
            return (boolean) new IzmeniSO<T>().execute(object);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

     public <T extends DomainObject<T>> boolean obrisi(T object) {
        try {
            return (boolean) new ObrisiSO<T>().execute(object);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public boolean obrisiProdavca(Prodavac p) {
        try {
            return (boolean) new ObrisiProdavcaSO().execute(p);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public int dodajRacun(Racun racun, List<StavkaRacuna> stavke) {
       try {
            UbaciRacunSO so = new UbaciRacunSO(stavke);
            int racunId= (int) so.execute(racun);
            return racunId;
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return -1;
    }

    public boolean izmeniRacun(Racun racun, List<StavkaRacuna> stavke) {
         try {
            return (boolean) new IzmeniRacunSO(stavke).execute(racun);
        } catch (Exception ex) {
            Logger.getLogger(Kontroler.class.getName()).log(Level.SEVERE, null, ex);
        }
        return false;
    }

    public void odjaviSvePrijavljene() {
        for(ObradaKlijentskihZahteva prodavac:sviProdavci){
            if(prodavac!=null && prodavac.getUlogovan()!=null){
                prodavac.serverskiLogoutProdavca();
            }
        }
    }

    public void ocistiKonekcije() {
        sveKonekcije = new ArrayList<>();
        sviKupci = new ArrayList<>();
        sviProdavci = new ArrayList<>();
    }

    
    
    
    
    
}
