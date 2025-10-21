package com.ucc.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.ucc.connection.DatabaseConnection;
import com.ucc.model.Actor;

public class ActorRepository implements IRepository{

    private Connection getConnection() throws SQLException{
        return DatabaseConnection.getInstanceConnection();
    }


    @Override
    public List<Actor> findAll() throws SQLException{
        List<Actor> actors = new ArrayList<>();
        try (Statement myStat = getConnection().createStatement();
             // Asegúrate de que tu URL de conexión en DatabaseConnection.java
             // incluya la base de datos `sakila` si no quieres especificarla aquí.
             // La he dejado como estaba para que funcione:
             ResultSet myRes= myStat.executeQuery("Select * from sakila.actor")) { 
            while (myRes.next()) {
                Actor newActor = new Actor();
                newActor.setActor_id(myRes.getInt("actor_id"));
                newActor.setFirst_name(myRes.getString("first_name"));
                newActor.setLast_name(myRes.getString("last_name"));
                actors.add(newActor);
            }
        } 
        return actors;
    }

    @Override
    public Actor save(Actor actor) throws SQLException {
        // En MySQL, si la columna 'actor_id' es AUTO_INCREMENT, es mejor no incluirla
        // en el INSERT y dejar que la base de datos la asigne. 
        // Si no es AUTO_INCREMENT, el código es correcto, pero debes asegurarte 
        // de que el `actor_id` no exista ya para evitar errores de clave primaria.
        String sql = "INSERT INTO sakila.actor(actor_id,first_name,last_name) VALUES (?,?,?)";
        try(PreparedStatement myPrepare = getConnection().prepareStatement(sql);  ){
            myPrepare.setInt(1, actor.getActor_id() );
            myPrepare.setString(2, actor.getFirst_name() );
            myPrepare.setString(3,actor.getLast_name() );    
            myPrepare.executeUpdate();
        }
        return actor;
    }

    // --- Métodos Nuevos ---
    
    @Override
    public Actor update(Actor actor) throws SQLException {
        // La consulta SQL de UPDATE utiliza el 'actor_id' para identificar la fila a modificar.
        String sql = "UPDATE sakila.actor SET first_name = ?, last_name = ? WHERE actor_id = ?";
        try(PreparedStatement myPrepare = getConnection().prepareStatement(sql)){
            // Establecer los nuevos valores para first_name y last_name
            myPrepare.setString(1, actor.getFirst_name());
            myPrepare.setString(2, actor.getLast_name());
            // Establecer el ID del actor a actualizar (condición WHERE)
            myPrepare.setInt(3, actor.getActor_id());
            
            myPrepare.executeUpdate();
        }
        return actor; // Devuelve el objeto actualizado.
    }

    @Override
    public void delete(Integer id) throws SQLException {
        // La consulta SQL de DELETE utiliza el 'actor_id' para identificar la fila a eliminar.
        String sql = "DELETE FROM sakila.actor WHERE actor_id = ?";
        try(PreparedStatement myPrepare = getConnection().prepareStatement(sql)){
            // Establecer el ID del actor a eliminar (condición WHERE)
            myPrepare.setInt(1, id);
            
            myPrepare.executeUpdate();
        }
        // Este método no devuelve nada ya que su propósito es solo eliminar.
    }
    
}