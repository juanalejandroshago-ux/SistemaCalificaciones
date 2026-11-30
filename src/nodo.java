/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author juana
 */
public class nodo {
    private double dato;
    private nodo sig;
    private nodo ant;

    public nodo(double dato) {
        this.dato = dato;
        this.sig = null;
        this.ant = null;
    }
    public double getDato() {
        return dato;
    }
    public void setDato(double dato) {
        this.dato = dato;
    }
    public nodo getSig() {
        return sig;
    }
    public void setSig(nodo sig) {
        this.sig = sig;
    }
    public nodo getAnt() {
        return ant;
    }
    public void setAnt(nodo ant) {
        this.ant = ant;
    }
}
    

