/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupci;

import model.FizickoLice;
import model.Kupac;
import operacije.AbstractSystemOperation;




public class VratiKupcaFizickoLiceSO extends AbstractSystemOperation<Kupac> {

    private FizickoLice rezultat;

    @Override
    protected void validate(Kupac object) throws Exception {
        if (object == null) {
            throw new IllegalArgumentException("KUpac ne sme biti null");
        }

        if (object.getIdKupac()<= 0) {
            throw new IllegalArgumentException("ID kupca mora biti validan");
        }

        if (!"fizicko".equals(object.getTip())) {
            throw new IllegalArgumentException("Kupac nije fizicko lice");
        }
    }

    @Override
    protected Object executeOperation(Kupac object) throws Exception {
        //FizickoLice fz = broker.selectKupacFizickoLice(object);
        FizickoLice param = new FizickoLice();
        param.setIdKupac(object.getIdKupac());
        
        FizickoLice fz = broker.select(param);
        if (fz == null) {
            return null;

        }

        return fz;
    }

}
