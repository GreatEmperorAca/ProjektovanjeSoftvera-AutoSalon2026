/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.racuni;

import java.util.List;
import model.Racun;
import model.StavkaRacuna;
import operacije.AbstractSystemOperation;


public class UbaciRacunSO extends AbstractSystemOperation<Racun> {

    private List<StavkaRacuna> stavke;

    public UbaciRacunSO(List<StavkaRacuna> stavke) {
        this.stavke = stavke;
    }

    @Override
    protected void validate(Racun racun) throws Exception {
        if (racun == null) {
            throw new IllegalArgumentException("Racun ne sme biti null");
        }
        if (stavke == null || stavke.isEmpty()) {
            throw new IllegalArgumentException("Racun mora imati barem jednu stavku");
        }
        for (StavkaRacuna s : stavke) {
            if (s.getIznos() < 0  || s.getVozilo()==null || s.getCena()<0){
                throw new IllegalArgumentException("Nevalidna stavka racuna");
            }
        }
    }

    @Override
    protected Object executeOperation(Racun racun) throws Exception {
        int rb = 0;

        //ubacivanje racuna
        int racunId = (int) broker.insert(racun);
        racun.setIdRacun(racunId);

        //ubacujem stavke
        for (StavkaRacuna s : stavke) {
            rb++;
            s.setRb(rb);
            s.setRacun(racun);
            broker.insert(s);
        }

        return racunId;
    }

}
