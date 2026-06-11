/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije.kupci;

import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;
import operacije.AbstractSystemOperation;



public class UbaciKupcaSO extends AbstractSystemOperation<Kupac> {

    @Override
    public void validate(Kupac k) throws Exception {
        if (k == null) {
            throw new Exception("Kupac ne sme biti null");
        }

        if (!(k instanceof PravnoLice || k instanceof FizickoLice)) {
            throw new Exception("Nepoznat tip kupca, kategorija mora biti poznata!");
        }
    }

    @Override
    protected Object executeOperation(Kupac k) throws Exception {

        //  INSERT u kupac
        Kupac roditelj=new Kupac(0, k.getImeKupca(), k.getTelefon(), k.getEmail(), k.getTip());
        int id = (int) broker.insert(roditelj);
        k.setIdKupac(id);
        System.out.println("ID kupca pre inserta deteta = " + k.getIdKupac());


        //  INSERT u specijalizaciju
        //if ("pravno".equals(k.getTip())) {
        if (k instanceof PravnoLice) {
            broker.insert((PravnoLice) k);
            return id;
        } else {
           broker.insert((FizickoLice) k);
           return id;
        }
    }

}

/*
        // 2. INSERT u specijalizaciju
        if (k instanceof PravnoLice) {
            broker.insert((PravnoLice) k);
            return id;
        } else {
           broker.insert((FizickoLice) k);
           return id;
        }
    }*/