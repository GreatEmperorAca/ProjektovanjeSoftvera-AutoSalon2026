/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.prodavci;

import domen.DomainObject;
import model.Prodavac;
import operacije.AbstractSystemOperation;


public class LoginProdavacSO extends AbstractSystemOperation<Prodavac> {

    @Override
    protected void validate(Prodavac prodavac) throws Exception {
        if (prodavac == null || prodavac.getKorisnickoIme() == null || prodavac.getSifra() == null) {
            throw new IllegalArgumentException("Username i password ne smeju biti null");

        }
        for (Prodavac p : kontroler.Kontroler.getInstance().getUlogovani()) {
            if(prodavac.getKorisnickoIme().equals(p.getKorisnickoIme()) && prodavac.getSifra().equals(p.getSifra()))
                 throw new IllegalArgumentException("Prodavac je vec ulogovan!");
        }
        
    }

    @Override
    protected Object executeOperation(Prodavac prodavac) throws Exception {
        
        Prodavac izBaze = broker.select(prodavac);
        if (izBaze == null) {
            izBaze = new Prodavac();
            izBaze.setIdProdavac(-1);
        }
        return izBaze;

    }

}
