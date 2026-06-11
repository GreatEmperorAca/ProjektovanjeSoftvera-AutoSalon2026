/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package transfer;

import java.io.Serializable;

/**
 *
 * @author Proba
 */
public class ServerskiOdgovor implements Serializable {
    private int Operacija;
    private Object param;

    public ServerskiOdgovor() {
    }

    public ServerskiOdgovor(int Operacija, Object param) {
        this.Operacija = Operacija;
        this.param = param;
    }

    public int getOperacija() {
        return Operacija;
    }

    public void setOperacija(int Operacija) {
        this.Operacija = Operacija;
    }

    public Object getParam() {
        return param;
    }

    public void setParam(Object param) {
        this.param = param;
    }
    
    
}
