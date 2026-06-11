/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import domen.DomainObject;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Proba
 */
public class ProdEvidencija implements Serializable, DomainObject<ProdEvidencija> {
    private Prodavac prodavac;
    private Prodavnica prodavnica;
    private LocalDate datum;

    public ProdEvidencija() {
    }

    public ProdEvidencija(Prodavac prodavac, Prodavnica prodavnica, LocalDate datum) {
        this.prodavac = prodavac;
        this.prodavnica = prodavnica;
        this.datum = datum;
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }

    public Prodavnica getProdavnica() {
        return prodavnica;
    }

    public void setProdavnica(Prodavnica prodavnica) {
        this.prodavnica = prodavnica;
    }

    public LocalDate getDatum() {
        return datum;
    }

    public void setDatum(LocalDate datum) {
        this.datum = datum;
    }

    @Override
    public int hashCode() {
        int hash = 5;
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
        final ProdEvidencija other = (ProdEvidencija) obj;
        if (!Objects.equals(this.prodavac, other.prodavac)) {
            return false;
        }
        if (!Objects.equals(this.prodavnica, other.prodavnica)) {
            return false;
        }
        return Objects.equals(this.datum, other.datum);
    }

    @Override
    public String toString() {
        return "ProdEvidencija{" + "prodavac=" + prodavac + ", prodavnica=" + prodavnica + ", datum=" + datum + '}';
    }
    
    

    @Override
    public String getInsertQuery() {
        return "INSERT INTO prod_evidencija (idProdavac,idProdavnica,datum) VALUES (?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
       ps.setInt(1, prodavac != null ? prodavac.getIdProdavac() : 0);
       ps.setInt(2, prodavnica != null ? prodavnica.getIdProdavnica() : 0);
       ps.setDate(3, java.sql.Date.valueOf(datum));
    }

    @Override
    public String getUpdateQuery() {
        return "UPDATE prod_evidencija SET datum=? WHERE idProdavac=? AND idProdavnica=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
         ps.setDate(1, java.sql.Date.valueOf(datum));
        ps.setInt(2, prodavac != null ? prodavac.getIdProdavac() : 0);
       ps.setInt(3, prodavnica != null ? prodavnica.getIdProdavnica() : 0);
    }

    @Override
    public String getDeleteQuery() {
        return """
        DELETE FROM prod_evidencija
        WHERE idProdavac = ?
        AND idProdavnica = ?
        AND datum = ?
        """;
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
         
        
       ps.setInt(1, prodavac.getIdProdavac());
       ps.setInt(2, prodavnica.getIdProdavnica());
       ps.setDate(3, java.sql.Date.valueOf(datum));
      // ps.setObject(3, datum);
        //System.out.println(datum); //2022-07-24
    }

    @Override
    public String getSelectQuery() {
        return "SELECT pe.datum, prd.*, pca.* "
                + "FROM prod_evidencija pe "
                + "JOIN prodavac prd ON pe.idProdavac = prd.idProdavac "
                + "JOIN prodavnica pca ON pe.idProdavnica = pca.idProdavnica "
                + "WHERE pe.idProdavac=? AND pe.datum=?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
       ps.setInt(1, prodavac != null ? prodavac.getIdProdavac(): 0);
       ps.setDate(2, java.sql.Date.valueOf(datum));
    }

    @Override
    public ProdEvidencija createFromResultSet(ResultSet rs) throws SQLException {
        if(rs.next()){
            Prodavac p = new Prodavac();
            p.setIdProdavac(rs.getInt("idProdavac"));
            p.setImePrezime(rs.getString("imePrezime"));
            p.setTelefon(rs.getString("telefon"));
            p.setEmail(rs.getString("email"));
            p.setKorisnickoIme(rs.getString("korisnickoIme"));
            p.setSifra(rs.getString("sifra"));
            
            Prodavnica po = new Prodavnica();
            po.setIdProdavnica(rs.getInt("prodavnicaId"));
            po.setNaziv(rs.getString("naziv"));
            po.setAdresa(rs.getString("adresa"));
            
            ProdEvidencija evid = new ProdEvidencija(
            p,
            po,
            rs.getDate("datum").toLocalDate());
            
            return evid;
        }
        return null;
    }

    @Override
    public String getSelectAllQuery() {
        return "SELECT pe.datum, prd.*, pca.* "
                + "FROM prod_evidencija pe "
                + "JOIN prodavac prd ON pe.idProdavac = prd.idProdavac "
                + "JOIN prodavnica pca ON pe.idProdavnica = pca.idProdavnica ";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        //
    }

    @Override
    public List<ProdEvidencija> createListFromResultSet(ResultSet rs) throws SQLException {
       List<ProdEvidencija> lista = new ArrayList<>();
       while(rs.next()){
           Prodavac p = new Prodavac();
            p.setIdProdavac(rs.getInt("idProdavac"));
            p.setImePrezime(rs.getString("imePrezime"));
            p.setTelefon(rs.getString("telefon"));
            p.setEmail(rs.getString("email"));
            p.setKorisnickoIme(rs.getString("korisnickoIme"));
            p.setSifra(rs.getString("sifra"));
            
            Prodavnica po = new Prodavnica();
            po.setIdProdavnica(rs.getInt("idProdavnica"));
            po.setNaziv(rs.getString("naziv"));
             po.setAdresa(rs.getString("adresa"));
             
            ProdEvidencija evid = new ProdEvidencija(
            p,
            po,
            rs.getDate("datum").toLocalDate()
            );
            
            lista.add(evid);
       }
       return lista;
    }
    
}
