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
import java.time.Year;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author Proba
 */
public class StavkaRacuna implements Serializable, DomainObject<StavkaRacuna> {
    
    private int rb;
   private double iznos;
    private Racun racun;
    private Vozilo vozilo;
    private double cena; //=vozilo.getCena();
    private int kolicina;

    public StavkaRacuna() {
    }

    public StavkaRacuna(int rb, Racun racun, Vozilo vozilo, int kolicina) {
        this.rb = rb;
        this.kolicina = kolicina;
        this.racun = racun;
        this.vozilo = vozilo;
        
        if (vozilo != null) {
            this.cena = vozilo.getCena();
        }
    }

    public Racun getRacun() {
        return racun;
    }

    public void setRacun(Racun racun) {
        this.racun = racun;
    }

    

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public double getIznos() {
        return cena * kolicina;
    }

    public void setIznos(double iznos) {
        this.iznos = iznos;
    }

    public Vozilo getVozilo() {
        return vozilo;
    }

    public void setVozilo(Vozilo vozilo) {
        this.vozilo = vozilo;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public int getKolicina() {
        return kolicina;
    }

    public void setKolicina(int kolicina) {
        this.kolicina = kolicina;
    }

    public boolean isDifferent(StavkaRacuna other) {
    if (other == null) {
        return true;
    }

    return this.kolicina != other.getKolicina()
        || this.cena != other.getCena()
        || this.vozilo.getIdVozilo() != other.getVozilo().getIdVozilo();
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
        final StavkaRacuna other = (StavkaRacuna) obj;
        if (this.kolicina != other.kolicina) {
            return false;
        }
        if (!Objects.equals(this.racun, other.racun)) {
            return false;
        }
        return Objects.equals(this.vozilo, other.vozilo);
    }

    @Override
    public String toString() {
        return "StavkaRacuna{" + "rb=" + rb + ", racun=" + racun + ", vozilo=" + vozilo + ", cena=" + cena + ", kolicina=" + kolicina + '}';
    }
    
  
    

    @Override
    public String getInsertQuery() {
        return "INSERT INTO stavka_racuna (cena, kolicina, idRacun, idVozilo) VALUES (?,?,?,?)";
    }

    @Override
    public void fillInsertStatement(PreparedStatement ps) throws SQLException {
        ps.setDouble(1, cena);
        ps.setInt(2, kolicina);
       ps.setInt(3, racun.getIdRacun());
       ps.setInt(4, vozilo.getIdVozilo());
    }

    @Override
    public String getUpdateQuery() {
        return "UPDATE stavka_racuna SET cena=?, kolicina=?, idVozilo=? WHERE idRacun=? AND rb=?";
    }

    @Override
    public void fillUpdateStatement(PreparedStatement ps) throws SQLException {
        ps.setDouble(1, cena);
        ps.setInt(2, kolicina);
        ps.setInt(3, vozilo.getIdVozilo());
        ps.setInt(4, racun.getIdRacun());
        ps.setInt(5, rb);
    }

    @Override
    public String getDeleteQuery() {
        return "DELETE FROM stavka_racuna WHERE idRacun=? AND rb=?";
    }

    @Override
    public void fillDeleteStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, racun.getIdRacun());
        ps.setInt(2, rb);
    }

    @Override
    public String getSelectQuery() {
        return "SELECT sr.*,v.*,r.idRacun "
                + "FROM stavka_racuna sr "
                + "JOIN vozilo v ON sr.idVozilo = v.idVozilo "
                + "JOIN racun r ON sr.idRacun = r.idRacun "
                + "WHERE sr.idRacun = ? AND sr.rb = ?";
    }

    @Override
    public void fillSelectStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, racun != null ? racun.getIdRacun() : 0);
        ps.setInt(2, rb);
    }

    @Override
    public StavkaRacuna createFromResultSet(ResultSet rs) throws SQLException {
       
            Vozilo v = new Vozilo(
             rs.getInt("idVozilo"),
        rs.getString("marka"),
        rs.getString("model"),
        rs.getInt("godinaProizvodnje"),
        rs.getDouble("cena"),
        rs.getDouble("kubikaza"),
        VrstaPogona.valueOf(rs.getString("pogon")),
        rs.getDouble("snagaMotora"),
        VrstaGoriva.valueOf(rs.getString("gorivo"))
           
            );
          //racun - samo id
         Racun r = new Racun();
         r.setIdRacun(rs.getInt("idRacun"));
         
         //stavka
         return new StavkaRacuna(
         rs.getInt("rb"),
         r,
         v,
         rs.getInt("kolicina")
         );
       
    }

    @Override
    public String getSelectAllQuery() {
       return "SELECT sr.*,v.* "
                + "FROM stavka_racuna sr "
                + "JOIN vozilo v ON sr.idVozilo = v.idVozilo "
                + "WHERE sr.idRacun = ?";
    }

    @Override
    public void fillSelectAllStatement(PreparedStatement ps) throws SQLException {
        ps.setInt(1, racun != null ? racun.getIdRacun() : 0);
    }

    @Override
    public List<StavkaRacuna> createListFromResultSet(ResultSet rs) throws SQLException {
        List<StavkaRacuna> lista = new ArrayList<>();
        
        while(rs.next()){
            Vozilo v = new Vozilo(
             rs.getInt("idVozilo"),
        rs.getString("marka"),
        rs.getString("model"),
        rs.getInt("godinaProizvodnje"),
        //Year.of(rs.getInt("godinaProizvodnje")),
        rs.getDouble("cena"),
        rs.getDouble("kubikaza"),
        VrstaPogona.valueOf(rs.getString("pogon").toUpperCase()),
        rs.getDouble("snagaMotora"),
        VrstaGoriva.valueOf(rs.getString("gorivo").toUpperCase())
           
            );
          //racun - samo id
         Racun r = new Racun();
         r.setIdRacun(rs.getInt("idRacun"));
         
         //stavka
         StavkaRacuna sr = new StavkaRacuna(
         rs.getInt("rb"),
         r,
         v,
         rs.getInt("kolicina")
         );
         lista.add(sr);
        }
        return lista;
        }
    }
    

