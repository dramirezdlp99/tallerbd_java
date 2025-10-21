package com.ucc;

import java.sql.Connection;
import java.sql.SQLException;

import com.ucc.connection.DatabaseConnection;
import com.ucc.model.Actor;
import com.ucc.repository.ActorRepository;
import com.ucc.repository.IRepository;

public class Main {
    public static void main(String[] args) throws SQLException {
        
        try(Connection myConn = DatabaseConnection.getInstanceConnection()){
            
            IRepository actorRepository = new ActorRepository();
            
            // --- 1. PROBAR SAVE (Asegura la existencia para UPDATE y DELETE) ---
            Actor actorParaGuardar = new Actor();
            actorParaGuardar.setActor_id(9999); // ID específico para pruebas
            actorParaGuardar.setFirst_name("PepitoCode2");
            actorParaGuardar.setLast_name("SaveTest");
            System.out.println("Guardando Actor: " + actorParaGuardar.getFirst_name());
            actorRepository.save(actorParaGuardar);
            actorRepository.findAll().forEach(System.out::println);
            System.out.println("----------------------------------------");


            // --- 2. PROBAR UPDATE ---
            Actor actorParaActualizar = new Actor();
            actorParaActualizar.setActor_id(9999);
            actorParaActualizar.setFirst_name("Pepe"); // Nuevo nombre
            actorParaActualizar.setLast_name("Actualizado"); // Nuevo apellido
            System.out.println("Actualizando Actor ID 9999 a: " + actorParaActualizar.getFirst_name());
            actorRepository.update(actorParaActualizar);
            actorRepository.findAll().forEach(System.out::println);
            System.out.println("----------------------------------------");


            // --- 3. PROBAR DELETE ---
            int idAEliminar = 9999;
            System.out.println("Eliminando Actor ID: " + idAEliminar);
            actorRepository.delete(idAEliminar);
            
            // Comprobar que ha sido eliminado
            System.out.println("Lista después de eliminar:");
            actorRepository.findAll().forEach(System.out::println);

        } catch (Exception e) {
            System.out.println("Conexion Fail o Error en la operación SQL: " + e.getMessage());
            // Imprimir el stack trace para depuración detallada
            // e.printStackTrace(); 
        } 
    }
}