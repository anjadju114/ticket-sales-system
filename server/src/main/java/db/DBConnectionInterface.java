/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package db;

import java.sql.Connection;
import java.sql.SQLException;

/**
 *
 * @author Administrator
 */
public interface DBConnectionInterface<T> extends CrudOperations<T> {
    public default void connect() throws SQLException {
        DBConnection.getInstance().getConnection();
    }
    public default void disconnect() throws SQLException{
        DBConnection.getInstance().getConnection().close();
    }
    
    public default void commit() throws SQLException{
        DBConnection.getInstance().getConnection().commit();
    }
    public default void rollback() throws SQLException{
        DBConnection.getInstance().getConnection().rollback();
    }
}
