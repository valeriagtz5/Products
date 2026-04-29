/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.practica_pojos.dao;

import com.practica_pojos.entities.Usuario;
import java.util.List;
import java.util.Optional;
import org.bson.types.ObjectId;

/**
 *
 * @author valeria
 */
public interface IUsuarioDAO {
    ObjectId create(Usuario entity); // Agregar excepciones
    Optional<Usuario> findById(ObjectId _id);
    List<Usuario> findAll(int limit);
    boolean update(Usuario entity);
    boolean deleteById(ObjectId _id);
    long deleteAll();
}
