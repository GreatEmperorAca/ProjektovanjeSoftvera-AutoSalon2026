/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupci;

import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;
import operacije.AbstractSystemOperation;




public class VratiKupcaPravnoLiceSO extends AbstractSystemOperation<Kupac> {

    private PravnoLice rezultat;

    @Override
    protected void validate(Kupac object) throws Exception {
        if (object == null) {
            throw new IllegalArgumentException("Kupac ne sme biti null");
        }

        if (object.getIdKupac()<= 0) {
            throw new IllegalArgumentException("ID kupca mora biti validan");
        }

                if (!"pravno".equals(object.getTip())) {
            throw new IllegalArgumentException("Kupac nije pravno lice");
        }
    }

    @Override
    protected Object executeOperation(Kupac object) throws Exception {
       // PravnoLice pl = brokerkupac.selectKupacPravnoLice(object);

        PravnoLice param = new PravnoLice();
        param.setIdKupac(object.getIdKupac());
        
        PravnoLice pl = broker.select(param);
       
        if (pl == null) {
           return null;
        }

        return pl;
    }

}
