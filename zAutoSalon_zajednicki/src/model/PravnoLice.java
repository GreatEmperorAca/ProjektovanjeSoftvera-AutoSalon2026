/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Proba
 */
public class PravnoLice extends Kupac implements Serializable, domen.DomainObject<Kupac> {
    private String sedisteFirme;
    private String pib;

    public PravnoLice() {
    }

    public PravnoLice(String sedisteFirme, String pib, int idKupac, String imeKupca, String telefon, String email, String tip) {
        super(idKupac, imeKupca, telefon, email, tip);
        this.sedisteFirme = sedisteFirme;
        this.pib = pib;
    }

    

    public String getSedisteFirme() {
        return sedisteFirme;
    }

    public void setSedisteFirme(String sedisteFirme) {
        this.sedisteFirme = sedisteFirme;
    }

    public String getPib() {
        return pib;
    }

    public void setPib(String pib) {
        this.pib = pib;
    }

    @Override
    public String toString() {
        return "PravnoLice{" + "sedisteFirme=" + sedisteFirme + ", pib=" + pib + '}';
    }

    

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final PravnoLice other = (PravnoLice) obj;
        return Objects.equals(this.pib, other.pib);
    }

   
    

      //crud interfejs implementacija

    @Override
    public String getInsertQuery() {
        return "INSERT INTO pravnolice (idKupac,sedisteFirme,pib) VALUES (?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, getIdKupac());
        ps.setString(2, sedisteFirme);
        ps.setString(3, pib);
    }

    @Override
    public String getUpdateQuery() {
       return "UPDATE pravnolice SET  sedisteFirme=?, pib=? where idKupac=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {

        ps.setString(1, sedisteFirme);
        ps.setString(2, pib);
        ps.setInt(3, getIdKupac());
    }

    @Override
    public String getDeleteQuery() {
       return "DELETE FROM pravnolice WHERE idKupac=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, getIdKupac());
    }

    //////////////////////////Select
    
    
    @Override
    public String getSelectQuery() {
       return "SELECT pl.*, k.* "
                + "FROM pravnolice pl "
                + "JOIN kupac k ON pl.idKupac = k.idKupac "
                + "WHERE pl.idKupac=?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
         ps.setInt(1, getIdKupac());
    }

    @Override
    public PravnoLice createFromResultSet(ResultSet rs) throws SQLException {
        if (!rs.next()) {
            return null; // nema zapisa u bazi
        }
       
        return new PravnoLice(
        rs.getString("sedisteFirme"),
        rs.getString("pib"),       
        rs.getInt("idKupac"),
        rs.getString("imeKupca"),
        rs.getString("telefon"),
        rs.getString("email"),
        rs.getString("tip")
       
        );
    }

    @Override
    public String getSelectAllQuery() {
         return "SELECT pl.*, k.* "
                + "FROM pravnolice pl "
                + "JOIN kupac k ON pl.idKupac = k.idKupac ";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //nema param
    }

   
    @Override
    public List<Kupac> createListFromResultSet(ResultSet rs) throws SQLException {
        List<Kupac> lista = new ArrayList<>();

        while (rs.next()) {
            lista.add(createFromResultSet(rs));
        }
        return lista;
    }
    
    
    
}
