/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacije;

import domen.DomainObject;
import java.sql.*;


public class ObrisiSO<T extends DomainObject<T>> extends AbstractSystemOperation<T> {

    @Override
    protected void validate(T object) throws Exception {
        if (object == null) {
            throw new IllegalArgumentException("Objekat za brisanje ne sme biti null");
        }
    }

    @Override
    protected Object executeOperation(T object) throws Exception {
        // Vrati true/false da li je uspešno obrisan
        try {
             return (boolean) broker.delete(object);
        } catch (SQLIntegrityConstraintViolationException e) {
        throw new Exception("Ne može se obrisati jer postoje povezani podaci ", e);
    }
       
    }
}
