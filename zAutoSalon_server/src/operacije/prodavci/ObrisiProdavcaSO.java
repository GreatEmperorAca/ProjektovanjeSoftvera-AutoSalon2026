/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.prodavci;

import java.util.List;
import model.ProdEvidencija;
import model.Prodavac;
import model.Racun;
import model.StavkaRacuna;
import operacije.AbstractSystemOperation;




public class ObrisiProdavcaSO extends AbstractSystemOperation<Prodavac> {

    @Override
    protected void validate(Prodavac prodavac) throws Exception {
        if (prodavac == null) {
            throw new IllegalArgumentException("Prodavac ne sme biti null");
        }
        if (prodavac.getIdProdavac()<= 0) {
            throw new IllegalArgumentException("Prodavac mora imati validan ID");
        }
    }

    @Override
    protected Object executeOperation(Prodavac prodavac) throws Exception {

        // 1️provera dal ima racuna ako ima ne moze 
        List<Racun> racuni
                = broker.selectAll(new Racun());

        for (Racun r : racuni) {
            
            if (r.getProdavac().getIdProdavac() == prodavac.getIdProdavac()) {
                    throw new IllegalArgumentException("Ne moze se obrisati prodavac,jer postoje racuni za njega!");
             
                    
                /*StavkaRacuna kriterijum = new StavkaRacuna();
                kriterijum.setRacun(r);

                List<StavkaRacuna> stavke
                        = broker.selectAll(kriterijum);

                for (StavkaRacuna s : stavke) {
                    broker.delete(s);
                }

                // 3️⃣ Obriši racun
                broker.delete(r);*/
            }
        }

         //provera da li postoje evidencije za prodavca ako ima ne moze
    List<ProdEvidencija> evidencije = broker.selectAll(new ProdEvidencija());

    for (ProdEvidencija pe : evidencije) {
        if (pe.getProdavac().getIdProdavac() == prodavac.getIdProdavac()) {
            throw new IllegalArgumentException("Ne moze se obrisati prodavac, prvo morate da obrisete njegove evidencije!");
            //broker.delete(pe);
        }
    }

        //ako nema ni racune ni evidencije obrisi
        return broker.delete(prodavac);
    }

}
