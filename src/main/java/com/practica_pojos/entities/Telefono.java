/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica_pojos.entities;

/**
 *
 * @author valeria
 */
public class Telefono {
    private String tipo;
    private String lada;
    private String numero;

    public Telefono() {
    }

    public Telefono(String tipo, String lada, String numero) {
        this.tipo = tipo;
        this.lada = lada;
        this.numero = numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getLada() {
        return lada;
    }

    public void setLada(String lada) {
        this.lada = lada;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    @Override
    public String toString() {
        return "Telefono{" + "tipo=" + tipo + ", lada=" + lada + ", numero=" + numero + '}';
    }
    
    
}
