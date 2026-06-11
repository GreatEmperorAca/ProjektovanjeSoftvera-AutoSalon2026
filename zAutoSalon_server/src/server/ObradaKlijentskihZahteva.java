/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import domen.DomainObject;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kontroler.Kontroler;
import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;
import model.Prodavac;
import model.pomocne.RacunWrapper;
import operacije.Operacije;
import static operacije.Operacije.DODAJ;
import static operacije.Operacije.VRATI_KUPCA_FIZICKO_LICE;
import static operacije.Operacije.VRATI_KUPCA_PRAVNO_LICE;
import static operacije.Operacije.VRATI_SVE;
import transfer.KlijentskiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Proba
 */
public class ObradaKlijentskihZahteva extends Thread {
    private Socket s;
    private boolean kraj = false;
    private Prodavac ulogovan = null;
    private boolean jeProdavac = false;
    List<Kupac> listaKupaca;
    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
    }
    
     public void run() {
        try{
         while (!kraj) {
         KlijentskiZahtev kz = primiZahtev();
         ServerskiOdgovor so = new ServerskiOdgovor();
         
          if (kz == null) {
                    System.out.println("Klijentski zahtev je prazan : NEMA KONEKCIJE");
                    break;
                }
         switch (kz.getOperacija()) {
                 case Operacije.LOGIN_PRODAVAC:
                        if (kz.getParam() instanceof Prodavac) {
                            Prodavac prodavac = (Prodavac) kz.getParam();

                            Prodavac ulogovaniProdavac = Kontroler.getInstance().loginProdavca(prodavac);

                            if (ulogovaniProdavac != null && ulogovaniProdavac.getIdProdavac() > 0) {
                                this.jeProdavac = true;
                                Kontroler.getInstance().getSviProdavci().add(this);
                                Kontroler.getInstance().getSveKonekcije().add(this);
                                this.ulogovan=ulogovaniProdavac;
                              
                                so.setParam(ulogovaniProdavac);
                                System.out.println("Prodavac se uspesno ulogovao: " + ulogovaniProdavac.getImePrezime());
                            } else {

                                so.setParam(null);
                                System.out.println("Neuspesan login prodavca");
                            }
                            so.setOperacija(Operacije.VRATI_JEDNOG);
                            posaljiOdgovor(so);
                        }
                        break;
                 case Operacije.LOGOUT_PRODAVAC:
                        Kontroler.getInstance().getUlogovani().remove((Prodavac)kz.getParam());
                        this.jeProdavac = false;
                        so = new ServerskiOdgovor(operacije.Operacije.LOGOUT_PRODAVAC, true);
                        posaljiOdgovor(so);
                        //log poruke
                        System.out.println("Prodavac se odlogovao");
                        kraj = true;
                        break;
                 case Operacije.VRATI_SVE_KUPCE:
                        listaKupaca = Kontroler.getInstance().vratiSve(new Kupac());
                        so = new ServerskiOdgovor();
                        so.setParam(listaKupaca);
                        so.setOperacija(Operacije.VRATI_SVE_KUPCE);
                        posaljiOdgovor(so);
                        if(listaKupaca!=null){
                            System.out.println("Vracam listu kupaca");
                        } else{
                            System.out.println("Lista kupaca je prazna ili je doslo do greske");
                        }
                        break;
                 case VRATI_SVE:
                        DomainObject objekat = (DomainObject) kz.getParam();
                        List lista = Kontroler.getInstance().vratiSve(objekat);
                        
                        if(lista!=null){
                            System.out.println("Vracam listu objekata tipa: "+objekat.getClass());
                        }
                        else{
                            System.out.println("Lista objekata je prazna ili je doslo do greske");
                        }
                        so.setParam(lista);
                        so.setOperacija(Operacije.VRATI_SVE);
                        posaljiOdgovor(so);
                        break;
                case Operacije.VRATI_KUPCA_FIZICKO_LICE:
                        FizickoLice fz = Kontroler.getInstance().vratiJednogKupcaFizickoLice((Kupac) kz.getParam());
                        so = new ServerskiOdgovor();
                        so.setParam(fz);
                        so.setOperacija(VRATI_KUPCA_FIZICKO_LICE);
                        posaljiOdgovor(so);
                        if(fz!=null){
                            System.out.println("Vracam kupca tipa fizicko lice: "+fz.toString());
                        }
                        else{
                            System.out.println("Doslo je do greske pri vracanju fizickog lica");
                        }
                        break;
                    case Operacije.VRATI_KUPCA_PRAVNO_LICE:
                        PravnoLice pl = Kontroler.getInstance().vratiJednogKupcaPravnoLice((Kupac) kz.getParam());
                        so = new ServerskiOdgovor();
                        so.setParam(pl);
                        so.setOperacija(VRATI_KUPCA_PRAVNO_LICE);
                        posaljiOdgovor(so);
                        if(pl!=null){
                            System.out.println("Vracam pravno lice: "+pl.toString());
                        }
                        else{
                            System.out.println("Doslo je do greske pri vracanju pravnog lica");
                        }
                        break;
                        
                        case DODAJ:
                        objekat = (DomainObject) kz.getParam();
                        boolean dodatObj = Kontroler.getInstance().dodaj(objekat);

                        so.setParam(dodatObj);
                        so.setOperacija(Operacije.DODAJ);
                        posaljiOdgovor(so);
                        if(dodatObj){
                            System.out.println("Objekat klase: "+objekat.getClass()+" je uspesno dodat");
                        }
                        else{
                            System.out.println("Doslo je do greske pri dodavanju objekta");
                        }
                        break;
                        
                      case operacije.Operacije.IZMENI:
                        objekat = (DomainObject) kz.getParam();
                        boolean izmenjen = Kontroler.getInstance().izmeni(objekat);
                        
                        so.setParam(izmenjen);
                        so.setOperacija(Operacije.IZMENI);
                        posaljiOdgovor(so);
                        if(izmenjen){
                            System.out.println("Objekat klase: "+objekat.getClass()+" je uspesno izmenjen");
                        }
                        else{
                            System.out.println("Doslo je do greske pri izmeni objekta");
                        }
                        break;
                       case operacije.Operacije.OBRISI:
                        objekat = (DomainObject) kz.getParam();
                        boolean obrisan = Kontroler.getInstance().obrisi(objekat);

                        so.setParam(obrisan);
                        so.setOperacija(Operacije.OBRISI);
                        posaljiOdgovor(so);
                         if(obrisan){
                            System.out.println("Objekat klase: "+objekat.getClass()+" je uspesno obrisan");
                        }
                        else{
                            System.out.println("Doslo je do greske pri brisanju objekta");
                        }
                        break;
                case Operacije.DODAJ_KUPAC:
                        Kupac k=(Kupac) kz.getParam();
                        int kupacId=kontroler.Kontroler.getInstance().dodajKupca(k);
                        
                        if(kupacId>0){
                        System.out.println("Ubacen kupac: "+k.getImeKupca());
                        }
                        else System.out.println("Greska pri ubacivanju kupca: "+k.getImeKupca());
                        so.setParam(kupacId);
                        so.setOperacija(operacije.Operacije.DODAJ_KUPAC);
                        posaljiOdgovor(so);
                        break;
                case Operacije.OBRISI_KUPCA:
                        k=(Kupac) kz.getParam();
                        boolean uspesno=kontroler.Kontroler.getInstance().obrisiKupca(k);
                        
                        if(uspesno) System.out.println("Obrisan kupac: "+k.getImeKupca());
                        else System.out.println("Neuspeh brisanja kupca: "+k.getImeKupca());
                        so.setParam(uspesno);
                        so.setOperacija(operacije.Operacije.OBRISI_KUPCA);
                        posaljiOdgovor(so);
                        break;
                
                case Operacije.OBRISI_PRODAVCA:
                        Prodavac p=(Prodavac) kz.getParam();
                        uspesno=kontroler.Kontroler.getInstance().obrisiProdavca(p);
                        
                        if(uspesno) System.out.println("Obrisan prodavac: "+p.getImePrezime());
                        else System.out.println("Neuspeh brisanja prodavca: "+p.getImePrezime());
                        so.setParam(uspesno);
                        so.setOperacija(operacije.Operacije.OBRISI_PRODAVCA);
                        posaljiOdgovor(so);
                        break;
                case Operacije.DODAJ_RACUN:
                        RacunWrapper rw = (RacunWrapper) kz.getParam();
                        int racunId = kontroler.Kontroler.getInstance().dodajRacun(rw.getRacun(), rw.getStavke());

                        if(racunId>0){
                        System.out.println("Sistem je ubacio racun za kupca: " + rw.getRacun().getKupac().getImeKupca());
                        }else System.out.println("Greska pri ubacivanju racuna za kupca: " + rw.getRacun().getKupac().getImeKupca());

                        so.setParam(racunId);
                        so.setOperacija(operacije.Operacije.DODAJ_RACUN);
                        posaljiOdgovor(so);
                        break;
                 case operacije.Operacije.IZMENI_RACUN:
                        rw=(RacunWrapper) kz.getParam();
                        boolean izmenjena=Kontroler.getInstance().izmeniRacun(rw.getRacun(),rw.getStavke());
                        
                        so.setParam(izmenjena);
                        so.setOperacija(Operacije.IZMENI_RACUN);
                        posaljiOdgovor(so);
                        if(izmenjena){
                        System.out.println("Izmenjen racun za kupca: " + rw.getRacun().getKupac().getImeKupca());
                        }else System.out.println("Greska pri izmeni racuna za kupca: " + rw.getRacun().getKupac().getImeKupca());
                        
                        break;
                        
                        
                 default:
                     throw new AssertionError();
             }
             posaljiOdgovor(so);
         }
        }finally {
            // Ukloni iz odgovarajuće liste pri zatvaranju
            if (jeProdavac) {
                Kontroler.getInstance().getSviProdavci().remove(this);
            } else {
                Kontroler.getInstance().getSviKupci().remove(this);
            }

            if (s != null && !s.isClosed()) {
                try {
                    s.close();
                    System.out.println("Korisnik se odvezao.");
                    System.out.flush();
                } catch (IOException ex) {
                    Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
 
     }
     
     
     public void posaljiOdgovor(ServerskiOdgovor so){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
     }
     
     public KlijentskiZahtev primiZahtev(){
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return (KlijentskiZahtev) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
     }

    public Prodavac getUlogovan() {
        return ulogovan;
    }

    public void setUlogovan(Prodavac ulogovan) {
        this.ulogovan = ulogovan;
    }

    public void serverskiLogoutProdavca() {
        this.jeProdavac = false;

        ServerskiOdgovor so = new ServerskiOdgovor(Operacije.SERVER_LOGOUT_PRODAVAC, true);
        posaljiOdgovor(so);

        kraj = true;
    }
     
     
}
