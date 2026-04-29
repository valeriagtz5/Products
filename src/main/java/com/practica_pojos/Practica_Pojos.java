/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.practica_pojos;

import com.practica_pojos.config.MongoClientProvider;
import com.practica_pojos.dao.IUsuarioDAO;
import com.practica_pojos.dao.UsuarioDAO;
import com.practica_pojos.entities.Direccion;
import com.practica_pojos.entities.Telefono;
import com.practica_pojos.entities.Usuario;
import java.util.ArrayList;
import java.util.List;
import org.bson.types.ObjectId;

/**
 *
 * @author valeria
 */
public class Practica_Pojos {

    public static void main(String[] args) {
        MongoClientProvider.INSTANCE.init();
        
        IUsuarioDAO usuarioDAO = new UsuarioDAO();
        usuarioDAO.deleteAll();
        
        // Objetos de direccion
        Direccion d1 = new Direccion("Av. Reforma 123", "Ciudad de México", "México");
        Direccion d2 = new Direccion("Calle 5 de Mayo 45", "Puebla", "México");
        Direccion d3 = new Direccion("Blvd. Belisario Domínguez 200", "Tuxtla Gutiérrez", "México");
        
        // Objetos de telefono
        Telefono t1 = new Telefono("Móvil", "+52", "9611234567");
        Telefono t2 = new Telefono("Casa", "+52", "5559876543");
        Telefono t3 = new Telefono("Trabajo", "+52", "9617654321");
        Telefono t4 = new Telefono("Móvil", "+52", "5512345678");
        Telefono t5 = new Telefono("Emergencia", "+52", "9991122334");
        Telefono t6 = new Telefono("Emergencia", "+52", "08763277823");
        
        // Lista de objetos telefono
        List<Telefono> tel1 = new ArrayList<>(); tel1.add(t1); tel1.add(t2);
        List<Telefono> tel2 = new ArrayList<>(); tel2.add(t3); tel2.add(t4);
        List<Telefono> tel3 = new ArrayList<>(); tel3.add(t5); tel3.add(t6);
        // Lista de strings "tags"
        List<String> tags1 = new ArrayList<>(); tags1.add("Videojuegos"); tags1.add("Cocinar");
        List<String> tags2 = new ArrayList<>(); tags2.add("Bailar"); tags2.add("Leer");
        List<String> tags3 = new ArrayList<>(); tags3.add("Pintar"); tags3.add("CrossFit");
        //Objetos de usuario
        Usuario user1 = new Usuario(null, "Angel", 21, d1, tel1, tags1, null);
        Usuario user2 = new Usuario(null, "Sofia", 14, d2, tel2, tags2, null);
        Usuario user3 = new Usuario(null, "Minda", 16, d3, tel3, tags3, null);
        
        ObjectId id1 = usuarioDAO.create(user1);
        ObjectId id2 = usuarioDAO.create(user2);
        ObjectId id3 = usuarioDAO.create(user3);
        ObjectId id4 = new ObjectId();
        
        // Objetos usuarios creados y leidos
        System.out.println("\nCREAR Y LEER");
        List<ObjectId> ids = List.of(id1, id2, id3,id4);
        for (ObjectId id : ids) {
            usuarioDAO.findById(id)
                .ifPresentOrElse(
                        u -> System.out.println("ID: " + u.getId() +  " | Nombre: " + u.getNombre()),
                        () -> System.out.println("ID: No encontrado | Nombre: No encontrado")
                );
        }
        
        // Objetos usuario actualizado
        System.out.println("\nACTUALIZAR");
        System.out.println("Después de actualizar: " + user1.getNombre() +"| Edad: "+user1.getEdad());
        user1.setNombre("Angel Gabriel");
        user1.setEdad(22);
        usuarioDAO.update(user1);
        Usuario actualizado = usuarioDAO.findById(user1.getId()).orElse(null);
        System.out.println("Después de actualizar: " + actualizado.getNombre() +"| Edad: "+actualizado.getEdad());
        
        System.out.println("\nLISTAR TODOS");
        // Obtener todos los usuarios
        List<Usuario> usuarios = usuarioDAO.findAll(3);
        for (Usuario u : usuarios) {
            System.out.println("ID: " + u.getId() +  " | Nombre: " + u.getNombre());
        }
        
        System.out.println("\nELIMINAR POR ID");
        boolean eliminado = usuarioDAO.deleteById(id3);
        if (eliminado) {
            System.out.println("Usuario eliminado correctamente. ID: " + id3);
        } else {
            System.out.println("No se encontró el usuario con ID: " + id3);
        }
        
    }
}