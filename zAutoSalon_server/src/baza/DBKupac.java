/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package baza;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.FizickoLice;
import model.Kupac;
import model.PravnoLice;

/**
 *
 * @author Proba
 */
public class DBKupac{
    public FizickoLice selectKupacFizickoLice(Kupac k) throws SQLException {
        FizickoLice fl = new FizickoLice();
        fl.setIdKupac(k.getIdKupac());
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(fl.getSelectQuery())) {
            fl.fillSelectStatement(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return fl.createFromResultSet(rs);
            }
        }

    }

    public PravnoLice selectKupacPravnoLice(Kupac k) throws SQLException {
        PravnoLice pl = new PravnoLice();
        pl.setIdKupac(k.getIdKupac());
        try (PreparedStatement ps = Konekcija.getInstance().getKonekcija()
                .prepareStatement(pl.getSelectQuery())) {
            pl.fillSelectStatement(ps);
            try (ResultSet rs = ps.executeQuery()) {
                return pl.createFromResultSet(rs);
            }
        }
    }
}
