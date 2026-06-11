/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni;

import java.util.List;

import java.sql.SQLException;
import model.Racun;
import model.StavkaRacuna;
import operacije.AbstractSystemOperation;


public class IzmeniRacunSO extends AbstractSystemOperation<Racun> {

    private List<StavkaRacuna> noveStavke;

    public IzmeniRacunSO(List<StavkaRacuna> noveStavke) {
        this.noveStavke = noveStavke;
    }

    @Override
    protected void validate(Racun r) throws Exception {
        if (r == null) {
            throw new IllegalArgumentException("racun ne sme biti null");
        }
        if (r.getIdRacun()<= 0) {
            throw new IllegalArgumentException("Nevalidan ID racuna");
        }
        if(r.getDatum()==null){
            throw new IllegalArgumentException("Nevalidan datum racuna");
        }
        if(r.getMesto()==null){
            throw new IllegalArgumentException("Nevalidno mesto");
        }
        if(r.getIznosUkupno()<=0){
            throw new IllegalArgumentException("Nevalidan iznops racuna!");
        }
        if (noveStavke == null || noveStavke.isEmpty()) {
            throw new IllegalArgumentException("racun mora imati barem jednu stavku");
        }
        for (StavkaRacuna s : noveStavke) {
            if (s.getVozilo()== null) {
                throw new IllegalArgumentException("Nevalidna stavka racuna");
            }
        }
    }

    @Override
    protected Object executeOperation(Racun r) throws Exception {
        
        //stare stavke
        StavkaRacuna primerStavke = new StavkaRacuna();
        primerStavke.setRacun(r);
        List<StavkaRacuna> stareStavke = broker.selectAll(primerStavke);

        // update samog racuna (iznos)
        boolean uspeh = (boolean) broker.update(r);
        if (!uspeh) {
            throw new SQLException("Racun nije izmenjen");
        }

        // Obrada stavki
        // brisu se one koje vise ne postoje
        for (StavkaRacuna stara : stareStavke) {
            boolean postoji = false;
            for (StavkaRacuna nova : noveStavke) {
                if (stara.getVozilo().getIdVozilo()== nova.getVozilo().getIdVozilo()&& stara.getKolicina()==nova.getKolicina()) {
                    postoji = true;
                    break;
                }
            }
            if (!postoji) {
                broker.delete(stara);
            }
        }

        //dodavanje novih stavki i update postojecih
        int rb = 0;

        if (!stareStavke.isEmpty()) {
            StavkaRacuna poslednja = stareStavke.get(stareStavke.size() - 1);
            rb = poslednja.getRb();
        }

        for (StavkaRacuna nova : noveStavke) {
            nova.setRacun(r);

            StavkaRacuna postojeca = null;
            for (StavkaRacuna stara : stareStavke) {
                if (stara.getVozilo().getIdVozilo()== nova.getVozilo().getIdVozilo() && stara.getKolicina()==nova.getKolicina()) {
                    postojeca = stara;
                    break;
                }
            }

            if (postojeca == null) {
                //nema je u starim(SASVIM NOVA STAVKA)
                rb++;
                nova.setRb(rb);
                broker.insert(nova);
            } else if (postojeca.isDifferent(nova)) {
                //ima je u starim (STARA STAVKA)
                broker.update(nova);
            }
        }

        return true;
    }

}
