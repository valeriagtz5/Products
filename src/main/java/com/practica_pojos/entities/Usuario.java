/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica_pojos.entities;

import java.time.Instant;
import java.util.List;
import org.bson.codecs.pojo.annotations.BsonId;
import org.bson.codecs.pojo.annotations.BsonProperty;
import org.bson.types.ObjectId;

/**
 *
 * @author valeria
 */
public class Usuario {
    @BsonId
    private ObjectId id;
    
    private String nombre;
    private Integer edad;
    
    private Direccion direccion; // Objeto embebido
    private List<Telefono> telefono; // Lista de strings
    private List<String> tags; // Lista de objetos embebidos

    @BsonProperty("creado_en")
    private Instant creadoEn;

    public Usuario() {
    }

    public Usuario(ObjectId _id, String nombre, Integer edad, Direccion direccion, List<Telefono> telefono, List<String> tags, Instant creadoEn) {
        this.id = _id;
        this.nombre = nombre;
        this.edad = edad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.tags = tags;
        this.creadoEn = creadoEn;
    }

    public ObjectId getId() {
        return id;
    }

    public void setId(ObjectId _id) {
        this.id = _id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public void setEdad(Integer edad) {
        this.edad = edad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public List<Telefono> getTelefono() {
        return telefono;
    }

    public void setTelefono(List<Telefono> telefono) {
        this.telefono = telefono;
    }

    public List<String> getTags() {
        return tags;
    }

    public void setTags(List<String> tags) {
        this.tags = tags;
    }

    public Instant getCreadoEn() {
        return creadoEn;
    }

    public void setCreadoEn(Instant creadoEn) {
        this.creadoEn = creadoEn;
    }

    @Override
    public String toString() {
        return "Usuario{" + "id=" + id + ", nombre=" + nombre + ", edad=" + edad + ", direccion=" + direccion.toString() + ", telefono=" + telefono.toString() + ", tags=" + tags.toString() + ", creadoEn=" + creadoEn + '}';
    }    
    
    
    
}
