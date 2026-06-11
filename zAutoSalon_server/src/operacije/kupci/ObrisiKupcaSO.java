/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupci;

import java.util.List;
import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;
import model.Racun;
import model.StavkaRacuna;
import operacije.AbstractSystemOperation;



public class ObrisiKupcaSO extends AbstractSystemOperation<Kupac> {

    @Override
    protected void validate(Kupac kandidat) throws Exception {
        if (kandidat == null) {
            throw new IllegalArgumentException("Kupac za brisanje ne sme biti null");
        }
        if (kandidat.getIdKupac()<= 0) {
            throw new IllegalArgumentException("Kupac mora imati validan ID");
        }
    }

    @Override
    protected Object executeOperation(Kupac kupac) throws Exception {

        // 1️ucitaj sve racune
        List<Racun> racuni = broker.selectAll(new Racun());

        for (Racun r : racuni) {

            if (r.getKupac().getIdKupac() == kupac.getIdKupac()) {
                throw new IllegalArgumentException("Ne moze se obrisati kupac, postoje racuni za njega");

               /* StavkaRacuna kriterijum = new StavkaRacuna();
                kriterijum.setRacun(r);

                List<StavkaRacuna> stavke = broker.selectAll(kriterijum);

                for (StavkaRacuna s : stavke) {
                    broker.delete(s);
                }
                broker.delete(r);*/
            }
        }

        // Obrisi iz podtabele kupca

                if ("pravno".equals(kupac.getTip())) {

                    PravnoLice pl = new PravnoLice();
                    pl.setIdKupac(kupac.getIdKupac());
                       System.out.println("TESTTTTT");
                    broker.delete(pl);

                } else  {

                    FizickoLice fl = new FizickoLice();
                    fl.setIdKupac(kupac.getIdKupac());

                    broker.delete(fl);
                }

        // obrisi samog kupca
        return broker.delete(kupac);
    }
}
