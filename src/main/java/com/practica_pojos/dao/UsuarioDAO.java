/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.practica_pojos.dao;

import com.mongodb.MongoException;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import com.practica_pojos.config.MongoClientProvider;
import com.practica_pojos.entities.Usuario;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.bson.Document;
import org.bson.types.ObjectId;

/**
 *
 * @author valeria
 */
public class UsuarioDAO implements IUsuarioDAO{

    private final MongoCollection<Usuario> col;
    
    public UsuarioDAO(){
        this.col = MongoClientProvider.INSTANCE.getCollection("usuarios", Usuario.class);
    }       
    
    @Override
    public ObjectId create(Usuario entity) {
        try{
            entity.setCreadoEn(Instant.now());
            var result = col.insertOne(entity); // 
            return result.getInsertedId().asObjectId().getValue();
        } catch (Exception e){
            throw new MongoException("No se logro insertar el usuario", e);
        }
    }

    @Override
    public Optional<Usuario> findById(ObjectId _id) {
        try{
            return Optional.ofNullable(col.find(Filters.eq("_id", _id)).first());
        } catch(Exception e){
            throw new MongoException("No se logro obtener el usuario", e);
        }
    }

    @Override
    public List<Usuario> findAll(int limit) {
        try{
            return col.find()
                    .limit(limit > 0 ? limit : 0)
                    .into(new ArrayList<>());
        } catch(Exception e){
            throw new MongoException("No se lograron obtener la lista de usuarios", e);
        }
    }

    @Override
    public boolean update(Usuario entity) {
        try{
            
            var result = col.updateOne(
                    Filters.eq("_id",entity.getId()),
                    Updates.combine(
                            Updates.set("nombre", entity.getNombre()),
                            Updates.set("edad", entity.getEdad()),
                            Updates.set("direccion", entity.getDireccion()),
                            Updates.set("telefono", entity.getTelefono()),
                            Updates.set("tags", entity.getTags())
                    )
            );
            
            if(result.getModifiedCount() == 0){ // Devuelve true si realmente hizo cambios
                throw new MongoException("No se logro editar el usuario");
            }
            return true;
            
        } catch(Exception e){
            throw new MongoException("No se logro actualizar el usuario", e);
        }
    }

    @Override
    public boolean deleteById(ObjectId _id) {
        try{
            var result = col.deleteOne(Filters.eq("_id",_id));
            if(result.getDeletedCount() == 0){
                throw new MongoException("No se encontro el usuario");
            }
            return true;
        } catch(Exception e){
            throw new MongoException("No se logro eliminar el usuario", e);
        }
    }

    @Override
    public long deleteAll() {
        try{
            var result = col.deleteMany(new Document());
            return result.getDeletedCount();
        } catch (Exception e){
            throw new MongoException("No se lograron eliminar los usuarios", e);
        }
    }
    
    
    
    
    
}
